package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D18, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D18 extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C1D17> {
    public final FrameLayout a;

    @Override // X.InterfaceC2253341D1l
    public final void LJLJJL() {
    }

    @Override // X.InterfaceC2253341D1l
    public final RecyclerView.ViewHolder LLZZJLIL() {
        return this;
    }

    @Override // X.InterfaceC2253341D1l
    public final void onAttachedToWindow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D18(FrameLayout container, C2253121D0p socialTabContext) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = container;
    }

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, C1D17 c1d17) {
        ViewGroup viewGroup;
        C1D17 data = c1d17;
        Intrinsics.checkNotNullParameter(data, "data");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        View view = (View) data.LIZ.LIZLLL.getValue();
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        this.a.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }
}
