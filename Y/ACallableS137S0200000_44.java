package Y;

import X.AbstractC21421318lc;
import X.C0H3H;
import X.C0H3I;
import X.C0H3K;
import X.C1007470cDO;
import X.C1068910doU;
import X.C1080250e6m;
import X.C10G3;
import X.C1227850hwq;
import X.C1414210mnQ;
import X.C1499270p0c;
import X.C18GV;
import X.C18GX;
import X.C18I1;
import X.C18J6;
import X.C18J8;
import X.C18JJ;
import X.C18JK;
import X.C18JL;
import X.C18JN;
import X.C18JO;
import X.C18JP;
import X.C18JR;
import X.C18JX;
import X.C18N3;
import X.C18N5;
import X.C18N8;
import X.C19D4;
import X.C19E4;
import X.C19E5;
import X.C19E6;
import X.C19RT;
import X.C1IUN;
import X.C21302718Ic;
import X.C21304218Ir;
import X.C21304618Iv;
import X.C21304818Ix;
import X.C21306418Jn;
import X.C21569919Mw;
import X.C21588019Tv;
import X.InterfaceC1297170jke;
import X.InterfaceC21300818Hj;
import X.InterfaceC21302118Hw;
import X.InterfaceC21302218Hx;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.annie.bridge.method.abs.DeleteCalendarEventResultModel;
import com.bytedance.android.annie.bridge.method.abs.ReadCalendarEventResultModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashLifecycleDelegate;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.calendar.model.CalendarErrorCode;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.ChapterPrefixTransform;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.homepage.tab.top.PadMultiTabsContainer;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.aweme.sandbox.net.DevelopModeApi;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ACallableS137S0200000_44 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$11(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        return C18JO.LIZ((C18J6) aCallableS137S0200000_44.l0, (ContentResolver) aCallableS137S0200000_44.l1);
    }

    public static final Object call$12(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        return C18JN.LIZ((C18J6) aCallableS137S0200000_44.l0, (ContentResolver) aCallableS137S0200000_44.l1);
    }

    public static final Object call$15(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        ALog.i("DevelopManager", "do bind sandbox aweme user");
        String str = ((AbstractC21421318lc) aCallableS137S0200000_44.l0).LIZJ;
        ((C21569919Mw) aCallableS137S0200000_44.l1).getClass();
        String strLJI = C21569919Mw.LJI();
        ((C21569919Mw) aCallableS137S0200000_44.l1).getClass();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        AbstractC21421318lc abstractC21421318lc = (AbstractC21421318lc) aCallableS137S0200000_44.l0;
        return DevelopModeApi.LIZIZ(str, strLJI, strTryGetDeviceId, abstractC21421318lc.LJFF, abstractC21421318lc.LIZ, abstractC21421318lc.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.18XK, com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener] */
    public static final Object call$4(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        if (((SplashLifecycleDelegate) aCallableS137S0200000_44.l0).LIZIZ == null) {
            SplashLifecycleDelegate splashLifecycleDelegate = (SplashLifecycleDelegate) aCallableS137S0200000_44.l0;
            final Context context = (Context) aCallableS137S0200000_44.l1;
            ?? r2 = new WsDataReceiveListener(context) { // from class: X.18XK
                @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                public final void onReceiveMsg(WsDataHolder wsDataHolder) {
                    Object objCreateFailure;
                    JSONObject jSONObject;
                    Intrinsics.checkNotNullParameter(wsDataHolder, "<destruct>");
                    WsChannelMsg wsChannelMsg = wsDataHolder.getWsChannelMsg();
                    try {
                        if (20038 == wsChannelMsg.getService() && 1 == wsChannelMsg.getMethod()) {
                            byte[] payload = wsChannelMsg.getPayload();
                            Intrinsics.checkNotNull(payload);
                            String str = new String(payload, Charsets.UTF_8);
                            if (Intrinsics.areEqual("json", wsChannelMsg.getPayloadType())) {
                                jSONObject = new JSONObject(str);
                            } else {
                                jSONObject = null;
                            }
                            C18VN.LIZLLL.LJIILJJIL(jSONObject);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.co.com.SplashLifecycleDelegate$registerSplashConnectMessageListener$1$1", "orec1ms", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        SplashAdLogger.COMMON.e("SplashLifecycleDelegate", "registerSplashConnectMessageListener: " + thM1869exceptionOrNullimpl);
                    }
                }
            };
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) splashLifecycleDelegate.LIZJ.getValue(), r2);
            splashLifecycleDelegate.LIZIZ = r2;
            return null;
        }
        return null;
    }

    public static final Object call$8(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        Activity activity;
        if (C10G3.LIZIZ.LIZJ() || C1068910doU.LIZIZ.LIZIZ((Context) aCallableS137S0200000_44.l0)) {
            Context context = (Context) aCallableS137S0200000_44.l0;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                final PadMultiTabsContainer padMultiTabsContainer = (PadMultiTabsContainer) aCallableS137S0200000_44.l1;
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                C1227850hwq c1227850hwq = new C1227850hwq(activity);
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1BVe
                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 windowSizeUpdate) {
                        String strCurrentShowTab;
                        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                        padMultiTabsContainer.LJIIL().setHalfScreenWidth((int) ((windowSizeUpdate.LIZIZ.LIZJ / 2) + 0.5d));
                        PadMultiTabsContainer padMultiTabsContainer2 = padMultiTabsContainer;
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null) {
                            strCurrentShowTab = "homepage_hot";
                        }
                        padMultiTabsContainer2.LJIJI(strCurrentShowTab);
                        ((RunnableC2210141BVh) padMultiTabsContainer.LJJI.getValue()).LIZ(true);
                    }
                };
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        C21306418Jn params = (C21306418Jn) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String[] strArr = {params.LIZ()};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "sync_data1=?", strArr, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return DeleteCalendarEventResultModel.Code.Failed;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            C0H3H.LIZ(contentResolver, CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0))});
            if (C0H3H.LIZ(contentResolver, CalendarContract.Events.CONTENT_URI, "sync_data1=?", strArr) > 0) {
                return DeleteCalendarEventResultModel.Code.Success;
            }
            return DeleteCalendarEventResultModel.Code.Failed;
        }
        return DeleteCalendarEventResultModel.Code.Failed;
    }

    public static final Object call$6(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        C1007470cDO c1007470cDOE = ((FeedAnchorFrameworkPresenter) aCallableS137S0200000_44.l0).e();
        FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = (FeedAnchorFrameworkPresenter) aCallableS137S0200000_44.l0;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = feedAnchorFrameworkPresenter.f;
        if (commonAnchorBasicInfoStruct != null) {
            View view = (View) aCallableS137S0200000_44.l1;
            IFeedAnchorFrameworkService iFeedAnchorFrameworkService = feedAnchorFrameworkPresenter.e;
            if (iFeedAnchorFrameworkService != null) {
                VideoItemParams videoItemParams = feedAnchorFrameworkPresenter.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s990678461(...)");
                HashMap mapLJIILJJIL = iFeedAnchorFrameworkService.LJIILJJIL(view, videoItemParams, feedAnchorFrameworkPresenter.d, commonAnchorBasicInfoStruct);
                if (mapLJIILJJIL != null) {
                    for (Map.Entry entry : mapLJIILJJIL.entrySet()) {
                        C1080250e6m.LIZJ(c1007470cDOE, (String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", c1007470cDOE.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter", "com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter$mobAnchorClick$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$7(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        String str;
        String searchParams;
        FeedParam feedParamLJJ;
        ChapterPrefixTransform chapterPrefixTransform = ChapterPrefixTransform.b;
        Aweme aweme = (Aweme) aCallableS137S0200000_44.l0;
        MensaContext mensaContext = (MensaContext) aCallableS137S0200000_44.l1;
        chapterPrefixTransform.getClass();
        if (aweme.chapterGenType == 1) {
            str = "aigc";
        } else {
            str = "ugc";
        }
        String authorUid = aweme.getAuthorUid();
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        String strLJ = C19RT.LJ(mensaContext);
        VideoItemParams videoItemParams = mensaContext.getMParams().LIZJ;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            searchParams = feedParamLJJ.getSearchParams();
        } else {
            searchParams = null;
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("chapter_type", str), TuplesKt.to("author_id", authorUid));
        c21588019Tv.getClass();
        C21588019Tv.LJIIL(mapHashMapOf, aweme, strLJ, searchParams);
        C1IUN.LIZJ.LLLL(mensaContext.getMParams().LIZJ);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        String str;
        try {
            LightMissionNetApi.LightMissionApi lightMissionApi = LightMissionNetApi.LIZ;
            if (lightMissionApi != null) {
                JSONObject jSONObject = new JSONObject();
                C19E6 c19e6 = (C19E6) aCallableS137S0200000_44.l0;
                jSONObject.put("msg_type", BuildConfig.VERSION_CODE);
                jSONObject.put("update_type", c19e6.LJFF);
                jSONObject.put("mission_id", c19e6.LIZ);
                jSONObject.put("requirement_id", c19e6.LIZIZ);
                jSONObject.put("item_id", c19e6.LIZLLL);
                jSONObject.put("author_id", c19e6.LIZJ);
                jSONObject.put("item_source", c19e6.LJ);
                if (!TextUtils.isEmpty(c19e6.LJI)) {
                    jSONObject.put("task_token", c19e6.LJI);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                boolean z = false;
                ListenableFuture<String> listenableFutureReportEvent = lightMissionApi.reportEvent(1, new TypedByteArray("application/json", bytes, new String[0]));
                if (listenableFutureReportEvent != null && (str = listenableFutureReportEvent.get()) != null) {
                    C19E5 c19e5 = (C19E5) aCallableS137S0200000_44.l1;
                    JSONObject jSONObject2 = new JSONObject(str);
                    if (jSONObject2.optInt("status_code") == 0 || TextUtils.equals("0", jSONObject2.optString("status_code"))) {
                        z = true;
                    }
                    String strOptString = jSONObject2.optString("toast");
                    if (c19e5 != null) {
                        c19e5.LIZ(strOptString, z);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.retrofit.LightMissionNetApi$reportVideoFinishEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        C18GV params = (C18GV) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String[] strArr = {params.getIdentifier()};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "sync_data1=?", strArr, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete failed. maybe this identifier ");
            sb.append(params.getIdentifier());
            sb.append(" matches nothing.");
            XBridge.LIZ(StringBuilderCache.release(sb));
            return CalendarErrorCode.NotFound;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            C0H3I.LIZ(contentResolver, CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0))});
            if (C0H3I.LIZ(contentResolver, CalendarContract.Events.CONTENT_URI, "sync_data1=?", strArr) > 0) {
                return CalendarErrorCode.Success;
            }
            return CalendarErrorCode.Failed;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete failed. maybe this identifier ");
        sb2.append(params.getIdentifier());
        sb2.append(" matches nothing.");
        XBridge.LIZ(StringBuilderCache.release(sb2));
        return CalendarErrorCode.NotFound;
    }

    public static final Object call$14(ACallableS137S0200000_44 aCallableS137S0200000_44) throws Throwable {
        C18GX param = (C18GX) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        InterfaceC21300818Hj interfaceC21300818Hj = null;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id", "sync_data1", "dtstart", "dtend", MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, "eventLocation", "sync_data3", "lastDate"}, "sync_data1=?", new String[]{param.getIdentifier()}, null);
        Throwable th = null;
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("read calendar but with this identifier = ");
                    sb.append(param.getIdentifier());
                    sb.append(", got a null.");
                    XBridge.LIZ(StringBuilderCache.release(sb));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return null;
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21300818Hj.class));
                    InterfaceC21300818Hj interfaceC21300818Hj2 = (InterfaceC21300818Hj) xBaseModelCreateXModel;
                    Integer numLIZ = C18JK.LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0), contentResolver);
                    if (numLIZ != null) {
                        interfaceC21300818Hj2.setAlarmOffset(Integer.valueOf(numLIZ.intValue() * 60000));
                    }
                    interfaceC21300818Hj2.setStartDate(Long.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2)));
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(3);
                    long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(8);
                    if (j == 0) {
                        if (j2 != 0) {
                            j = j2;
                        } else {
                            j = 0;
                        }
                    }
                    interfaceC21300818Hj2.setEndDate(Long.valueOf(j));
                    interfaceC21300818Hj2.setTitle(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(4));
                    interfaceC21300818Hj2.setNotes(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(5));
                    interfaceC21300818Hj2.setLocation(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(6));
                    interfaceC21300818Hj2.setUrl(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(7));
                    interfaceC21300818Hj = (InterfaceC21300818Hj) xBaseModelCreateXModel;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                return interfaceC21300818Hj;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.cal.reducer.cal6", "reacal4", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                    throw th;
                }
            }
        }
        XBridge.LIZ("read calendar but meet an error. Please check.");
        return null;
    }

    public static final Object call$19(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        C21304218Ir params = (C21304218Ir) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String[] strArr = {params.LIZ()};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "sync_data1=?", strArr, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete failed. maybe this identifier ");
            sb.append(params.LIZ());
            sb.append(" matches nothing.");
            ALog.d("[CalendarDeleteReducer]", StringBuilderCache.release(sb));
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NotFound;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            C0H3K.LIZIZ(contentResolver, CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0))});
            if (C0H3K.LIZIZ(contentResolver, CalendarContract.Events.CONTENT_URI, "sync_data1=?", strArr) > 0) {
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
            }
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Failed;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete failed. maybe this identifier ");
        sb2.append(params.LIZ());
        sb2.append(" matches nothing.");
        ALog.d("[CalendarDeleteReducer]", StringBuilderCache.release(sb2));
        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NotFound;
    }

    public static final Object call$20(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        C21304618Iv c21304618Iv;
        C21302718Ic param = (C21302718Ic) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String[] strArr = {"_id", "sync_data1", "dtstart", "dtend", MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, "eventLocation", "sync_data3", "lastDate"};
        String[] strArr2 = new String[1];
        String str = param.LIZ;
        Throwable th = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifier");
            str = null;
        }
        strArr2[0] = str;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, strArr, "sync_data1=?", strArr2, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("read calendar but with this identifier = ");
                    String str2 = param.LIZ;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("identifier");
                        str2 = null;
                    }
                    sb.append(str2);
                    sb.append(", got a null.");
                    ALog.w("[CalendarReadReducer]", StringBuilderCache.release(sb));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return null;
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    c21304618Iv = new C21304618Iv();
                    Integer numLIZ = C18JJ.LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0), contentResolver);
                    if (numLIZ != null) {
                        c21304618Iv.LIZJ = Integer.valueOf(numLIZ.intValue() * 60000);
                    }
                    c21304618Iv.LIZ = Long.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2));
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(3);
                    long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(8);
                    if (j == 0) {
                        if (j2 != 0) {
                            j = j2;
                        } else {
                            j = 0;
                        }
                    }
                    c21304618Iv.LIZIZ = Long.valueOf(j);
                    c21304618Iv.LIZLLL = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(4);
                    c21304618Iv.LJ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(5);
                    c21304618Iv.LJFF = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(6);
                    c21304618Iv.LJI = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(7);
                } else {
                    c21304618Iv = null;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                return c21304618Iv;
            } finally {
            }
        } else {
            ALog.e("[CalendarReadReducer]", "read calendar but meet an error. Please check.");
            return null;
        }
    }

    public static final Object call$23(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        InterfaceC21302218Hx params = (InterfaceC21302218Hx) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String[] strArr = {params.getIdentifier()};
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "sync_data1=?", strArr, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete failed. maybe this identifier ");
            sb.append(params.getIdentifier());
            sb.append(" matches nothing.");
            ALog.d("[CalendarDeleteReducer]", StringBuilderCache.release(sb));
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NotFound;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
            C0H3K.LIZ(contentResolver, CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0))});
            if (C0H3K.LIZ(contentResolver, CalendarContract.Events.CONTENT_URI, "sync_data1=?", strArr) > 0) {
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
            }
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Failed;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete failed. maybe this identifier ");
        sb2.append(params.getIdentifier());
        sb2.append(" matches nothing.");
        ALog.d("[CalendarDeleteReducer]", StringBuilderCache.release(sb2));
        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NotFound;
    }

    public static final Object call$24(ACallableS137S0200000_44 aCallableS137S0200000_44) throws Throwable {
        InterfaceC21302118Hw param = (InterfaceC21302118Hw) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        C18I1 c18i1 = null;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id", "sync_data1", "dtstart", "dtend", MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, "eventLocation", "sync_data3", "lastDate"}, "sync_data1=?", new String[]{param.getIdentifier()}, null);
        Throwable th = null;
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("read calendar but with this identifier = ");
                    sb.append(param.getIdentifier());
                    sb.append(", got a null.");
                    ALog.w("[CalendarReadReducer]", StringBuilderCache.release(sb));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return null;
                }
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    com.bytedance.ies.xbridge.model.idl.XBaseModel xBaseModelCreateXModel = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel((KClass<com.bytedance.ies.xbridge.model.idl.XBaseModel>) Reflection.getOrCreateKotlinClass(C18I1.class));
                    C18I1 c18i12 = (C18I1) xBaseModelCreateXModel;
                    Integer numLIZ = C18JJ.LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0), contentResolver);
                    if (numLIZ != null) {
                        c18i12.setAlarmOffset(Integer.valueOf(numLIZ.intValue() * 60000));
                    }
                    c18i12.setStartDate(Long.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2)));
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(3);
                    long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(8);
                    if (j == 0) {
                        if (j2 != 0) {
                            j = j2;
                        } else {
                            j = 0;
                        }
                    }
                    c18i12.setEndDate(Long.valueOf(j));
                    c18i12.setTitle(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(4));
                    c18i12.setNotes(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(5));
                    c18i12.setLocation(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(6));
                    c18i12.setUrl(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(7));
                    c18i1 = (C18I1) xBaseModelCreateXModel;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                return c18i1;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.xb.cal.br.reducer.cal6", "reacal4", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } else {
            ALog.e("[CalendarReadReducer]", "read calendar but meet an error. Please check.");
            return null;
        }
    }

    public static final Object call$9(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        String str;
        try {
            LightMissionNetApi.LightMissionApi lightMissionApi = C19D4.LIZ;
            if (lightMissionApi != null) {
                JSONObject jSONObject = new JSONObject();
                C19E4 c19e4 = (C19E4) aCallableS137S0200000_44.l0;
                jSONObject.put("msg_type", 10005);
                jSONObject.put("update_type", c19e4.LJFF);
                jSONObject.put("mission_id", c19e4.LIZ);
                jSONObject.put("requirement_id", c19e4.LIZIZ);
                jSONObject.put("item_id", c19e4.LIZLLL);
                Integer num = c19e4.LJ;
                boolean z = true;
                if (num != null) {
                    if (num.intValue() == 1) {
                        jSONObject.put("author_id", c19e4.LIZJ);
                    } else if (num.intValue() == 2) {
                        jSONObject.put("topic_id", c19e4.LIZJ);
                    }
                }
                jSONObject.put("item_source", num);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                ListenableFuture<String> listenableFutureReportEvent = lightMissionApi.reportEvent(1, new TypedByteArray("application/json", bytes, new String[0]));
                if (listenableFutureReportEvent != null && (str = listenableFutureReportEvent.get()) != null) {
                    C19E5 c19e5 = (C19E5) aCallableS137S0200000_44.l1;
                    JSONObject jSONObject2 = new JSONObject(str);
                    if (jSONObject2.optInt("status_code") != 0 && !TextUtils.equals("0", jSONObject2.optString("status_code"))) {
                        z = false;
                    }
                    String strOptString = jSONObject2.optString("toast");
                    if (c19e5 != null) {
                        c19e5.LIZ(strOptString, z);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.fly.FlyBoxMissionNetApi$reportVideoFinishEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf A[PHI: r2 r6
      0x00bf: PHI (r2v2 X.19Ek) = (r2v25 X.19Ek), (r2v26 X.19Ek) binds: [B:13:0x0072, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r6v1 java.lang.String) = (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:13:0x0072, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126 A[PHI: r3
      0x0126: PHI (r3v2 java.lang.String) = (r3v14 java.lang.String), (r3v15 java.lang.String), (r3v16 java.lang.String) binds: [B:19:0x0081, B:21:0x0087, B:68:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014f  */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$16(Y.ACallableS137S0200000_44 r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$16(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    public static final Object call$17(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        boolean z;
        long jLIZ;
        Long lValueOf;
        C21304818Ix params = (C21304818Ix) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String str = params.LJIIL;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            jLIZ = C18JP.LIZ(contentResolver, str);
            if (jLIZ == -1) {
                jLIZ = C18JP.LIZIZ(contentResolver, str);
            }
        } else {
            C18JX c18jxLIZJ = C18JP.LIZJ(contentResolver);
            if (c18jxLIZJ == null) {
                ALog.w("[CalendarCreateReducer]", "createCalendar: no available local calendar");
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NoAccount;
            }
            jLIZ = c18jxLIZJ.LIZ;
        }
        if (jLIZ == -1) {
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NoAccount;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("calendar_id", Long.valueOf(jLIZ));
        contentValues.put("eventTimezone", TimeZone.getDefault().getID());
        contentValues.put("dtstart", Long.valueOf(params.LJ));
        contentValues.put("dtend", Long.valueOf(params.LJFF));
        contentValues.put(MiPushMessage.KEY_TITLE, params.LJI);
        contentValues.put(MiPushMessage.KEY_DESC, params.LJII);
        contentValues.put("sync_data1", params.LIZ);
        contentValues.put("allDay", Boolean.valueOf(params.LJIIIIZZ));
        contentValues.put("eventLocation", params.LJIIJ);
        contentValues.put("sync_data3", params.LJIIJJI);
        if (params.LJIILIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FREQ=");
            sb.append(params.LIZIZ);
            sb.append(";COUNT=");
            sb.append(params.LIZLLL);
            sb.append(";INTERVAL=");
            sb.append(params.LIZJ);
            contentValues.put("rrule", StringBuilderCache.release(sb));
            long j = (params.LJFF - params.LJ) / 60000;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('P');
            sb2.append(j);
            sb2.append('M');
            contentValues.put("duration", StringBuilderCache.release(sb2));
        }
        Uri CONTENT_URI = CalendarContract.Events.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, C18JR.LIZ(CONTENT_URI), contentValues);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("create calendar ");
        sb3.append(jLIZ);
        sb3.append(" insert, uri:");
        sb3.append(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb3));
        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
            Long l = params.LJIIIZ;
            if (l != null) {
                if (l.longValue() >= 0) {
                    ContentValues contentValues2 = new ContentValues();
                    String lastPathSegment = uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.getLastPathSegment();
                    Long lValueOf2 = null;
                    if (lastPathSegment != null) {
                        lValueOf = Long.valueOf(Long.parseLong(lastPathSegment));
                    } else {
                        lValueOf = null;
                    }
                    contentValues2.put("event_id", lValueOf);
                    Long l2 = params.LJIIIZ;
                    if (l2 != null) {
                        lValueOf2 = Long.valueOf(l2.longValue() / 60000);
                    }
                    contentValues2.put("minutes", lValueOf2);
                    contentValues2.put("method", (Integer) 1);
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, CalendarContract.Reminders.CONTENT_URI, contentValues2) == null) {
                        ALog.d("[CalendarCreateReducer]", "insert the reminders res == null");
                        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Unknown;
                    }
                    return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
                }
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.InvalidParameter;
            }
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
        }
        ALog.d("[CalendarCreateReducer]", "createCalendar: insert ret = null");
        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Unknown;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$18(Y.ACallableS137S0200000_44 r18) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$18(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    public static final Object call$21(ACallableS137S0200000_44 aCallableS137S0200000_44) {
        boolean z;
        long jLIZ;
        Long lValueOf;
        C18J8 params = (C18J8) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        String calendarName = params.getCalendarName();
        boolean zBooleanValue = false;
        if (calendarName != null && calendarName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            jLIZ = C18JP.LIZ(contentResolver, calendarName);
            if (jLIZ == -1) {
                jLIZ = C18JP.LIZIZ(contentResolver, calendarName);
            }
        } else {
            C18JX c18jxLIZJ = C18JP.LIZJ(contentResolver);
            if (c18jxLIZJ == null) {
                ALog.w("[CalendarCreateReducer]", "createCalendar: no available local calendar");
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NoAccount;
            }
            jLIZ = c18jxLIZJ.LIZ;
        }
        if (jLIZ == -1) {
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.NoAccount;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("calendar_id", Long.valueOf(jLIZ));
        contentValues.put("eventTimezone", TimeZone.getDefault().getID());
        contentValues.put("dtstart", Long.valueOf(params.getStartDate().longValue()));
        contentValues.put("dtend", Long.valueOf(params.getEndDate().longValue()));
        contentValues.put(MiPushMessage.KEY_TITLE, params.getTitle());
        contentValues.put(MiPushMessage.KEY_DESC, params.getNotes());
        contentValues.put("sync_data1", params.getIdentifier());
        Boolean allDay = params.getAllDay();
        if (allDay != null) {
            zBooleanValue = allDay.booleanValue();
        }
        contentValues.put("allDay", Boolean.valueOf(zBooleanValue));
        contentValues.put("eventLocation", params.getLocation());
        contentValues.put("sync_data3", params.getUrl());
        if (!Intrinsics.areEqual((Object) params.getRepeatCount(), (Object) (-1)) && !Intrinsics.areEqual((Object) params.getRepeatInterval(), (Object) (-1))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FREQ=");
            sb.append(params.getRepeatFrequency());
            sb.append(";COUNT=");
            sb.append(params.getRepeatCount());
            sb.append(";INTERVAL=");
            sb.append(params.getRepeatInterval());
            contentValues.put("rrule", StringBuilderCache.release(sb));
            long jLongValue = (params.getEndDate().longValue() - params.getStartDate().longValue()) / 60000;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('P');
            sb2.append(jLongValue);
            sb2.append('M');
            contentValues.put("duration", StringBuilderCache.release(sb2));
        }
        Uri CONTENT_URI = CalendarContract.Events.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, C18JR.LIZ(CONTENT_URI), contentValues);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("create calendar ");
        sb3.append(jLIZ);
        sb3.append(" insert, uri:");
        sb3.append(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb3));
        if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null) {
            Number alarmOffset = params.getAlarmOffset();
            if (alarmOffset != null) {
                if (alarmOffset.longValue() >= 0) {
                    ContentValues contentValues2 = new ContentValues();
                    String lastPathSegment = uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.getLastPathSegment();
                    Long lValueOf2 = null;
                    if (lastPathSegment != null) {
                        lValueOf = Long.valueOf(Long.parseLong(lastPathSegment));
                    } else {
                        lValueOf = null;
                    }
                    contentValues2.put("event_id", lValueOf);
                    Number alarmOffset2 = params.getAlarmOffset();
                    if (alarmOffset2 != null) {
                        lValueOf2 = Long.valueOf(alarmOffset2.longValue() / 60000);
                    }
                    contentValues2.put("minutes", lValueOf2);
                    contentValues2.put("method", (Integer) 1);
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, CalendarContract.Reminders.CONTENT_URI, contentValues2) == null) {
                        ALog.d("[CalendarCreateReducer]", "insert the reminders res == null");
                        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Unknown;
                    }
                    return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
                }
                return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.InvalidParameter;
            }
            return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Success;
        }
        ALog.d("[CalendarCreateReducer]", "createCalendar: insert ret = null");
        return com.bytedance.ies.xbridge.calendar.bridge.model.CalendarErrorCode.Unknown;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$22(Y.ACallableS137S0200000_44 r18) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$22(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    public static final Object call$3(ACallableS137S0200000_44 aCallableS137S0200000_44) throws Throwable {
        ReadCalendarEventResultModel readCalendarEventResultModel;
        C1414210mnQ param = (C1414210mnQ) aCallableS137S0200000_44.l0;
        ContentResolver contentResolver = (ContentResolver) aCallableS137S0200000_44.l1;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Throwable th = null;
        if (param.LIZ() != null) {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id", "sync_data1", "dtstart", "dtend", MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, "eventLocation", "sync_data3", "lastDate"}, "sync_data1=?", new String[]{param.LIZ()}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() > 0) {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                            readCalendarEventResultModel = new ReadCalendarEventResultModel();
                            readCalendarEventResultModel.LIZIZ(ReadCalendarEventResultModel.Code.Success);
                            readCalendarEventResultModel.LJ("read success");
                            Integer numLIZ = C18JL.LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0), contentResolver);
                            if (numLIZ != null) {
                                readCalendarEventResultModel.LIZ(Integer.valueOf(numLIZ.intValue() * 60000));
                            }
                            readCalendarEventResultModel.LJI(Long.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2)));
                            long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(3);
                            long j2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(8);
                            if (j == 0) {
                                if (j2 != 0) {
                                    j = j2;
                                } else {
                                    j = 0;
                                }
                            }
                            readCalendarEventResultModel.LIZJ(Long.valueOf(j));
                            readCalendarEventResultModel.LJII(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(4));
                            readCalendarEventResultModel.LJFF(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(5));
                            readCalendarEventResultModel.LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(6));
                            readCalendarEventResultModel.LJIIIIZZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(7));
                        } else {
                            readCalendarEventResultModel = null;
                        }
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                        if (readCalendarEventResultModel != null) {
                            return readCalendarEventResultModel;
                        }
                    } else {
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.a.ann.br.met.cal.cal6", "reacal4", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                List<C18N8> list = C18N3.LIZ;
                C18N3.LIZ(new C18N5("[ReportALogMethod]", LogLevel.ERROR, null, "read calendar but meet an error. Please check.", 4), true);
            }
        }
        ReadCalendarEventResultModel readCalendarEventResultModel2 = new ReadCalendarEventResultModel();
        readCalendarEventResultModel2.LIZIZ(ReadCalendarEventResultModel.Code.Failed);
        readCalendarEventResultModel2.LJ("read calendar but got a null.");
        return readCalendarEventResultModel2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x01e5, code lost:
    
        r0 = r8.getLong(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01e9, code lost:
    
        kotlin.io.CloseableKt.closeFinally(r8, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01ee, code lost:
    
        if (r0 != (-1)) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0234  */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS137S0200000_44 r26) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$0(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0255  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS137S0200000_44 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$1(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo] */
    /* JADX WARN: Type inference failed for: r10v17, types: [com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>>] */
    /* JADX WARN: Type inference failed for: r1v41, types: [com.google.gson.Gson] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS137S0200000_44 r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS137S0200000_44.call$5(Y.ACallableS137S0200000_44):java.lang.Object");
    }

    public ACallableS137S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
