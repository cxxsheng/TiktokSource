package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1W, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D1W extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C967970bBg> {
    public final FrameLayout a;
    public final C2253121D0p b;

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
    public C1D1W(FrameLayout container, C2253121D0p socialTabContext) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = container;
        this.b = socialTabContext;
    }

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, C967970bBg c967970bBg) {
        ViewGroup viewGroup;
        C967970bBg data = c967970bBg;
        Intrinsics.checkNotNullParameter(data, "data");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        View viewLIZ = data.LIZ.LIZ(this.a, this.b);
        ViewParent parent = viewLIZ.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZ);
        }
        this.a.addView(viewLIZ);
        data.LIZ.LIZIZ(viewLIZ, this.b);
    }
}
