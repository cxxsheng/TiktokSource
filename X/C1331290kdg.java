package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS415S0100000_28;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptAB;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0kdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331290kdg extends AbstractC1338620kpV {
    public final String C3;
    public final String G3;
    public final int H3;
    public final String P2;
    public SmartImageView P3;
    public Aweme T2;
    public final String V2;
    public DmtTextView V3;
    public LinearLayout b4;
    public ImageView k4;
    public DmtTextView l4;
    public final String o3;

    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    public final String getEnterFrom() {
        String str = this.P2;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1092967170) {
                if (iHashCode != 336465635) {
                    if (iHashCode == 1216496233 && str.equals("check_duet_origin_tag")) {
                        return "duet_detail";
                    }
                    return "unknown";
                }
                if (str.equals("music_duet_list")) {
                    return "single_song";
                }
                return "unknown";
            }
            if (str.equals("duet_detail_page")) {
                return "duet_page";
            }
            return "unknown";
        }
        return "unknown";
    }

    public final String getEnterMethod() {
        String str = this.P2;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1092967170) {
                if (iHashCode != 336465635) {
                    if (iHashCode == 1216496233 && str.equals("check_duet_origin_tag")) {
                        return "click_button";
                    }
                    return "unknown";
                }
                if (!str.equals("music_duet_list")) {
                    return "unknown";
                }
                return "duet_feed";
            }
            if (!str.equals("duet_detail_page")) {
                return "unknown";
            }
            return "duet_feed";
        }
        return "unknown";
    }

    public final void B() {
        float f;
        User author;
        String string;
        String nickname;
        User author2;
        DmtTextView dmtTextView = this.V3;
        UrlModel avatarThumb = null;
        if (dmtTextView != null) {
            Context context = getContext();
            if (context != null) {
                Object[] objArr = new Object[1];
                Aweme aweme = this.T2;
                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                    nickname = author2.getNickname();
                } else {
                    nickname = null;
                }
                objArr[0] = nickname;
                string = context.getString(R.string.__res_0x7f1123e4, objArr);
            } else {
                string = null;
            }
            dmtTextView.setText(string);
        }
        SmartImageView smartImageView = this.P3;
        Aweme aweme2 = this.T2;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            avatarThumb = author.getAvatarThumb();
        }
        FrescoHelper.LIZJ(smartImageView, avatarThumb);
        LinearLayout linearLayout = this.b4;
        if (linearLayout != null) {
            if (C20722815wF.LIZIZ.LJFF(new C20690415r1(this.T2, "详情页合拍"))) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            linearLayout.setAlpha(f);
        }
    }

    @Override // X.AbstractC1338620kpV
    public final View z(RelativeLayout relativeLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b20, relativeLayout, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C1331290kdg(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.P2 = feedParam.getDuetFrom();
        this.V2 = feedParam.getAid();
        this.o3 = feedParam.getDuetOriginId();
        this.C3 = feedParam.getOriginDuetResourceUri();
        this.G3 = feedParam.getDuetGroupId();
        this.H3 = feedParam.getDuetVideoDuration();
    }

    public final void A(View view) {
        String aid;
        String aid2;
        String aid3;
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        Aweme aweme = getAweme();
        String aid4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.T2;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid, aid2) || Intrinsics.areEqual(this.P2, "check_duet_origin_tag")) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://aweme/detail/");
        Aweme aweme3 = this.T2;
        if (aweme3 != null) {
            aid3 = aweme3.getAid();
        } else {
            aid3 = null;
        }
        smartRouteBuildRoute.withParam("id", aid3);
        smartRouteBuildRoute.withParam("refer", "duet_page");
        Aweme aweme4 = this.T2;
        if (aweme4 != null) {
            aid4 = aweme4.getAid();
        }
        smartRouteBuildRoute.withParam("duet_origin_id", aid4);
        smartRouteBuildRoute.withParam("isChain", true);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    @Override // X.AbstractC1338620kpV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(android.view.View r20) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1331290kdg.u(android.view.View):void");
    }

    @Override // X.AbstractC1338620kpV
    public final void x(View view) {
        Object objCreateFailure;
        if (view == null) {
            return;
        }
        this.P3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.V3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1s3_res_0x7f0ab4c0);
        this.b4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b01);
        this.k4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vn__res_0x7f0a8e0a);
        this.l4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vpt);
        LinearLayout linearLayout = this.b4;
        if (linearLayout != null) {
            linearLayout.setAlpha(0.0f);
        }
        String str = this.o3;
        if (str != null && str.length() != 0) {
            try {
                objCreateFailure = Observable.fromCallable(new ACallableS415S0100000_28(this, 20)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 300), 75), new AConsumerS115S0100000_28((Function1) AFLambdaS385S0000000_27.get$arr$(89), 75));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.due.due16", "lodueori1aw", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Query duet original aweme failed. ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                CrashlyticsWrapper.log(6, "DuetFeedPanel", StringBuilderCache.release(sb));
            }
        } else {
            B();
        }
        String str2 = this.o3;
        if (str2 == null) {
            str2 = this.G3;
        }
        Boolean boolValueOf = null;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).duetAndDuetSingService().mobEvent(new DuetMobEventConfig("duet_entrance_show", str2, this.G3, 0, getEnterMethod(), getEnterFrom(), null, null, null, null, "duet", null, Integer.valueOf(C21629519e6.LIZJ(this.T2))));
        SmartImageView smartImageView = this.P3;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3311));
        }
        DmtTextView dmtTextView = this.V3;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3312));
        }
        if (TrendsLargeFontAdaptAB.LIZ()) {
            SmartImageView smartImageView2 = this.P3;
            if (smartImageView2 != null) {
                float f = 11;
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), smartImageView2);
                ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), smartImageView2);
            }
            DmtTextView dmtTextView2 = this.V3;
            if (dmtTextView2 != null) {
                dmtTextView2.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTextView2.setTextSize(15.0f);
            }
            DmtTextView dmtTextView3 = this.l4;
            if (dmtTextView3 != null) {
                dmtTextView3.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTextView3.setTextSize(15.0f);
            }
            ImageView imageView = this.k4;
            if (imageView != null) {
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    boolValueOf = Boolean.valueOf(iLargeFontModeServiceLIZ.isLargeFontMode());
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    float f2 = 23;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
                } else {
                    float f3 = 20;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
                }
            }
            LinearLayout linearLayout2 = this.b4;
            if (linearLayout2 != null) {
                ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, linearLayout2);
                linearLayout2.setPadding(0, linearLayout2.getPaddingTop(), 0, linearLayout2.getPaddingBottom());
            }
        }
    }
}
