package X;

import android.content.ClipData;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.android.ug.attribution.AttributionDefaultImpl;
import com.bytedance.android.ug.attribution.AttributionService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.app.service.DefaultLongLinkClickImpl;
import com.ss.android.ugc.aweme.app.service.DefaultSearchLuckyImpl;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.deeplink.settings.ZlinkClipboardPermissionSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.CJPayInitTask;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0ii7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257160ii7 {
    public static final List<Function0<Unit>> LIZ;

    static {
        C1257160ii7 c1257160ii7 = new C1257160ii7();
        LIZ = Collections.synchronizedList(new ArrayList());
        EventBusWrapper.register(c1257160ii7);
    }

    public static void LIZ() {
        try {
            IDeepLinkService iDeepLinkServiceLIZ = DeepLinkServiceImpl.LIZ();
            iDeepLinkServiceLIZ.initZlinkSdk();
            iDeepLinkServiceLIZ.setLoaded();
            UGPermissionsCert.LIZ.getClass();
            TokenCert tokenCert = UGPermissionsCert.LIZIZ;
            if (ZlinkClipboardPermissionSettings.LIZ()) {
                tokenCert = UGPermissionsCert.LIZJ;
            }
            UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
            final ClipData clipDataLIZLLL = uGClipboardUtils.LIZLLL(uGClipboardUtils.getClipboardManager(), tokenCert);
            CrashlyticsWrapper.log("AgreePrivacyPolicyHelper", "zlink sdk init.");
            if (!iDeepLinkServiceLIZ.isJumped() && clipDataLIZLLL != null) {
                C462750HyY.LIZ(new Runnable() { // from class: X.0igJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Unit unit;
                        ClipData clipData = clipDataLIZLLL;
                        try {
                            InterfaceC1256060igL clipboardHandler = ZlinkApi.INSTANCE.getClipboardHandler();
                            if (clipboardHandler != null) {
                                clipboardHandler.LJI(clipData);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.AgreePrivacyPolicyHelper$zlinkInit$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.agr1", "zlin", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DefaultLongLinkClickImpl.LIZ().start();
        DefaultSearchLuckyImpl.LIZ().start();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseGuestModeEvent(C2209601BTf event) {
        AttributionService attributionServiceLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (C455790HnK.LIZ) {
            RunnableC455770HnI runnableC455770HnI = C455790HnK.LIZIZ;
            if (runnableC455770HnI != null) {
                runnableC455770HnI.run();
            }
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LocationInitializer.LJ(appContextManager.getApplicationContext()).getClass();
        Lego lego = Lego.INSTANCE;
        Lego.TaskTransaction taskTransaction = lego.taskTransaction();
        taskTransaction.addTask((LegoTask) new CJPayInitTask());
        taskTransaction.commit();
        FreeFlowMemberServiceImpl.LJIJI().LJIILL();
        LIZ();
        TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
        TrackMacUtils.LIZIZ();
        Lego.Transaction transaction = lego.transaction();
        transaction.add(WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).getWebSocketTask());
        transaction.commit();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AttributionService.class, false);
        if (serviceFromMap != null) {
            attributionServiceLIZJ = (AttributionService) serviceFromMap;
        } else {
            attributionServiceLIZJ = AttributionDefaultImpl.LIZJ();
        }
        attributionServiceLIZJ.LIZ(appContextManager.getApplicationContext());
    }
}
