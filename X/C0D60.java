package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D60, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0D60<ITEM> extends JediSimpleViewHolder<ITEM> {
    public ITEM a;

    public /* synthetic */ C0D60() {
        throw null;
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D60(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, z);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public void onBind(ITEM item, int i, List<Object> list) {
        if (!Intrinsics.areEqual(this.a, item)) {
            this.a = item;
            onBind(item);
        }
    }
}
