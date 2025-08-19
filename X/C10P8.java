package X;

import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.profile.dot.DotAction;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10P8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10P8 implements InterfaceC854850XYq {
    public C853780XUn LIZ;
    public ProfileDotBusiness LIZIZ;
    public final /* synthetic */ PandaTabLayout LIZJ;

    @Override // X.InterfaceC854850XYq
    public final boolean LJ() {
        Boolean boolValueOf;
        boolean z;
        DuxBadgeView duxBadgeViewLJLIL = this.LIZJ.LJLIL();
        Boolean boolValueOf2 = null;
        if (duxBadgeViewLJLIL != null) {
            if (duxBadgeViewLJLIL.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return true;
        }
        C10PI.LIZ.getClass();
        DuxPopover duxPopover = C10PI.LIZIZ;
        if (duxPopover != null) {
            boolValueOf2 = Boolean.valueOf(duxPopover.isShowing());
        }
        if (C098S.LIZIZ(boolValueOf2)) {
            return true;
        }
        return false;
    }

    public C10P8(PandaTabLayout pandaTabLayout) {
        this.LIZJ = pandaTabLayout;
    }

    @Override // X.InterfaceC854850XYq
    public final void LIZJ(C0XTT result) {
        final PandaTabLayout pandaTabLayout;
        DmtTabLayout dmtTabLayout;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == DotAction.Show) {
            C415230G9u.LIZ("一级tab：collectDotView#DotAction.Show");
            this.LIZ = result.LIZIZ;
            this.LIZIZ = result.LIZJ;
        } else {
            if (this.LIZIZ != result.LIZJ || (dmtTabLayout = (pandaTabLayout = this.LIZJ).e) == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(dmtTabLayout, new Runnable() { // from class: X.10P9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C415230G9u.LIZ("一级tab：collectDotView#DotAction.Hide");
                    DuxBadgeView duxBadgeViewLJLIL = pandaTabLayout.LJLIL();
                    if (duxBadgeViewLJLIL != null) {
                        duxBadgeViewLJLIL.hide();
                    }
                    C10PI.LIZ.getClass();
                    DuxPopover duxPopover = C10PI.LIZIZ;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                }
            }, 150L);
        }
    }
}
