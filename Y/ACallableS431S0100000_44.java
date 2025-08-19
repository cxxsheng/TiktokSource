package Y;

import X.AbstractC21421318lc;
import X.C1007470cDO;
import X.C1080250e6m;
import X.C1147780frh;
import X.C18RQ;
import X.C18WA;
import X.C18WB;
import X.C18WI;
import X.C19D4;
import X.C19E3;
import X.C19L3;
import X.C20464714vi;
import X.C21414618kX;
import X.C21414918ka;
import X.C21415118kc;
import X.C21421118la;
import X.C215181192y;
import X.C465690I7w;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.util.Pair;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.http.legacy.client.HttpResponseException;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.commercialize.log.FeedAdTraceLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPushGuidePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.activity.DebugScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.activity.SandboxScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.net.DevelopModeApi;
import com.ss.android.ugc.aweme.scan.CommercializeScanPresenter;
import com.ss.android.ugc.aweme.services.external.ability.IQRCodeScanner;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.xbridge.api.XRequestNetworkApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ACallableS431S0100000_44 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$3(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        return ((Function0) aCallableS431S0100000_44.l0).invoke();
    }

    public static final /* synthetic */ Object call$4(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        return ((Function0) aCallableS431S0100000_44.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        ((FeedAnchorLayout) aCallableS431S0100000_44.l0).LJIILL();
        return null;
    }

    public static final Object call$16(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        IScanView iScanView = ((CommercializeScanPresenter) aCallableS431S0100000_44.l0).LIZIZ;
        if (iScanView != null) {
            iScanView.showLoadingDialog();
            return null;
        }
        return null;
    }

    public static final Object call$17(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        Map<String, ?> all = ((C18RQ) aCallableS431S0100000_44.l0).LIZ.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        return all;
    }

    public static final Object call$34(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        C19L3.LIZJ((AbstractC21421318lc) aCallableS431S0100000_44.l0, true, null);
        return null;
    }

    public static final Object call$10(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        AbstractC21421318lc abstractC21421318lc = ((BaseScanAuthActivity) aCallableS431S0100000_44.l0).e;
        C19L3.LIZIZ(abstractC21421318lc.LIZ(), abstractC21421318lc.LIZJ, abstractC21421318lc.LIZIZ, "scan_expired", abstractC21421318lc instanceof C21421118la);
        return null;
    }

    public static final Object call$11(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        AbstractC21421318lc abstractC21421318lc = ((DebugScanAuthActivity) aCallableS431S0100000_44.l0).e;
        C19L3.LJ(abstractC21421318lc.LIZ(), abstractC21421318lc.LIZJ, abstractC21421318lc.LIZIZ, false);
        return null;
    }

    public static final Object call$12(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        AbstractC21421318lc abstractC21421318lc = ((SandboxScanAuthActivity) aCallableS431S0100000_44.l0).e;
        C19L3.LJ(abstractC21421318lc.LIZ(), abstractC21421318lc.LIZJ, abstractC21421318lc.LIZIZ, true);
        return null;
    }

    public static final Object call$13(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS431S0100000_44.l0;
        C19L3.LJFF(abstractC21421318lc.LIZ(), abstractC21421318lc.LIZJ, abstractC21421318lc.LIZIZ, abstractC21421318lc instanceof C21421118la, true);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS431S0100000_44.l0;
        C19L3.LJFF(abstractC21421318lc.LIZ(), abstractC21421318lc.LIZJ, abstractC21421318lc.LIZIZ, abstractC21421318lc instanceof C21421118la, false);
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        C215181192y c215181192y = (C215181192y) aCallableS431S0100000_44.l0;
        c215181192y.getClass();
        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
        if (iFeedAdTraceLogServiceLJ != null) {
            iFeedAdTraceLogServiceLJ.LIZJ(c215181192y.LJ, c215181192y.LJJIIJ);
            return null;
        }
        return null;
    }

    public static final Object call$2(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomXiGuaRelativeBarProvider feedBottomXiGuaRelativeBarProvider = (FeedBottomXiGuaRelativeBarProvider) aCallableS431S0100000_44.l0;
        handlerMain.post(new Runnable() { // from class: X.19NI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = feedBottomXiGuaRelativeBarProvider.c;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("barView");
                    view = null;
                }
                if (view.getGlobalVisibleRect(new Rect())) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomXiGuaRelativeBarProvider feedBottomXiGuaRelativeBarProvider2 = feedBottomXiGuaRelativeBarProvider;
                    handlerLIZIZ.post(new Runnable() { // from class: X.19NH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Aweme aweme;
                            FeedBottomXiGuaRelativeVideoPresenter.Companion companion = FeedBottomXiGuaRelativeVideoPresenter.x;
                            VideoItemParams videoItemParams = feedBottomXiGuaRelativeBarProvider2.d;
                            if (videoItemParams != null) {
                                aweme = videoItemParams.getAweme();
                            } else {
                                aweme = null;
                            }
                            FeedBottomXiGuaRelativeBarProvider feedBottomXiGuaRelativeBarProvider3 = feedBottomXiGuaRelativeBarProvider2;
                            XiguaRelatedBarStruct xiguaRelatedBarStruct = feedBottomXiGuaRelativeBarProvider3.e;
                            VideoItemParams videoItemParams2 = feedBottomXiGuaRelativeBarProvider3.d;
                            companion.getClass();
                            FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILIIL(aweme, videoItemParams2, xiguaRelatedBarStruct, "mp_show");
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$33(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        ALog.i("DevelopManager", "do bind debug aweme user");
        int iLIZIZ = ((AbstractC21421318lc) aCallableS431S0100000_44.l0).LIZIZ();
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS431S0100000_44.l0;
        return DevelopModeApi.LIZ(iLIZIZ, abstractC21421318lc.LJFF, abstractC21421318lc.LIZ, abstractC21421318lc.LIZIZ);
    }

    public static final Object call$5(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        Handler handlerMain = QExecutor.INSTANCE.main();
        final FeedBottomXiGuaRelativeVideoPresenter feedBottomXiGuaRelativeVideoPresenter = (FeedBottomXiGuaRelativeVideoPresenter) aCallableS431S0100000_44.l0;
        handlerMain.post(new Runnable() { // from class: X.19NC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJIL = feedBottomXiGuaRelativeVideoPresenter.getQuery().LJJIJIL();
                if (viewLJJIJIL != null && viewLJJIJIL.getGlobalVisibleRect(new Rect())) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final FeedBottomXiGuaRelativeVideoPresenter feedBottomXiGuaRelativeVideoPresenter2 = feedBottomXiGuaRelativeVideoPresenter;
                    handlerLIZIZ.post(new Runnable() { // from class: X.19NB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            XiguaRelatedBarStruct xiguaRelatedBarStruct;
                            FeedBottomXiGuaRelativeVideoPresenter.Companion companion = FeedBottomXiGuaRelativeVideoPresenter.x;
                            Aweme awemeLJJIJLIJ = feedBottomXiGuaRelativeVideoPresenter2.LJJIJLIJ();
                            Aweme awemeLJJIJLIJ2 = feedBottomXiGuaRelativeVideoPresenter2.LJJIJLIJ();
                            if (awemeLJJIJLIJ2 != null) {
                                xiguaRelatedBarStruct = awemeLJJIJLIJ2.xiguaRelatedBar;
                            } else {
                                xiguaRelatedBarStruct = null;
                            }
                            VideoItemParams videoItemParamsLJJIZ = feedBottomXiGuaRelativeVideoPresenter2.LJJIZ();
                            companion.getClass();
                            FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILIIL(awemeLJJIJLIJ, videoItemParamsLJJIZ, xiguaRelatedBarStruct, "mp_show");
                        }
                    });
                }
            }
        });
        return null;
    }

    public static final Object call$8(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "finish image scan,release scanner.");
        ((IQRCodeScanner) aCallableS431S0100000_44.l0).stopPicScan();
        ((IQRCodeScanner) aCallableS431S0100000_44.l0).release();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        FeedBottomPushGuidePresenter feedBottomPushGuidePresenter = (FeedBottomPushGuidePresenter) aCallableS431S0100000_44.l0;
        feedBottomPushGuidePresenter.f10026t.add(feedBottomPushGuidePresenter.LJJJJLI().LIZIZ().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(feedBottomPushGuidePresenter, 123), 46), new AConsumerS131S0100000_44((Function1) AFLambdaS362S0000000_9.get$arr$(133), 46)));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        IFeedAnchorFrameworkService iFeedAnchorFrameworkService;
        C1007470cDO c1007470cDOE = ((FeedAnchorFrameworkPresenter) aCallableS431S0100000_44.l0).e();
        FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = (FeedAnchorFrameworkPresenter) aCallableS431S0100000_44.l0;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = feedAnchorFrameworkPresenter.f;
        if (commonAnchorBasicInfoStruct != null && (iFeedAnchorFrameworkService = feedAnchorFrameworkPresenter.e) != null) {
            VideoItemParams videoItemParams = feedAnchorFrameworkPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s990678461(...)");
            HashMap<String, String> mapLJI = iFeedAnchorFrameworkService.LJI(videoItemParams, commonAnchorBasicInfoStruct, feedAnchorFrameworkPresenter.d);
            if (mapLJI != null) {
                for (Map.Entry<String, String> entry : mapLJI.entrySet()) {
                    C1080250e6m.LIZJ(c1007470cDOE, entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", c1007470cDOE.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter", "com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter$mobAnchorShow$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$15(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        String str2;
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS431S0100000_44.l0;
        String str3 = abstractC21421318lc.LIZJ;
        String str4 = abstractC21421318lc.LIZIZ;
        boolean z = abstractC21421318lc instanceof C21421118la;
        int iLIZ = abstractC21421318lc.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (iLIZ != 2 && iLIZ != 7) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str);
        jSONObject.putOpt("mp_id", str3);
        jSONObject.putOpt("mp_name", str4);
        if (z) {
            str2 = "sandbox";
        } else {
            str2 = "formal";
        }
        jSONObject.putOpt("code_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_test_popup_show", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpRiskRemindShow", "(Ljava/lang/String;Ljava/lang/String;ZI)V", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        Pair<IAdCommonApi, C18WB> pairLIZ;
        String str = (String) ((C18WA) aCallableS431S0100000_44.l0).a.invoke();
        if (!C20464714vi.LIZIZ(str) && (pairLIZ = C18WI.LIZ()) != null) {
            try {
                IAdCommonApi iAdCommonApi = (IAdCommonApi) pairLIZ.first;
                List<Header> listLIZ = C1147780frh.LIZ(((C18WB) pairLIZ.second).LIZIZ());
                Map<String, String> mapLJ = ((C18WB) pairLIZ.second).LJ();
                if (mapLJ == null) {
                    mapLJ = new HashMap<>();
                }
                iAdCommonApi.doPostForm(str, mapLJ, null, listLIZ, true).execute();
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.se.bda4", "rea1sensto9renet", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static final Object call$28(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        C21414918ka c21414918ka = (C21414918ka) aCallableS431S0100000_44.l0;
        String strLIZ = c21414918ka.LIZ(c21414918ka.LJII, c21414918ka.LJIIIZ);
        c21414918ka.LJII = strLIZ;
        try {
            String strLIZIZ = c21414918ka.LIZIZ(strLIZ);
            JSONObject jSONObject = new JSONObject(strLIZIZ);
            jSONObject.put("_raw", strLIZIZ);
            return jSONObject;
        } catch (HttpResponseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "reanddeld", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e;
            JSONObject jSONObject2 = new JSONObject();
            c21414918ka.LIZLLL(e.getStatusCode(), e.getMessage(), "", jSONObject2);
            return jSONObject2;
        } catch (ApiServerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro19", "reanddeld", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e2;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("_raw", e2.getResponse());
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fet1.pro19", "reanddeld", "org/json/JSONException", ProfileManager.VERSION);
            }
            c21414918ka.LIZLLL(e2.getErrorCode(), e2.getErrorMsg(), e2.getPrompt(), jSONObject3);
            return jSONObject3;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.web.j.fet1.pro19", "reanddeld", "java/lang/Exception", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e4;
            JSONObject jSONObject4 = new JSONObject();
            c21414918ka.LIZLLL(-408, e4.getMessage(), "", jSONObject4);
            return jSONObject4;
        }
    }

    public static final Object call$35(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        String str2;
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS431S0100000_44.l0;
        String str3 = abstractC21421318lc.LIZJ;
        String str4 = abstractC21421318lc.LIZIZ;
        Integer numValueOf = Integer.valueOf(abstractC21421318lc.LIZIZ());
        int iLIZ = abstractC21421318lc.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (iLIZ != 2 && iLIZ != 7) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            jSONObject.putOpt("bind_type", "admin");
        } else {
            if (iLIZ != 2 && iLIZ != 7) {
                str2 = "microapp";
            } else {
                str2 = "microgame";
            }
            jSONObject.putOpt("bind_type", str2);
            jSONObject.putOpt("mp_id", str3);
            jSONObject.putOpt("mp_name", str4);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_testpage_click", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpJoinPageClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$7(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        try {
            LightMissionNetApi.LightMissionApi lightMissionApi = C19D4.LIZ;
            if (lightMissionApi != null) {
                JSONObject jSONObject = new JSONObject();
                C19E3 c19e3 = (C19E3) aCallableS431S0100000_44.l0;
                jSONObject.put("msg_type", 40001);
                jSONObject.put("update_type", c19e3.LIZJ);
                jSONObject.put("mission_id", c19e3.LIZ);
                jSONObject.put("requirement_id", c19e3.LIZIZ);
                jSONObject.put("search_word", c19e3.LIZLLL);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                ListenableFuture<String> listenableFutureReportEvent = lightMissionApi.reportEvent(4, new TypedByteArray("application/json", bytes, new String[0]));
                if (listenableFutureReportEvent != null) {
                    String str = listenableFutureReportEvent.get();
                    if (str != null) {
                        return str;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.fly.FlyBoxMissionNetApi$reportSearchStayPageEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return Unit.INSTANCE;
        }
    }

    public static final Object call$9(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        String str2;
        BaseScanAuthActivity baseScanAuthActivity = (BaseScanAuthActivity) aCallableS431S0100000_44.l0;
        AbstractC21421318lc abstractC21421318lc = baseScanAuthActivity.e;
        String str3 = abstractC21421318lc.LIZJ;
        String str4 = abstractC21421318lc.LIZIZ;
        Integer numValueOf = Integer.valueOf(abstractC21421318lc.LIZIZ());
        int iLIZ = baseScanAuthActivity.e.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (iLIZ != 2 && iLIZ != 7) {
            str = "micro_app";
        } else {
            str = "micro_game";
        }
        jSONObject.putOpt("_param_for_special", str);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            jSONObject.putOpt("bind_type", "admin");
        } else {
            if (iLIZ != 2 && iLIZ != 7) {
                str2 = "microapp";
            } else {
                str2 = "microgame";
            }
            jSONObject.putOpt("bind_type", str2);
            jSONObject.putOpt("mp_id", str3);
            jSONObject.putOpt("mp_name", str4);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_developer_testpage_show", jSONObject, "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "com.ss.android.ugc.aweme.sandbox.event.DevelopModeEventReporter", "mpJoinPageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$25(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        SsResponse<String> ssResponseExecute;
        String strLIZJ;
        C21414918ka c21414918ka = (C21414918ka) aCallableS431S0100000_44.l0;
        c21414918ka.LJII = c21414918ka.LIZ(c21414918ka.LJII, c21414918ka.LJIIIZ);
        String str = "";
        try {
            try {
                ArrayList arrayList = new ArrayList();
                List<Header> list = c21414918ka.LJIIL;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Header header = (Header) it.next();
                        arrayList.add(new Header(header.getName(), header.getValue()));
                    }
                }
                ssResponseExecute = c21414918ka.LJIIJJI.doGet(c21414918ka.LJII, (Map<String, String>) null, arrayList).execute();
                strLIZJ = c21414918ka.LIZJ(ssResponseExecute.headers());
            } catch (ApiServerException e) {
                e = e;
            }
            try {
                String strBody = ssResponseExecute.body();
                JSONObject jSONObject = new JSONObject(strBody);
                Api.LIZIZ(strBody, c21414918ka.LJII, jSONObject);
                jSONObject.put("_AME_Header_RequestID", strLIZJ);
                jSONObject.put("_raw", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return jSONObject;
            } catch (ApiServerException e2) {
                e = e2;
                str = strLIZJ;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "retbacend", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                c21414918ka.LJIILJJIL = e;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("_raw", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(e.getResponse()).put("_AME_Header_RequestID", str)));
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fet1.pro19", "retbacend", "org/json/JSONException", ProfileManager.VERSION);
                }
                c21414918ka.LIZLLL(e.getErrorCode(), e.getErrorMsg(), e.getPrompt(), jSONObject2);
                return jSONObject2;
            }
        } catch (HttpResponseException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.web.j.fet1.pro19", "retbacend", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e4;
            JSONObject jSONObject3 = new JSONObject();
            c21414918ka.LIZLLL(e4.getStatusCode(), e4.getMessage(), "", jSONObject3);
            return jSONObject3;
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.web.j.fet1.pro19", "retbacend", "java/lang/Exception", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e5;
            JSONObject jSONObject4 = new JSONObject();
            c21414918ka.LIZLLL(-408, e5.getMessage(), "", jSONObject4);
            return jSONObject4;
        }
    }

    public static final Object call$27(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        SsResponse ssResponseLIZIZ;
        String str2;
        C21414918ka c21414918ka = (C21414918ka) aCallableS431S0100000_44.l0;
        String strLIZ = c21414918ka.LIZ(c21414918ka.LJII, c21414918ka.LJIIIZ);
        c21414918ka.LJII = strLIZ;
        String strLIZJ = "";
        try {
            try {
                JSONObject jSONObject = c21414918ka.LJIIJ;
                String str3 = c21414918ka.LJIILIIL;
                if (str3 == null) {
                    str3 = "application/x-www-form-urlencoded";
                }
                ssResponseLIZIZ = C465690I7w.LIZIZ(strLIZ, str3, jSONObject, c21414918ka.LJIIL);
                str2 = (String) ssResponseLIZIZ.body();
            } catch (HttpResponseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "reandpud", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
                c21414918ka.LJIILJJIL = e;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("code", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("errCode", e.getStatusCode());
                    jSONObject3.put("message", e.getMessage());
                    jSONObject2.put("error", jSONObject3);
                    return jSONObject2;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro19", "reandpud", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return jSONObject2;
                }
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            strLIZJ = c21414918ka.LIZJ(ssResponseLIZIZ.headers());
            jSONObject4.put("code", 1);
            jSONObject4.put("response", new JSONObject(str2).put("_AME_Header_RequestID", strLIZJ));
            jSONObject4.put("_raw", str2);
            return jSONObject4;
        } catch (Exception e4) {
            e = e4;
            str = strLIZJ;
            strLIZJ = str2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "reandpud", "java/lang/Exception", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("code", 0);
                jSONObject5.put("response", new JSONObject(strLIZJ).put("_AME_Header_RequestID", str));
                jSONObject5.put("_raw", strLIZJ);
                return jSONObject5;
            } catch (JSONException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.web.j.fet1.pro19", "reandpud", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                return jSONObject5;
            }
        }
    }

    public static final Object call$29(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String strLIZJ;
        String strBody;
        C21415118kc c21415118kc = (C21415118kc) aCallableS431S0100000_44.l0;
        String strLIZ = c21415118kc.LIZ(c21415118kc.LJII, c21415118kc.LJIIIZ);
        c21415118kc.LJII = strLIZ;
        try {
            try {
                SsResponse<String> ssResponseExecute = c21415118kc.LJIJ.doGet(strLIZ, (Map<String, String>) null, c21415118kc.LJIIJJI).execute();
                strBody = ssResponseExecute.body();
                strLIZJ = c21415118kc.LIZJ(ssResponseExecute.headers());
            } catch (ApiServerException e) {
                e = e;
                strLIZJ = "";
            }
            try {
                JSONObject jSONObject = new JSONObject(strBody);
                Api.LIZIZ(strBody, c21415118kc.LJII, jSONObject);
                jSONObject.put("_raw", strBody);
                jSONObject.put("code", 1);
                jSONObject.put("response", new JSONObject(strBody).put("_AME_Header_RequestID", strLIZJ));
                return jSONObject;
            } catch (ApiServerException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro22", "retbacend", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                c21415118kc.LJIILIIL = e;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("_raw", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(e.getResponse()).put("_AME_Header_RequestID", strLIZJ)));
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fet1.pro22", "retbacend", "org/json/JSONException", ProfileManager.VERSION);
                }
                c21415118kc.LIZLLL(e.getErrorCode(), e.getErrorMsg(), e.getPrompt(), jSONObject2);
                return jSONObject2;
            }
        } catch (HttpResponseException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.web.j.fet1.pro22", "retbacend", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e4;
            JSONObject jSONObject3 = new JSONObject();
            c21415118kc.LIZLLL(e4.getStatusCode(), e4.getMessage(), "", jSONObject3);
            return jSONObject3;
        } catch (Exception e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.web.j.fet1.pro22", "retbacend", "java/lang/Exception", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e5;
            JSONObject jSONObject4 = new JSONObject();
            c21415118kc.LIZLLL(-408, e5.getMessage(), "", jSONObject4);
            return jSONObject4;
        }
    }

    public static final Object call$30(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        JSONObject jSONObject;
        String str2;
        String strBody;
        C21415118kc c21415118kc = (C21415118kc) aCallableS431S0100000_44.l0;
        c21415118kc.LJII = c21415118kc.LIZ(c21415118kc.LJII, c21415118kc.LJIIIZ);
        String strLIZJ = "";
        try {
            jSONObject = new JSONObject();
            str2 = c21415118kc.LJIIL;
        } catch (Exception e) {
            e = e;
            str = "";
        }
        try {
            if (str2 != null) {
                SsResponse ssResponseLIZ = C465690I7w.LIZ(c21415118kc.LJII, str2, c21415118kc.LJIIJ, c21415118kc.LJIIJJI);
                strBody = (String) ssResponseLIZ.body();
                strLIZJ = c21415118kc.LIZJ(ssResponseLIZ.headers());
            } else {
                HashMap map = new HashMap();
                JSONObject jSONObject2 = c21415118kc.LJIIJ;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, c21415118kc.LJIIJ.optString(next, ""));
                    }
                }
                Uri uri = Uri.parse(c21415118kc.LJII);
                NetworkCommonParams.LIZ(uri.getPath(), uri.getHost(), map, true);
                SsResponse<String> ssResponseExecute = c21415118kc.LJIJ.doPost(c21415118kc.LJII, map, c21415118kc.LJIIJJI).execute();
                strBody = ssResponseExecute.body();
                strLIZJ = c21415118kc.LIZJ(ssResponseExecute.headers());
                Api.LIZ(strBody, c21415118kc.LJII);
            }
            jSONObject.put("code", 1);
            jSONObject.put("response", new JSONObject(strBody).put("_AME_Header_RequestID", strLIZJ));
            jSONObject.put("_raw", strBody);
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            str = strLIZJ;
            strLIZJ = strBody;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro22", "reandpod", "java/lang/Exception", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("code", 0);
                jSONObject3.put("response", new JSONObject(strLIZJ).put("_AME_Header_RequestID", str));
                jSONObject3.put("_raw", strLIZJ);
                return jSONObject3;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fet1.pro22", "reandpod", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                return jSONObject3;
            }
        }
    }

    public static final Object call$31(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        C21415118kc c21415118kc = (C21415118kc) aCallableS431S0100000_44.l0;
        String strLIZ = c21415118kc.LIZ(c21415118kc.LJII, c21415118kc.LJIIIZ);
        c21415118kc.LJII = strLIZ;
        String strLIZJ = "";
        try {
            JSONObject jSONObject = c21415118kc.LJIIJ;
            String str2 = c21415118kc.LJIIL;
            if (str2 == null) {
                str2 = "application/x-www-form-urlencoded";
            }
            SsResponse ssResponseLIZIZ = C465690I7w.LIZIZ(strLIZ, str2, jSONObject, c21415118kc.LJIIJJI);
            String str3 = (String) ssResponseLIZIZ.body();
            try {
                JSONObject jSONObject2 = new JSONObject();
                strLIZJ = c21415118kc.LIZJ(ssResponseLIZIZ.headers());
                jSONObject2.put("code", 1);
                jSONObject2.put("response", new JSONObject(str3).put("_AME_Header_RequestID", strLIZJ));
                jSONObject2.put("_raw", str3);
                return jSONObject2;
            } catch (Exception e) {
                e = e;
                str = strLIZJ;
                strLIZJ = str3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro22", "reandpud", "java/lang/Exception", ProfileManager.VERSION);
                c21415118kc.LJIILIIL = e;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("code", 0);
                    jSONObject3.put("response", new JSONObject(strLIZJ).put("_AME_Header_RequestID", str));
                    jSONObject3.put("_raw", strLIZJ);
                    return jSONObject3;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro22", "reandpud", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return jSONObject3;
                }
            }
        } catch (Exception e3) {
            e = e3;
            str = "";
        }
    }

    public static final Object call$32(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        C21415118kc c21415118kc = (C21415118kc) aCallableS431S0100000_44.l0;
        String strLIZ = c21415118kc.LIZ(c21415118kc.LJII, c21415118kc.LJIIIZ);
        c21415118kc.LJII = strLIZ;
        try {
            String strLIZIZ = c21415118kc.LIZIZ(strLIZ);
            JSONObject jSONObject = new JSONObject(strLIZIZ);
            jSONObject.put("_raw", strLIZIZ);
            jSONObject.put("code", 1);
            jSONObject.put("response", new JSONObject(strLIZIZ));
            return jSONObject;
        } catch (HttpResponseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro22", "reanddeld", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e;
            JSONObject jSONObject2 = new JSONObject();
            c21415118kc.LIZLLL(e.getStatusCode(), e.getMessage(), "", jSONObject2);
            return jSONObject2;
        } catch (ApiServerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro22", "reanddeld", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e2;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("_raw", e2.getResponse());
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.web.j.fet1.pro22", "reanddeld", "org/json/JSONException", ProfileManager.VERSION);
            }
            c21415118kc.LIZLLL(e2.getErrorCode(), e2.getErrorMsg(), e2.getPrompt(), jSONObject3);
            return jSONObject3;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.web.j.fet1.pro22", "reanddeld", "java/lang/Exception", ProfileManager.VERSION);
            c21415118kc.LJIILIIL = e4;
            JSONObject jSONObject4 = new JSONObject();
            c21415118kc.LIZLLL(-408, e4.getMessage(), "", jSONObject4);
            return jSONObject4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0 A[PHI: r2
      0x00f0: PHI (r2v4 java.lang.String) = (r2v10 java.lang.String), (r2v12 java.lang.String) binds: [B:24:0x00b2, B:22:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$18(Y.ACallableS431S0100000_44 r13) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS431S0100000_44.call$18(Y.ACallableS431S0100000_44):java.lang.Object");
    }

    public static final Object call$20(ACallableS431S0100000_44 aCallableS431S0100000_44) throws NetworkNotAvailabeException {
        int status;
        C21414618kX c21414618kX = (C21414618kX) aCallableS431S0100000_44.l0;
        c21414618kX.LJFF = c21414618kX.LIZ(c21414618kX.LJII, c21414618kX.LJFF);
        List<Header> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                XRequestNetworkApi xRequestNetworkApi = c21414618kX.LJIILLIIL;
                String str = c21414618kX.LJFF;
                Intrinsics.checkNotNull(str);
                List<Header> listEmptyList2 = c21414618kX.LJIIIZ;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                SsResponse<String> ssResponseExecute = xRequestNetworkApi.doDelete(str, listEmptyList2).execute();
                Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "execute(...)");
                String strBody = ssResponseExecute.body();
                Response responseRaw = ssResponseExecute.raw();
                if (responseRaw != null) {
                    status = responseRaw.getStatus();
                    listEmptyList = responseRaw.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "getHeaders(...)");
                } else {
                    status = CameraPositionSearchWaitTime.DEFAULT;
                }
                List<Header> listHeaders = ssResponseExecute.headers();
                Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                String strLIZIZ = c21414618kX.LIZIZ(listHeaders);
                JSONObject jSONObject = new JSONObject(strBody);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("httpCode", Integer.valueOf(status));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                for (Header header : listEmptyList) {
                    arrayList.add(TuplesKt.to(header.getName(), header.getValue()));
                }
                linkedHashMap.put("headers", MapsKt__MapsKt.toMap(arrayList));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap2.put(next, jSONObject.get(next));
                }
                linkedHashMap.put("_AME_Header_RequestID", strLIZIZ);
                linkedHashMap.put("response", linkedHashMap2);
                String str2 = strBody;
                if (str2 != null) {
                    linkedHashMap.put("_raw", str2);
                    return linkedHashMap;
                }
                return linkedHashMap;
            }
            throw new NetworkNotAvailabeException();
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.xp", "reanddeld", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e.getStatusCode(), e.getMessage(), linkedHashMap3);
            return linkedHashMap3;
        } catch (NetworkNotAvailabeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.n.xp", "reanddeld", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            C21414618kX.LIZJ(-1001, -408, e2.getMessage(), linkedHashMap4);
            return linkedHashMap4;
        } catch (HttpResponseException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.n.xp", "reanddeld", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e3.getStatusCode(), e3.getMessage(), linkedHashMap5);
            return linkedHashMap5;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xb.n.xp", "reanddeld", "java/lang/Exception", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C21414618kX.LIZJ(0, -408, e4.getMessage(), linkedHashMap6);
            return linkedHashMap6;
        }
    }

    public static final Object call$22(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        JSONObject jSONObject;
        int status;
        C21414618kX c21414618kX = (C21414618kX) aCallableS431S0100000_44.l0;
        c21414618kX.LJFF = c21414618kX.LIZ(c21414618kX.LJII, c21414618kX.LJFF);
        List<Header> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            List<Header> arrayList = c21414618kX.LJIIIZ;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            c21414618kX.LJIIIZ = arrayList;
            if (c21414618kX.LJIIJ != null) {
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.retrofit2.client.Header>");
                TypeIntrinsics.asMutableList(arrayList).add(new Header("Content-Type", c21414618kX.LJIIJ));
            } else {
                Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.retrofit2.client.Header>");
                TypeIntrinsics.asMutableList(arrayList).add(new Header("Content-Type", "application/x-www-form-urlencoded"));
            }
            XReadableMap xReadableMap = c21414618kX.LJIIIIZZ;
            if (xReadableMap != null) {
                XReadableJSONUtils xReadableJSONUtils = XReadableJSONUtils.INSTANCE;
                Intrinsics.checkNotNull(xReadableMap);
                jSONObject = xReadableJSONUtils.xReadableMapToJSONObject(xReadableMap);
            } else {
                jSONObject = new JSONObject();
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            TypedByteArray typedByteArray = new TypedByteArray(c21414618kX.LJIIJ, bytes, new String[0]);
            XRequestNetworkApi xRequestNetworkApi = c21414618kX.LJIILLIIL;
            String str = c21414618kX.LJFF;
            Intrinsics.checkNotNull(str);
            SsResponse<String> ssResponseExecute = xRequestNetworkApi.putBody(str, typedByteArray, c21414618kX.LJIIIZ).execute();
            String strBody = ssResponseExecute.body();
            Response responseRaw = ssResponseExecute.raw();
            if (responseRaw != null) {
                status = responseRaw.getStatus();
                listEmptyList = responseRaw.getHeaders();
                Intrinsics.checkNotNullExpressionValue(listEmptyList, "getHeaders(...)");
            } else {
                status = CameraPositionSearchWaitTime.DEFAULT;
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            String strLIZIZ = c21414618kX.LIZIZ(listHeaders);
            JSONObject jSONObject2 = new JSONObject(strBody);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 1);
            linkedHashMap.put("httpCode", Integer.valueOf(status));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            for (Header header : listEmptyList) {
                arrayList2.add(TuplesKt.to(header.getName(), header.getValue()));
            }
            linkedHashMap.put("headers", MapsKt__MapsKt.toMap(arrayList2));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap2.put(next, jSONObject2.get(next));
            }
            linkedHashMap.put("_AME_Header_RequestID", strLIZIZ);
            linkedHashMap.put("response", linkedHashMap2);
            String str2 = strBody;
            if (str2 != null) {
                linkedHashMap.put("_raw", str2);
                return linkedHashMap;
            }
            return linkedHashMap;
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.xp", "reandpud", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e.getStatusCode(), e.getMessage(), linkedHashMap3);
            return linkedHashMap3;
        } catch (NetworkNotAvailabeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.n.xp", "reandpud", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            C21414618kX.LIZJ(-1001, -408, e2.getMessage(), linkedHashMap4);
            return linkedHashMap4;
        } catch (HttpResponseException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.n.xp", "reandpud", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e3.getStatusCode(), e3.getMessage(), linkedHashMap5);
            return linkedHashMap5;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xb.n.xp", "reandpud", "java/lang/Exception", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C21414618kX.LIZJ(0, -408, e4.getMessage(), linkedHashMap6);
            return linkedHashMap6;
        }
    }

    public static final Object call$23(ACallableS431S0100000_44 aCallableS431S0100000_44) {
        int status;
        C21414618kX c21414618kX = (C21414618kX) aCallableS431S0100000_44.l0;
        c21414618kX.LJFF = c21414618kX.LIZ(c21414618kX.LJII, c21414618kX.LJFF);
        List<Header> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            XRequestNetworkApi xRequestNetworkApi = c21414618kX.LJIILLIIL;
            String str = c21414618kX.LJFF;
            Intrinsics.checkNotNull(str);
            List<Header> listEmptyList2 = c21414618kX.LJIIIZ;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            SsResponse<String> ssResponseExecute = xRequestNetworkApi.doGet(str, null, listEmptyList2).execute();
            Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "execute(...)");
            String strBody = ssResponseExecute.body();
            Intrinsics.checkNotNullExpressionValue(strBody, "body(...)");
            String str2 = strBody;
            Response responseRaw = ssResponseExecute.raw();
            if (responseRaw != null) {
                status = responseRaw.getStatus();
                listEmptyList = responseRaw.getHeaders();
                Intrinsics.checkNotNullExpressionValue(listEmptyList, "getHeaders(...)");
            } else {
                status = CameraPositionSearchWaitTime.DEFAULT;
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            String strLIZIZ = c21414618kX.LIZIZ(listHeaders);
            JSONObject jSONObject = new JSONObject(str2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 1);
            linkedHashMap.put("httpCode", Integer.valueOf(status));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            for (Header header : listEmptyList) {
                arrayList.add(TuplesKt.to(header.getName(), header.getValue()));
            }
            linkedHashMap.put("headers", MapsKt__MapsKt.toMap(arrayList));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap2.put(next, jSONObject.get(next));
            }
            linkedHashMap.put("_AME_Header_RequestID", strLIZIZ);
            linkedHashMap.put("response", linkedHashMap2);
            return linkedHashMap;
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.xp", "retbacend", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e.getStatusCode(), e.getMessage(), linkedHashMap3);
            return linkedHashMap3;
        } catch (NetworkNotAvailabeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.n.xp", "retbacend", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            C21414618kX.LIZJ(-1001, -408, e2.getMessage(), linkedHashMap4);
            return linkedHashMap4;
        } catch (HttpResponseException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.n.xp", "retbacend", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e3.getStatusCode(), e3.getMessage(), linkedHashMap5);
            return linkedHashMap5;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xb.n.xp", "retbacend", "java/lang/Exception", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C21414618kX.LIZJ(0, -408, e4.getMessage(), linkedHashMap6);
            return linkedHashMap6;
        }
    }

    public static final Object call$26(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        String str;
        String strLIZJ;
        C21414918ka c21414918ka = (C21414918ka) aCallableS431S0100000_44.l0;
        c21414918ka.LJII = c21414918ka.LIZ(c21414918ka.LJII, c21414918ka.LJIIIZ);
        String str2 = "";
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                String strBody = c21414918ka.LJIILIIL;
                try {
                    if (strBody != null) {
                        SsResponse ssResponseLIZ = C465690I7w.LIZ(c21414918ka.LJII, strBody, c21414918ka.LJIIJ, c21414918ka.LJIIL);
                        strBody = (String) ssResponseLIZ.body();
                        strLIZJ = c21414918ka.LIZJ(ssResponseLIZ.headers());
                    } else {
                        HashMap map = new HashMap();
                        JSONObject jSONObject2 = c21414918ka.LJIIJ;
                        if (jSONObject2 != null) {
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                map.put(next, c21414918ka.LJIIJ.optString(next, ""));
                            }
                        }
                        Uri uri = Uri.parse(c21414918ka.LJII);
                        NetworkCommonParams.LIZ(uri.getPath(), uri.getHost(), map, true);
                        SsResponse<String> ssResponseExecute = c21414918ka.LJIIJJI.doPost(c21414918ka.LJII, map).execute();
                        strBody = ssResponseExecute.body();
                        strLIZJ = c21414918ka.LIZJ(ssResponseExecute.headers());
                        Api.LIZ(strBody, c21414918ka.LJII);
                    }
                    str = strLIZJ;
                    str2 = strBody;
                    try {
                        jSONObject.put("code", 1);
                        jSONObject.put("response", new JSONObject(str2).put("_AME_Header_RequestID", str));
                        jSONObject.put("_raw", str2);
                        return jSONObject;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "reandpod", "java/lang/Exception", ProfileManager.VERSION);
                        c21414918ka.LJIILJJIL = e;
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("code", 0);
                            jSONObject3.put("response", new JSONObject(str2).put("_AME_Header_RequestID", str));
                            jSONObject3.put("_raw", str2);
                            return jSONObject3;
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro19", "reandpod", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            return jSONObject3;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = str2;
                    str2 = strBody;
                }
            } catch (Exception e4) {
                e = e4;
                str = "";
            }
        } catch (HttpResponseException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.web.j.fet1.pro19", "reandpod", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414918ka.LJIILJJIL = e5;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("code", 0);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("errCode", e5.getStatusCode());
                jSONObject5.put("message", e5.getMessage());
                jSONObject4.put("error", jSONObject5);
                return jSONObject4;
            } catch (JSONException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.web.j.fet1.pro19", "reandpod", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                return jSONObject4;
            }
        }
    }

    public static final Object call$21(ACallableS431S0100000_44 aCallableS431S0100000_44) throws JSONException {
        JSONObject jSONObject;
        SsResponse<String> ssResponseExecute;
        String path;
        String strValueOf;
        boolean z;
        String strBody;
        int status;
        C21414618kX c21414618kX = (C21414618kX) aCallableS431S0100000_44.l0;
        c21414618kX.LJFF = c21414618kX.LIZ(c21414618kX.LJII, c21414618kX.LJFF);
        List<Header> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        try {
            List<Header> arrayList = c21414618kX.LJIIIZ;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            c21414618kX.LJIIIZ = arrayList;
            String str = c21414618kX.LJIIJ;
            if (str == null) {
                str = "application/x-www-form-urlencoded";
            }
            Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.retrofit2.client.Header>");
            TypeIntrinsics.asMutableList(arrayList).add(new Header("Content-Type", str));
            XReadableMap xReadableMap = c21414618kX.LJIIIIZZ;
            if (xReadableMap != null) {
                XReadableJSONUtils xReadableJSONUtils = XReadableJSONUtils.INSTANCE;
                Intrinsics.checkNotNull(xReadableMap);
                jSONObject = xReadableJSONUtils.xReadableMapToJSONObject(xReadableMap);
            } else {
                jSONObject = new JSONObject();
            }
            if (c21414618kX.LJIIJ != null) {
                String str2 = c21414618kX.LJFF;
                Intrinsics.checkNotNull(str2);
                ssResponseExecute = C465690I7w.LIZ(str2, c21414618kX.LJIIJ, jSONObject, c21414618kX.LJIIIZ);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof Integer) {
                        strValueOf = String.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, next));
                    } else if (obj instanceof Double) {
                        strValueOf = String.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, next));
                    } else if (obj instanceof Long) {
                        strValueOf = String.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, next));
                    } else if (obj instanceof String) {
                        strValueOf = JSONObjectProtectorUtils.getString(jSONObject, next);
                    } else if (obj instanceof Boolean) {
                        strValueOf = String.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, next));
                    } else {
                        strValueOf = "";
                    }
                    Intrinsics.checkNotNull(strValueOf);
                    if (strValueOf.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        strValueOf = null;
                    }
                    if (strValueOf != null) {
                        linkedHashMap.put(next, strValueOf);
                    }
                }
                Uri uri = Uri.parse(c21414618kX.LJFF);
                String host = uri.getHost();
                if (host != null && (path = uri.getPath()) != null) {
                    NetworkCommonParams.loadTo$default(linkedHashMap, path, host, true, null, null, 48, null);
                }
                XRequestNetworkApi xRequestNetworkApi = c21414618kX.LJIILLIIL;
                String str3 = c21414618kX.LJFF;
                Intrinsics.checkNotNull(str3);
                List<Header> listEmptyList2 = c21414618kX.LJIIIZ;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                ssResponseExecute = xRequestNetworkApi.doPost(str3, 0, linkedHashMap, listEmptyList2).execute();
            }
            if (ssResponseExecute == null) {
                strBody = null;
            } else {
                strBody = ssResponseExecute.body();
            }
            Intrinsics.checkNotNull(ssResponseExecute);
            List<Header> listHeaders = ssResponseExecute.headers();
            Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
            String strLIZIZ = c21414618kX.LIZIZ(listHeaders);
            Response responseRaw = ssResponseExecute.raw();
            if (responseRaw != null) {
                status = responseRaw.getStatus();
                listEmptyList = responseRaw.getHeaders();
                Intrinsics.checkNotNullExpressionValue(listEmptyList, "getHeaders(...)");
            } else {
                status = CameraPositionSearchWaitTime.DEFAULT;
            }
            JSONObject jSONObject2 = new JSONObject(strBody);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("code", 1);
            linkedHashMap2.put("httpCode", Integer.valueOf(status));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            for (Header header : listEmptyList) {
                arrayList2.add(TuplesKt.to(header.getName(), header.getValue()));
            }
            linkedHashMap2.put("headers", MapsKt__MapsKt.toMap(arrayList2));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                linkedHashMap3.put(next2, jSONObject2.get(next2));
            }
            linkedHashMap2.put("_AME_Header_RequestID", strLIZIZ);
            linkedHashMap2.put("response", linkedHashMap3);
            if (strBody != null) {
                linkedHashMap2.put("_raw", strBody);
                return linkedHashMap2;
            }
            return linkedHashMap2;
        } catch (CronetIOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.n.xp", "reandpod", "com/bytedance/frameworks/baselib/network/http/cronet/impl/CronetIOException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e.getStatusCode(), e.getMessage(), linkedHashMap4);
            return linkedHashMap4;
        } catch (NetworkNotAvailabeException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.n.xp", "reandpod", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            C21414618kX.LIZJ(-1001, -408, e2.getMessage(), linkedHashMap5);
            return linkedHashMap5;
        } catch (HttpResponseException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.n.xp", "reandpod", "com/ss/android/http/legacy/client/HttpResponseException", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C21414618kX.LIZJ(0, e3.getStatusCode(), e3.getMessage(), linkedHashMap6);
            return linkedHashMap6;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xb.n.xp", "reandpod", "java/lang/Exception", ProfileManager.VERSION);
            c21414618kX.getClass();
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            C21414618kX.LIZJ(0, -408, e4.getMessage(), linkedHashMap7);
            return linkedHashMap7;
        }
    }

    public ACallableS431S0100000_44(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS431S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS431S0100000_44(AbstractC21421318lc abstractC21421318lc, int i) {
        this.$t = i;
        switch (i) {
            case 13:
            case 14:
            case 15:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                this.l0 = abstractC21421318lc;
                break;
            default:
                this.l0 = abstractC21421318lc;
                break;
        }
    }
}
