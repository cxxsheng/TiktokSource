package X;

import android.os.SystemClock;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor;
import com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushBizInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246251CpA extends LocalBaseInnerPushHandler implements InterfaceC2247141Cqb, InterfaceC2246311CpG {
    public static final C2246251CpA a;
    public static final C2246261CpB b;
    public static final ImInnerPushCacheMsgProcessor c;
    public static final Map<String, Integer> d;
    public static boolean e;
    public static final IInnerPushService f;
    public static final InnerPushBizInfo g;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "im_banner_id";
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
        e = true;
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC2246311CpG
    public final Map<String, Integer> LIZLLL() {
        return d;
    }

    @Override // X.InterfaceC2246311CpG
    public final boolean LJI() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return g.getImcGroup();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return g.getImcType();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return g.getTemplateID();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return g.getTemplateTag();
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        if (UIUtils.isInUIThread()) {
            onEnterForeground();
        } else {
            Task.call(new Callable() { // from class: X.1CpN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2246251CpA.a.onEnterForeground();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void onEnterForeground() {
        e = false;
        if (!C1865790yXm.LJI() && (!c.LIZIZ.isEmpty())) {
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("ImInnerPushManagerNew_onEnterForeground", true);
            LIZ(0L, false, true, false, traceLog);
        }
    }

    static {
        C2246251CpA c2246251CpA = new C2246251CpA();
        a = c2246251CpA;
        b = new C2246261CpB(c2246251CpA);
        c = new ImInnerPushCacheMsgProcessor(c2246251CpA);
        d = new LinkedHashMap();
        f = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        InnerPushBizInfo innerPushBizInfo = new InnerPushBizInfo("", 0L, "", "");
        innerPushBizInfo.setImcGroup("immessage");
        innerPushBizInfo.setTemplateTag("immessage");
        g = innerPushBizInfo;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(c2246251CpA);
        }
        C1355370lGW c1355370lGW = InAppPushMetricsCollect.LIZIZ;
        C1355370lGW.LIZJ(c1355370lGW, "duration_module_load");
        c1355370lGW.LIZ(SystemClock.uptimeMillis(), "duration_request_wait");
        try {
            PlatformAbility.LIZIZ.getCommonFeed().LJIJI(AFLambdaS407S0000000_48.get$arr$(78));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.ImInnerPushManagerNew", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
    }

    @Override // X.InterfaceC2246311CpG
    public final void LIZJ(boolean z) {
        c.LIZJ = z;
    }

    @Override // X.InterfaceC2246311CpG
    public final String LIZIZ(InnerPushRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return addInnerPushRequest(request);
    }

    @Override // X.InterfaceC2246311CpG
    public final void LJFF(C2246341CpJ message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor = c;
        imInnerPushCacheMsgProcessor.getClass();
        imInnerPushCacheMsgProcessor.LIZIZ.add(message);
    }

    @Override // X.InterfaceC2246311CpG
    public final void LJ(BannerInfo bannerInfo, Function1<? super BannerWindowConfig, Unit> function1) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        C2245651CoC.LIZ(bannerInfo, true, this, function1);
    }

    @Override // X.InterfaceC2246311CpG
    public final InnerPushMessage LJII(NotificationContent content, long j, String imcType) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imcType, "imcType");
        InnerPushBizInfo innerPushBizInfo = g;
        innerPushBizInfo.setTemplateID(j);
        innerPushBizInfo.setImcType(imcType);
        InnerPushMessage innerPushMessage = new InnerPushMessage();
        innerPushMessage.setId(content.getMsgId());
        innerPushMessage.setBusinessType("im_banner_id");
        innerPushMessage.setSourceType("client");
        innerPushMessage.setTemplateInfo(new InnerPushTemplateInfo(innerPushBizInfo.getImcGroup(), innerPushBizInfo.getImcType(), null, null, null, null));
        innerPushMessage.setTemplateId(Long.valueOf(innerPushBizInfo.getTemplateID()));
        return innerPushMessage;
    }

    @Override // X.InterfaceC2246311CpG
    public final void LIZ(final long j, final boolean z, final boolean z2, final boolean z3, final TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManagerNew_checkAssembleNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to("delayTime", String.valueOf(j)), TuplesKt.to("isColdStart", String.valueOf(z)), TuplesKt.to("isFromAppStart", String.valueOf(z2))));
        C1754270vdu.LIZ().getProxy().registerIMPushCallback(z, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManagerNew$checkAssembleNotification$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ImInnerPushManagerNew$checkAssembleNotification$1_invoke_handler");
                final boolean z4 = z3;
                final boolean z5 = z2;
                final boolean z6 = z;
                final TraceLog traceLog2 = traceLog;
                transmitHandler.postDelayed(new Runnable() { // from class: X.1Cox
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2246251CpA.c.LIZIZ(z4, z5, z6, traceLog2);
                    }
                }, j);
                return Unit.INSTANCE;
            }
        });
    }
}
