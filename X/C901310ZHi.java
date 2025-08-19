package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ZHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C901310ZHi extends C897970Z4m implements InterfaceC901450ZHw {
    public DmtStatusView e;

    public void LIZIZ() {
    }

    public View LJIJJ() {
        throw null;
    }

    public void LJJ(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
    }

    @Override // X.InterfaceC901450ZHw
    public final View getStatusView() {
        return LJIJJLI();
    }

    @Override // X.InterfaceC901450ZHw
    public final void reset() {
        LJIJJLI().reset();
    }

    @Override // X.InterfaceC901450ZHw
    public final void showEmpty() {
        LJIJJLI().showEmpty();
    }

    public void showLoading() {
        LJIJJLI().showLoading();
    }

    public final DmtStatusView LJIJJLI() {
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    @Override // X.InterfaceC901450ZHw
    public final void showError() {
        LJIJJLI().showError(false);
    }

    public int LJIL() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 75, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public DmtStatusView LJIJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C566090M2a c566090M2a = new C566090M2a(context);
        c566090M2a.LIZIZ(new InterfaceC550730Lc4() { // from class: X.0ZHx
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new DmtLoadingLayout(parent.getContext());
            }
        }, new InterfaceC550730Lc4() { // from class: X.0ZHy
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.LIZ.getClass();
                return this.LIZ.LJIJJ();
            }
        }, new InterfaceC550730Lc4() { // from class: X.0ZHh
            @Override // X.InterfaceC550730Lc4
            public final View LIZ(View parent) {
                String errorTitle;
                String string;
                String errorDesc;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ2;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ3;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ4;
                Intrinsics.checkNotNullParameter(parent, "parent");
                String string2 = null;
                DmtDefaultView dmtDefaultView = new DmtDefaultView(parent.getContext(), null);
                C901310ZHi c901310ZHi = this.LIZ;
                c901310ZHi.getClass();
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(c901310ZHi.LJIILLIIL().LIZ);
                C0ZHR c0zhrLIZ = C901440ZHv.LIZ(c901310ZHi.LJIILLIIL());
                if (c0zhrLIZ != null && (buildSearchTabConfigLJIIIZ4 = c0zhrLIZ.LJIIIZ()) != null) {
                    errorTitle = buildSearchTabConfigLJIIIZ4.getErrorTitle();
                } else {
                    errorTitle = null;
                }
                if (!TextUtils.isEmpty(errorTitle)) {
                    C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(c901310ZHi.LJIILLIIL());
                    if (c0zhrLIZ2 != null && (buildSearchTabConfigLJIIIZ3 = c0zhrLIZ2.LJIIIZ()) != null) {
                        string = buildSearchTabConfigLJIIIZ3.getErrorTitle();
                    } else {
                        string = null;
                    }
                } else {
                    string = c901310ZHi.LJIILLIIL().LIZ.getString(R.string.__res_0x7f11b48d);
                }
                builder.LJFF(string);
                C0ZHR c0zhrLIZ3 = C901440ZHv.LIZ(c901310ZHi.LJIILLIIL());
                if (c0zhrLIZ3 != null && (buildSearchTabConfigLJIIIZ2 = c0zhrLIZ3.LJIIIZ()) != null) {
                    errorDesc = buildSearchTabConfigLJIIIZ2.getErrorDesc();
                } else {
                    errorDesc = null;
                }
                if (!TextUtils.isEmpty(errorDesc)) {
                    C0ZHR c0zhrLIZ4 = C901440ZHv.LIZ(c901310ZHi.LJIILLIIL());
                    if (c0zhrLIZ4 != null && (buildSearchTabConfigLJIIIZ = c0zhrLIZ4.LJIIIZ()) != null) {
                        string2 = buildSearchTabConfigLJIIIZ.getErrorDesc();
                    }
                } else {
                    string2 = c901310ZHi.LJIILLIIL().LIZ.getString(R.string.__res_0x7f11b489);
                }
                builder.LIZJ(string2);
                builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(c901310ZHi, 4657));
                builder.needLimitedRefreshWhenFestival();
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                dmtDefaultView.setStatus(dmtDefaultStatusBuild);
                return dmtDefaultView;
            }
        });
        return c566090M2a;
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public void LJIIJJI(C901330ZHk moduleContext) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        DmtStatusView dmtStatusViewLJIJI = LJIJI(moduleContext.LIZ);
        Intrinsics.checkNotNullParameter(dmtStatusViewLJIJI, "<set-?>");
        this.e = dmtStatusViewLJIJI;
        ViewGroup.LayoutParams layoutParams = LJIJJLI().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = LJIL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIJJLI(), marginLayoutParams);
        }
        LJJ(LJIJJLI());
    }

    public final void LJJI(DmtStatusView statusView) {
        C1183850gns<?> c1183850gns;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if ((statusView.isShowingError() || statusView.isShowingError2() || statusView.isShowingError3() || statusView.isShowingEmpty() || statusView.isShowingError4()) && (c1183850gns = LJIILLIIL().LJI) != null) {
            LJIILLIIL().LIZLLL.Rx(c1183850gns);
        }
    }
}
