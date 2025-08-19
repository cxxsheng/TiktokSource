package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewGroupManager;
import java.util.List;

/* renamed from: X.0Cbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321150Cbe implements ListUpdateCallback {
    public final /* synthetic */ BaseSlcViewGroupManager a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ViewGroup c;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        throw new UnsupportedOperationException("不支持move");
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        int i3 = (i2 + i) - 1;
        if (i3 < i) {
            return;
        }
        while (true) {
            this.a.removeChildAtInternal(this.c, i3);
            if (i3 != i) {
                i3--;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        int i3 = i2 + i;
        while (i < i3) {
            this.a.LJIILLIIL(this.c, this.a.getTemplateContext().createByType(((SlcElement) this.b.get(i)).getType(), true), i);
            i++;
        }
    }

    public C321150Cbe(BaseSlcViewGroupManager baseSlcViewGroupManager, ViewGroup viewGroup, List list) {
        this.a = baseSlcViewGroupManager;
        this.b = list;
        this.c = viewGroup;
    }
}
