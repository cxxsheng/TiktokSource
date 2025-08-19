package X;

import Y.AObjectS151S0100000_13;
import Y.AObjectS70S0200000_13;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0LbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550240LbH extends BaseDetailBottomOperation {
    public final boolean LJI;

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final AbstractC550300LbN LIZLLL() {
        return null;
    }

    @Override // X.C0LUY
    public final int getLayoutId() {
        return 0;
    }

    @Override // X.C0LUY
    public final String getTag() {
        return "CommentInputOperation";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void hide() {
        this.LIZ.Nu(false);
        this.LIZ.QQ(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void LIZIZ() {
        DmtEditText dmtEditTextBu;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0LML c0lmlLLLLILI;
        C0LML c0lmlLLLLILI2;
        View view;
        C0LMC c0lmcR2 = this.LIZ.r2();
        if (c0lmcR2 != null && (c0lmlLLLLILI2 = c0lmcR2.LLLLILI()) != null && (view = c0lmlLLLLILI2.getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LbG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0LML c0lmlLLLLILI3;
                    C0LMC c0lmcR22 = this.a.LIZ.r2();
                    if (c0lmcR22 != null && (c0lmlLLLLILI3 = c0lmcR22.LLLLILI()) != null) {
                        c0lmlLLLLILI3.v1(true);
                    }
                }
            });
        }
        if (this.LJI) {
            C0LMC c0lmcR22 = this.LIZ.r2();
            ViewGroup.LayoutParams layoutParams = null;
            if (c0lmcR22 != null && (c0lmlLLLLILI = c0lmcR22.LLLLILI()) != null) {
                dmtEditTextBu = c0lmlLLLLILI.bu();
                if (dmtEditTextBu != null) {
                    layoutParams = dmtEditTextBu.getLayoutParams();
                }
            } else {
                dmtEditTextBu = null;
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditTextBu, marginLayoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final View LJI(ViewGroup container) {
        C0LML c0lmlLLLLILI;
        Intrinsics.checkNotNullParameter(container, "container");
        C0LMC c0lmcR2 = this.LIZ.r2();
        if (c0lmcR2 != null && (c0lmlLLLLILI = c0lmcR2.LLLLILI()) != null) {
            return c0lmlLLLLILI.getView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void LIZ(boolean z) {
        C0LMC c0lmcR2 = this.LIZ.r2();
        if (c0lmcR2 != null && c0lmcR2.LLLLILI() != null) {
            InterfaceC550250LbI interfaceC550250LbI = this.LIZ;
            interfaceC550250LbI.Nu(true);
            interfaceC550250LbI.x6(true);
            interfaceC550250LbI.QQ(true);
            this.LJ.j.postValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation, X.C0LUY
    public final void onPageSelected(int i) {
        C0LML c0lmlLLLLILI;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0LMC c0lmcR2 = this.LIZ.r2();
        if (c0lmcR2 != null && (c0lmlLLLLILI = c0lmcR2.LLLLILI()) != null) {
            DmtEditText dmtEditTextBu = c0lmlLLLLILI.bu();
            if (this.LJI) {
                c0lmlLLLLILI.v1(false);
                c0lmlLLLLILI.cb("善语结善缘");
                return;
            }
            ViewGroup.LayoutParams layoutParams = null;
            if (dmtEditTextBu != null) {
                layoutParams = dmtEditTextBu.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtEditTextBu, marginLayoutParams);
            }
            c0lmlLLLLILI.cb("");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C550240LbH(final InterfaceC550250LbI managerContext, boolean z) {
        C0LML c0lmlLLLLILI;
        C0LML c0lmlLLLLILI2;
        C0LML c0lmlLLLLILI3;
        View view;
        super(managerContext);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.LJI = z;
        if (z) {
            C0LMC c0lmcR2 = managerContext.r2();
            if (c0lmcR2 != null && (c0lmlLLLLILI3 = c0lmcR2.LLLLILI()) != null && (view = c0lmlLLLLILI3.getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LZP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0LML c0lmlLLLLILI4;
                        C0LMC c0lmcR22 = managerContext.r2();
                        if (c0lmcR22 != null && (c0lmlLLLLILI4 = c0lmcR22.LLLLILI()) != null) {
                            c0lmlLLLLILI4.v1(false);
                        }
                    }
                });
            }
            C0LMC c0lmcR22 = managerContext.r2();
            if (c0lmcR22 != null && (c0lmlLLLLILI2 = c0lmcR22.LLLLILI()) != null) {
                c0lmlLLLLILI2.cb("善语结善缘");
            }
        } else {
            C0LMC c0lmcR23 = managerContext.r2();
            if (c0lmcR23 != null && (c0lmlLLLLILI = c0lmcR23.LLLLILI()) != null) {
                c0lmlLLLLILI.cb("");
            }
        }
        LifecycleOwner lifecycleOwnerHa = this.LIZ.Ha();
        if (lifecycleOwnerHa != null) {
            C547910LUc viewModel = this.LIZ.getViewModel();
            viewModel.i.observe(lifecycleOwnerHa, new AObjectS151S0100000_13(this, 36));
            viewModel.k.observe(lifecycleOwnerHa, new AObjectS70S0200000_13(this, viewModel, 1));
        }
    }
}
