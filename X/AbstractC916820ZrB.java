package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC916820ZrB extends AbstractC925730a5Y {
    public float o;
    public float p;
    public int q;
    public float r;
    public boolean s;

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    public abstract InterfaceC916870ZrG ui();

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void unLoad() {
        super.unLoad();
        clear();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void ti() {
        clear();
        Fh().LIZIZ.clear();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void xh() {
        super.xh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            this.p = viewGroup.getTranslationX();
            this.o = viewGroup.getTranslationY();
            this.q = viewGroup.getVisibility();
            this.r = viewGroup.getAlpha();
        }
    }

    private final void clear() {
        Iterator<ViewGroup> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().setLayoutTransition(null);
        }
        this.b.clear();
        this.s = false;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(this.r);
            viewGroup.setTranslationY(this.o);
            viewGroup.setTranslationX(this.p);
            viewGroup.setVisibility(this.q);
        }
    }

    public final void yi(String callWidgetTag, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibilityChange to ");
        if (z) {
            str = "visiable";
        } else {
            str = "gone";
        }
        sb.append(str);
        sb.append("  thisWidget = ");
        sb.append(getMergeTag());
        sb.append("  callWidgetTag = ");
        sb.append(callWidgetTag);
        C916860ZrF.LIZ(StringBuilderCache.release(sb));
    }

    public static void vi(AbstractC916820ZrB abstractC916820ZrB, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        abstractC916820ZrB.Fh().LIZIZ(abstractC916820ZrB, abstractC916820ZrB.getMergeTag(), null, null, z);
    }

    public final boolean wi(InterfaceC942420aWT interfaceC942420aWT, InterfaceC942420aWT interfaceC942420aWT2, C916610Zqq c916610Zqq) {
        return Fh().LIZJ(this, getMergeTag(), interfaceC942420aWT, interfaceC942420aWT2, c916610Zqq);
    }
}
