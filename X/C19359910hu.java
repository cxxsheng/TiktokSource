package X;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19359910hu extends AbstractC561820Ltx {
    public boolean LIZLLL;

    @Override // X.InterfaceC2263141DbJ
    public final void init() {
        this.LIZLLL = true;
    }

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

    public final String LIZLLL() {
        InterfaceC2262671DaY interfaceC2262671DaY;
        Boolean boolValueOf;
        InterfaceC2262671DaY interfaceC2262671DaY2;
        String strLIZIZ;
        InterfaceC2263121DbH interfaceC2263121DbH;
        InterfaceC2263121DbH interfaceC2263121DbH2;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null) {
            interfaceC2262671DaY = absTabComponent.d;
        } else {
            interfaceC2262671DaY = null;
        }
        if ((interfaceC2262671DaY instanceof InterfaceC2263121DbH) && (interfaceC2263121DbH2 = (InterfaceC2263121DbH) interfaceC2262671DaY) != null) {
            boolValueOf = Boolean.valueOf(interfaceC2263121DbH2.LJIIJJI());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            AbsTabComponent absTabComponent2 = this.LIZ;
            if (absTabComponent2 != null) {
                interfaceC2262671DaY2 = absTabComponent2.d;
            } else {
                interfaceC2262671DaY2 = null;
            }
            if ((interfaceC2262671DaY2 instanceof InterfaceC2263121DbH) && (interfaceC2263121DbH = (InterfaceC2263121DbH) interfaceC2262671DaY2) != null) {
                strLIZIZ = interfaceC2263121DbH.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                return strLIZIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2263141DbJ
    public final void show() {
        InterfaceC561830Lty interfaceC561830Lty;
        DmtStatusView statusView;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
            ViewExtensionFunctionsKt.setMargin(statusView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            statusView.reset();
            LJIIIIZZ();
        }
    }

    public final void LJIIIIZZ() {
        InterfaceC561830Lty interfaceC561830Lty;
        DmtStatusView statusView;
        InterfaceC2262671DaY interfaceC2262671DaY;
        int iLJJJ;
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq;
        boolean zBooleanValue;
        DmtStatusView.Builder builderEz;
        InterfaceC561830Lty interfaceC561830Lty2;
        DmtStatusView statusView2;
        InterfaceC561830Lty interfaceC561830Lty3;
        InterfaceC561830Lty interfaceC561830Lty4;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
            AbsTabComponent absTabComponent2 = this.LIZ;
            boolean zBooleanValue2 = false;
            if (absTabComponent2 != null && (interfaceC2262671DaY = absTabComponent2.d) != null && ((iLJJJ = interfaceC2262671DaY.LJJJ()) == 2 || iLJJJ == 100)) {
                try {
                    Context context = this.LIZJ;
                    AbsTabComponent absTabComponent3 = this.LIZ;
                    DmtStatusView.Builder builderEz2 = null;
                    if (absTabComponent3 != null && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) absTabComponent3.LIZJ(InterfaceC2263211DbQ.class)) != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
                        Boolean boolIsMyProfile = c1dznJq.isMyProfile();
                        if (boolIsMyProfile != null) {
                            zBooleanValue = boolIsMyProfile.booleanValue();
                        } else {
                            zBooleanValue = false;
                            if (c1dznJq != null) {
                            }
                        }
                        Boolean boolIsViewValid = c1dznJq.isViewValid();
                        if (boolIsViewValid != null) {
                            zBooleanValue2 = boolIsViewValid.booleanValue();
                        }
                        C19347610fv viewModel = c1dznJq.getViewModel();
                        if (zBooleanValue2 && context != null) {
                            AbsTabComponent absTabComponent4 = this.LIZ;
                            if (absTabComponent4 != null && (interfaceC561830Lty4 = (InterfaceC561830Lty) absTabComponent4.LIZJ(InterfaceC561830Lty.class)) != null) {
                                builderEz = interfaceC561830Lty4.ez();
                                if (builderEz != null) {
                                    builderEz.LJIIJ(new ViewGroup.LayoutParams(-1, -2));
                                }
                            } else {
                                builderEz = null;
                            }
                            if (zBooleanValue) {
                                LJI(context, builderEz, viewModel);
                            } else {
                                LJII(context, builderEz);
                            }
                            AbsTabComponent absTabComponent5 = this.LIZ;
                            if (absTabComponent5 != null && (interfaceC561830Lty2 = (InterfaceC561830Lty) absTabComponent5.LIZJ(InterfaceC561830Lty.class)) != null && (statusView2 = interfaceC561830Lty2.getStatusView()) != null) {
                                AbsTabComponent absTabComponent6 = this.LIZ;
                                if (absTabComponent6 != null && (interfaceC561830Lty3 = (InterfaceC561830Lty) absTabComponent6.LIZJ(InterfaceC561830Lty.class)) != null) {
                                    builderEz2 = interfaceC561830Lty3.ez();
                                }
                                statusView2.reset();
                                statusView2.setBuilder(builderEz2);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab5.emp.emp2", "sefavempsta", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            statusView.setMinimumHeight(UnitUtils.dp2px(100.0d));
            statusView.showEmpty();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence LIZJ(java.lang.String r10) {
        /*
            r9 = this;
            android.content.Context r2 = r9.LIZJ
            com.ss.android.ugc.aweme.profile.tab.AbsTabComponent r1 = r9.LIZ
            r8 = 0
            if (r1 == 0) goto L48
            java.lang.Class<X.1DbQ> r0 = X.InterfaceC2263211DbQ.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.LIZJ(r0)
            X.1DbQ r0 = (X.InterfaceC2263211DbQ) r0
            if (r0 == 0) goto L48
            X.1DZN r7 = r0.jq()
            if (r7 == 0) goto L49
            java.lang.Boolean r0 = r7.isMyProfile()
            if (r0 == 0) goto L49
            boolean r1 = r0.booleanValue()
        L21:
            java.lang.Boolean r0 = r7.isViewValid()
            if (r0 == 0) goto L2a
            r0.booleanValue()
        L2a:
            X.1DXm r8 = r7.getAwemeAdapter()
        L2e:
            java.lang.String r6 = ""
            if (r1 != 0) goto L4e
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "should not show clear invalid text in others homepage"
            r1.<init>(r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
            if (r2 == 0) goto L4d
            r0 = 2131829358(0x7f11226e, float:1.9291683E38)
            java.lang.String r0 = r2.getString(r0)
            if (r0 == 0) goto L4d
            return r0
        L48:
            r7 = r8
        L49:
            r1 = 0
            if (r7 == 0) goto L2e
            goto L21
        L4d:
            return r6
        L4e:
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            r5.<init>(r10)
            if (r2 == 0) goto L5f
            r0 = 2131847241(0x7f116849, float:1.9327954E38)
            java.lang.String r0 = r2.getString(r0)
            if (r0 == 0) goto L5f
            r6 = r0
        L5f:
            java.lang.String r0 = " "
            android.text.SpannableStringBuilder r0 = r5.append(r0)
            android.text.SpannableStringBuilder r4 = r0.append(r6)
            X.0Lur r3 = new X.0Lur
            r3.<init>()
            int r2 = r5.length()
            int r0 = r6.length()
            int r2 = r2 - r0
            int r1 = r5.length()
            r0 = 33
            r4.setSpan(r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19359910hu.LIZJ(java.lang.String):java.lang.CharSequence");
    }

    public final void LJII(Context context, DmtStatusView.Builder builder) {
        User user = C1670500tSn.LIZ;
        if (user != null) {
            Intrinsics.checkNotNull(user);
            if (!user.isShowFavoriteList()) {
                if (builder != null) {
                    builder.setEmptyView(LJ(ResUtilKt.getString(R.string.__res_0x7f116f5c), ResUtilKt.getString(R.string.__res_0x7f116f5b), R.drawable.__res_0x7f084fac, false));
                    return;
                }
                return;
            }
        }
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            String strLIZLLL = LIZLLL();
            if (strLIZLLL == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C19294910Tw.LIZJ(C1670500tSn.LIZ, false, false));
                sb.append(ResUtilKt.getString(R.string.__res_0x7f11b5e6));
                strLIZLLL = StringBuilderCache.release(sb);
            }
            LJFF(context, builder, strLIZLLL, false);
            return;
        }
        if (builder == null) {
            return;
        }
        String string = ResUtilKt.getString(R.string.__res_0x7f116124);
        String strLIZLLL2 = LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = ResUtilKt.getString(R.string.__res_0x7f11b5e7);
        }
        builder.setEmptyView(LJ(string, strLIZLLL2, R.drawable.__res_0x7f085016, true));
    }

    public final void LJI(Context context, DmtStatusView.Builder builder, C19347610fv c19347610fv) {
        InterfaceC2262671DaY interfaceC2262671DaY;
        InterfaceC2263121DbH interfaceC2263121DbH;
        if (c19347610fv != null && c19347610fv.d >= 0) {
            if (builder != null) {
                C2261691DXo.LIZ.getClass();
                builder.setEmptyView(C2261691DXo.LIZ(context, R.string.__res_0x7f11684e));
                return;
            }
            return;
        }
        Boolean boolValueOf = null;
        boolean z = true;
        if (!TextUtils.isEmpty(LIZLLL())) {
            String strLIZLLL = LIZLLL();
            AbsTabComponent absTabComponent = this.LIZ;
            if (absTabComponent != null) {
                interfaceC2262671DaY = absTabComponent.d;
            } else {
                interfaceC2262671DaY = null;
            }
            if ((interfaceC2262671DaY instanceof InterfaceC2263121DbH) && (interfaceC2263121DbH = (InterfaceC2263121DbH) interfaceC2262671DaY) != null) {
                boolValueOf = Boolean.valueOf(interfaceC2263121DbH.LJIIL());
            }
            if (C098S.LIZIZ(boolValueOf)) {
                if (ProfileEmptyStatusUIOptExp.LIZ()) {
                    LJFF(context, builder, LIZJ(strLIZLLL), true);
                } else if (builder != null) {
                    builder.setEmptyView(LJ(ResUtilKt.getString(R.string.__res_0x7f116124), LIZJ(strLIZLLL), R.drawable.__res_0x7f085016, true));
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tab_name", "like");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("invalid_video_clear_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab3.empty.EmptyLabel", "com.ss.android.ugc.aweme.profile.tab3.empty.EmptyLabel", "setMyProfileEmptyView", "(Landroid/content/Context;Lcom/bytedance/ies/dmt/ui/widget/DmtStatusView$Builder;Lcom/ss/android/ugc/aweme/profile/viewmodel/MyProfileViewModel;)V", "0");
                return;
            }
            if (ProfileEmptyStatusUIOptExp.LIZ()) {
                LJFF(context, builder, strLIZLLL, false);
                return;
            } else {
                if (builder == null) {
                    return;
                }
                C2261691DXo.LIZ.getClass();
                builder.setEmptyView(C2261691DXo.LIZIZ(context, strLIZLLL));
                return;
            }
        }
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            LJFF(context, builder, null, false);
            return;
        }
        Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
        if (cache == null || cache.intValue() != 0) {
            z = false;
        }
        if (z) {
            if (builder == null) {
                return;
            }
            builder.setEmptyView(LJ(ResUtilKt.getString(R.string.__res_0x7f116124), ResUtilKt.getString(R.string.__res_0x7f11509f), R.drawable.__res_0x7f084f6f, false));
        } else {
            if (builder == null) {
                return;
            }
            builder.setEmptyView(LJ(ResUtilKt.getString(R.string.__res_0x7f116124), ResUtilKt.getString(R.string.__res_0x7f1150a0), R.drawable.__res_0x7f084f6f, false));
        }
    }

    public final View LJ(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) throws Throwable {
        DmtStatusView statusView;
        InterfaceC561830Lty interfaceC561830Lty;
        Context context = this.LIZJ;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null) {
            statusView = interfaceC561830Lty.getStatusView();
        } else {
            statusView = null;
        }
        if (context == null || statusView == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2bcb, statusView, false);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lgt)).setImageResource(i);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0o2_res_0x7f0aadc2)).setText(charSequence);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e4n);
        textView.setText(charSequence2);
        if (z) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJFF(Context context, DmtStatusView.Builder builder, CharSequence charSequence, boolean z) {
        InterfaceC561830Lty interfaceC561830Lty;
        DmtStatusView statusView;
        if (builder != null) {
            int i = C0XZV.LIZ;
            String string = ResUtilKt.getString(R.string.__res_0x7f116124);
            if (charSequence == null || charSequence.length() == 0) {
                charSequence = ResUtilKt.getString(R.string.__res_0x7f11b5e6);
            }
            builder.LIZJ(C0XZV.LIZ(context, string, charSequence, 0, z), new ViewGroup.LayoutParams(-1, -2));
        }
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
            LayoutParamExtensionsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), statusView);
        }
    }
}
