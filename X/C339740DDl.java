package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339740DDl extends JediSimpleViewHolder<C0DCT<C339760DDn>> implements InterfaceC340530DGm {
    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339740DDl(Context context) {
        super(new FrameLayout(context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<C339760DDn> c0dct) {
        RecyclerView recyclerView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C0DCT<C339760DDn> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        C339760DDn c339760DDn = item.LIZIZ;
        if (c339760DDn != null && (recyclerView = c339760DDn.LIZ) != null) {
            View view = this.itemView;
            if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                ViewParent parent = recyclerView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, recyclerView);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -2));
                viewGroup.addView(recyclerView);
            }
        }
    }

    @Override // X.InterfaceC340530DGm
    public final void LLLLIIIILLL(float f, boolean z) {
        View view = this.itemView;
        float f2 = 0.0f;
        if (f > 0.0f) {
            f2 = -C357840Dtj.LIZIZ(50);
        }
        view.setTranslationY(f2);
    }
}
