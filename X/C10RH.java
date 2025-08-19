package X;

import Y.AObjectS175S0100000_38;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileGeneralLargeFontModeOpt;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10RH, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10RH extends C10TV {
    public ViewGroup d;
    public ViewGroup e;
    public User f;
    public final String g = "PandaHeaderValueAreaNewContainer";

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.g;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    public final void LJJLJ() {
        int iPx2dip;
        float f;
        DisplayMetrics displayMetrics;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            iPx2dip = UIUtils.px2dip(fragmentActivityLJJIJIIJI, UIUtils.getScreenWidth(fragmentActivityLJJIJIIJI));
        } else {
            iPx2dip = 0;
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                LayoutParamExtensionsKt.LIZLLL(viewGroup, ProfileLargeFontModeUtil.LIZ.LIZIZ(36, 3, 4));
            }
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                LayoutParamExtensionsKt.setLayoutWidth(viewGroup2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            return;
        }
        if (iPx2dip >= 360.0f) {
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 != null) {
                LayoutParamExtensionsKt.LIZLLL(viewGroup3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewGroup viewGroup4 = this.e;
            if (viewGroup4 == null) {
                return;
            }
            LayoutParamExtensionsKt.setLayoutWidth(viewGroup4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        ViewGroup viewGroup5 = this.e;
        if (viewGroup5 != null) {
            LayoutParamExtensionsKt.LIZLLL(viewGroup5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ViewGroup viewGroup6 = this.e;
        if (viewGroup6 == null) {
            return;
        }
        if (ProfileGeneralLargeFontModeOpt.LIZ()) {
            f = 86;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 78;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        LayoutParamExtensionsKt.setLayoutWidth(viewGroup6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        IPadUIService.Companion companion = IPadUIService.LIZ;
        IPadUIService companion2 = companion.getInstance();
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIL = companion2.LJIIL(DuxWindowAdaptManager.LJIIIZ(), "default");
        if (companion.getInstance().LJIILJJIL()) {
            if (iLJIIL < 2) {
                LJJLJ();
                return;
            }
            if (iLJIIL <= 3) {
                ViewGroup viewGroup = this.e;
                if (viewGroup != null) {
                    LayoutParamExtensionsKt.setLayoutWidth(viewGroup, DimensUtilKt.LIZIZ(196));
                }
            } else {
                ViewGroup viewGroup2 = this.e;
                if (viewGroup2 != null) {
                    LayoutParamExtensionsKt.setLayoutWidth(viewGroup2, DimensUtilKt.LIZIZ(248));
                }
            }
            ViewGroup viewGroup3 = this.e;
            if (viewGroup3 == null) {
                return;
            }
            LayoutParamExtensionsKt.LIZLLL(viewGroup3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        this.d = viewGroup;
        ViewGroup viewGroup3 = null;
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s0__res_0x7f0a7d3e);
        } else {
            viewGroup2 = null;
        }
        LJJLIIIIJ(PandaHeaderValueArea.class, activity, viewGroup2);
        if (viewGroup != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s1i);
        }
        this.e = viewGroup3;
        LJJLIIIIJ(C854720XYd.class, activity, viewGroup3);
        LJJLJ();
        LJJLIL(new AObjectS175S0100000_38(this, 125));
        return this.d;
    }
}
