package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2184481AUp {
    public final FragmentActivity a;
    public final ViewGroup b;

    public View LJIIIZ() {
        return null;
    }

    public abstract View LJIIJ();

    public abstract RedPacketReceiveActivity.PanelType LJIIJJI();

    public abstract void LJIIL(C2185381AYb c2185381AYb);

    public void LJIILIIL() {
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public boolean LJIILLIIL() {
        return false;
    }

    public void LJIIZILJ() {
    }

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIIIIZZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        this.b.setVisibility(8);
    }

    public AbstractC2184481AUp(ViewGroup container, FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = ctx;
        this.b = container;
    }
}
