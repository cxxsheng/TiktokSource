package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Ltw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561810Ltw extends AbstractC561820Ltx {
    public boolean LIZLLL;

    @Override // X.InterfaceC2263141DbJ
    public final boolean isInited() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2263141DbJ
    public final DmtStatusView LIZ() {
        InterfaceC561830Lty interfaceC561830Lty;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null) {
            return interfaceC561830Lty.getStatusView();
        }
        return null;
    }

    @Override // X.InterfaceC2263141DbJ
    public final void init() {
        DmtStatusView.Builder builderEz;
        InterfaceC561830Lty interfaceC561830Lty;
        this.LIZLLL = true;
        Context context = this.LIZJ;
        if (context == null) {
            return;
        }
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null) {
            builderEz = interfaceC561830Lty.ez();
        } else {
            builderEz = null;
        }
        if (ProfileNetworkErrorUIOptExp.LIZ()) {
            int i = C0XZV.LIZ;
            DuxVacantView duxVacantViewLIZLLL = C0XZV.LIZLLL(context, new ACListenerS50S0100000_13(this, 288));
            if (builderEz != null) {
                builderEz.setErrorView(duxVacantViewLIZLLL);
                return;
            }
            return;
        }
        C2261691DXo.LIZ.getClass();
        DmtTextView dmtTextViewLIZ = C2261691DXo.LIZ(context, R.string.__res_0x7f115413);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS50S0100000_13(this, 287));
        if (builderEz == null) {
            return;
        }
        builderEz.setErrorView(dmtTextViewLIZ);
    }

    @Override // X.InterfaceC2263141DbJ
    public final void show() throws Resources.NotFoundException {
        InterfaceC561830Lty interfaceC561830Lty;
        DmtStatusView statusView;
        float f;
        DisplayMetrics displayMetrics;
        boolean zIsMyProfile;
        Throwable th;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        InterfaceC2262671DaY interfaceC2262671DaY;
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY interfaceC2262671DaY2;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
            if (ProfileNetworkErrorUIOptExp.LIZ()) {
                f = 32;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 60;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            ViewExtensionFunctionsKt.setMargin(statusView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)), 0, 0);
            AbsTabComponent absTabComponent2 = this.LIZ;
            DmtStatusView.Builder builder = null;
            SpannableStringBuilder spannableStringBuilder = null;
            if (absTabComponent2 != null && (interfaceC2262671DaY2 = absTabComponent2.d) != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY2.LJJJJ()) != null) {
                zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
            } else {
                zIsMyProfile = false;
            }
            Context context = this.LIZJ;
            AbsTabComponent absTabComponent3 = this.LIZ;
            if (absTabComponent3 != null && (interfaceC2262671DaY = absTabComponent3.d) != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
                th = c0lqgLJJJJJL.LJI;
            } else {
                th = null;
            }
            if (!zIsMyProfile) {
                if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 7) {
                    ViewExtensionFunctionsKt.setMargin(statusView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                    DmtStatusView.Builder builderNewBuilder = statusView.newBuilder();
                    if (builderNewBuilder != null) {
                        DuxTextView duxTextView = new DuxTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720), null, 0);
                        duxTextView.setGravity(17);
                        Context context2 = this.LIZJ;
                        if (context2 != null) {
                            String string = context2.getString(R.string.__res_0x7f116ff0);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(string);
                            sb.append('\n');
                            String strRelease = StringBuilderCache.release(sb);
                            String string2 = context2.getString(R.string.__res_0x7f116fef);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(string2);
                            spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(17, true), 0, strRelease.length() - 1, 18);
                            spannableStringBuilder.setSpan(new StyleSpan(1), 0, strRelease.length() - 1, 18);
                            Resources resources = context2.getResources();
                            if (resources != null) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
                            }
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor), 0, strRelease.length(), 18);
                        }
                        duxTextView.setText(spannableStringBuilder);
                        duxTextView.setLineSpacing(UIUtils.dip2Px(context, 12.0f), 1.0f);
                        if (context != null) {
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
                        }
                        builderNewBuilder.setEmptyView(duxTextView);
                        builder = builderNewBuilder;
                    }
                    statusView.setBuilder(builder);
                    statusView.showEmpty();
                    return;
                }
                LIZJ(statusView);
                return;
            }
            LIZJ(statusView);
        }
    }

    public final void LIZJ(DmtStatusView dmtStatusView) {
        DmtStatusView.Builder builderEz;
        boolean zIsMyProfile;
        String str;
        InterfaceC2262671DaY interfaceC2262671DaY;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC561830Lty interfaceC561830Lty;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null) {
            builderEz = interfaceC561830Lty.ez();
        } else {
            builderEz = null;
        }
        dmtStatusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
        dmtStatusView.reset();
        dmtStatusView.setBuilder(builderEz);
        dmtStatusView.showError();
        AbsTabComponent absTabComponent2 = this.LIZ;
        if (absTabComponent2 != null && (interfaceC2262671DaY = absTabComponent2.d) != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
        } else {
            zIsMyProfile = false;
        }
        if (zIsMyProfile) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_show", str, null, "like", null);
    }
}
