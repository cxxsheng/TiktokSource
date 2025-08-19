package X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.push.notification.AsyncImageDownloadWrapper;
import com.bytedance.push.notification.PassThoughActivity;
import com.bytedance.push.notification.PushActivity;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbBlockReadPush;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushPortingService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.awemepushapi.settings.IMHuaweiVoipSetting;
import com.ss.android.ugc.awemepushlib.manager.MessageShowHandler;
import com.ss.android.ugc.awemepushlib.manager.PushCustomActionManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0Hg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451270Hg2 extends AbstractC451260Hg1 {
    public final InterfaceC448910HcE LIZIZ;
    public final C447890Haa LIZJ;

    public C451270Hg2(InterfaceC448900HcD interfaceC448900HcD, InterfaceC448910HcE interfaceC448910HcE, InterfaceC451330Hg8 interfaceC451330Hg8) {
        AsyncImageDownloadWrapper asyncImageDownloadWrapper = new AsyncImageDownloadWrapper(interfaceC451330Hg8);
        super(interfaceC448900HcD, asyncImageDownloadWrapper);
        this.LIZIZ = interfaceC448910HcE;
        this.LIZJ = new C447890Haa(interfaceC448910HcE);
        PushServiceManager.get().getIPushNotificationService().setAsyncImageDownloader(asyncImageDownloadWrapper);
    }

    public final Intent LIZIZ(int i, Context context, PushBody pushBody) {
        Class cls;
        if (((PushOnlineSettings) C0HTK.LIZ(context.getApplicationContext(), PushOnlineSettings.class)).LJIILLIIL()) {
            cls = PassThoughActivity.class;
        } else {
            cls = PushActivity.class;
        }
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) cls);
        intent.putExtra("push_body", pushBody.LIZIZ());
        intent.putExtra("from_notification", true);
        intent.putExtra("message_from", i);
        intent.addFlags(268435456);
        return intent;
    }

    public final void LIZJ(final Context context, final int i, final PushBody pushBody, boolean z, long j) {
        boolean z2;
        String queryParameter;
        String queryParameter2;
        Long longOrNull;
        long readIndex;
        PushOnlineSettings pushOnlineSettings;
        final C447890Haa c447890Haa = this.LIZJ;
        synchronized (c447890Haa) {
            List listLIZIZ = C447890Haa.LIZIZ(context);
            if (pushBody.u <= 0) {
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        C447880HaZ c447880HaZ = (C447880HaZ) it.next();
                        if (c447880HaZ != null && c447880HaZ.LIZIZ == pushBody.b) {
                            c447890Haa.onRevokeEvent(pushBody, null, i, c447880HaZ.LIZLLL);
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (!z2) {
                    InterfaceC447360HZj interfaceC447360HZjLJIIL = C0HZ3.LJIJJLI.LJIIL();
                    int i2 = pushBody.v;
                    C0HZT c0hzt = (C0HZT) interfaceC447360HZjLJIIL;
                    c0hzt.getClass();
                    if (ActivityLifecycleObserver.getIns().isBackGround() && (pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(c0hzt.LIZ, PushOnlineSettings.class)) != null && pushOnlineSettings.LJZL() && i2 > 0) {
                        PushServiceManager.get().getIRedBadgeExternalService().applyCount(c0hzt.LIZ, i2);
                    }
                    if (PushServiceManager.get().getIPushNotificationService().tryShowPushNotification(context, LIZIZ(i, context, pushBody), pushBody.LIZ())) {
                        return;
                    }
                }
            } else {
                C447890Haa.LIZ(context, pushBody, listLIZIZ, i);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MsgRevoker_tryRevoke");
                transmitHandler.post(new Runnable() { // from class: X.0Hc5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z3;
                        InterfaceC448910HcE interfaceC448910HcE = c447890Haa.LIZ;
                        if (interfaceC448910HcE != null) {
                            interfaceC448910HcE.getClass();
                        }
                        C447890Haa c447890Haa2 = c447890Haa;
                        Context context2 = context;
                        PushBody pushBody2 = pushBody;
                        c447890Haa2.getClass();
                        try {
                            NotificationManager notificationManager = (NotificationManager) context2.getSystemService("notification");
                            int i3 = (int) (pushBody2.u % 2147483647L);
                            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                            if (activeNotifications != null) {
                                for (StatusBarNotification statusBarNotification : activeNotifications) {
                                    if (statusBarNotification != null && statusBarNotification.getId() == i3) {
                                        z3 = true;
                                        break;
                                    }
                                }
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            notificationManager.cancel("app_notify", i3);
                            if (z3) {
                                InterfaceC445880HTr interfaceC445880HTr = (InterfaceC445880HTr) C0HKM.LIZ(InterfaceC445880HTr.class);
                                PushBody pushBodyLJLIIL = interfaceC445880HTr.LJLIIL(pushBody.u);
                                int iLJJJJ = interfaceC445880HTr.LJJJJ(pushBodyLJLIIL);
                                if (iLJJJJ == 0) {
                                    iLJJJJ = i;
                                }
                                c447890Haa.onRevokeEvent(pushBodyLJLIIL, pushBody, iLJJJJ, i);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pus.no.MsgRevoker", "doRevoke", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                });
                z2 = true;
            }
            PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onMessageShow(pushBody.b, j);
            if (this.LIZIZ != null) {
                if (!z2) {
                    if (!z) {
                        CrashlyticsWrapper.log(6, "onReceivePassThoughMsg", pushBody.s);
                        if (!PushCustomActionManager.LIZ(pushBody) && !PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIJL(pushBody)) {
                            if (pushBody.w == 1) {
                                InnerPushPortingService.createIInnerPushPortingServicebyMonsterPlugin(false).onReceiveInnerPush(pushBody);
                                return;
                            }
                            InterfaceC1863570yUC outerPushService = IMProxy.get().getOuterPushService();
                            String str = pushBody.n;
                            Integer numValueOf = Integer.valueOf(i);
                            outerPushService.getClass();
                            if (str != null && ((Boolean) AbBlockReadPush.LIZ.getValue()).booleanValue() && C710302jC.LIZIZ()) {
                                try {
                                    Uri uri = Uri.parse(str);
                                    if (uri != null && (queryParameter = uri.getQueryParameter("conversation_id")) != null && (queryParameter2 = uri.getQueryParameter("index_v1")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter2)) != null) {
                                        long jLongValue = longOrNull.longValue();
                                        Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(queryParameter, false);
                                        if (conversationLJIILL != null) {
                                            readIndex = conversationLJIILL.getReadIndex();
                                        } else {
                                            readIndex = 0;
                                        }
                                        if (readIndex >= jLongValue) {
                                            String str2 = C1848800y6N.LIZ;
                                            Long lValueOf = Long.valueOf(readIndex);
                                            Long lValueOf2 = Long.valueOf(jLongValue);
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("conversation_id", queryParameter);
                                            jSONObject.put("read_index", lValueOf);
                                            jSONObject.put("msg_index", lValueOf2);
                                            jSONObject.put("from", numValueOf);
                                            C1866710yZG.LJI("disable_read_outer_push", jSONObject);
                                            return;
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.imo6", "canblreaout1pus", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            if (IMHuaweiVoipSetting.getEnable()) {
                                try {
                                    IXrtcSdkService iXrtcSdkService = (IXrtcSdkService) ServiceManagerExt.getOrNull(IXrtcSdkService.class);
                                    if (iXrtcSdkService != null) {
                                        if (iXrtcSdkService.LJJIJIIJI(pushBody)) {
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.PushInitializerHelper$4", "onReceivePassThoughMsg", "java/lang/Throwable", ProfileManager.VERSION);
                                    CrashlyticsWrapper.log(6, "handleHuaweiVoipPush", th.getMessage());
                                }
                            }
                            MessageShowHandler.inst().handle3rdMessage(context, 1, pushBody.LIZIZ(), i, pushBody.h, false);
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            } else if (z2) {
                return;
            }
            C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show message :");
            sb.append(pushBody);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LIZIZ("Show", strRelease);
            boolean z3 = pushBody.j;
            Intent intentLIZIZ = LIZIZ(i, context, pushBody);
            try {
                if (z3) {
                    LIZ(context, intentLIZIZ, pushBody);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZIZ);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pus.no.AbsPushReceiveHandler", "snot2", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJFF("AbsPushReceiveHandler", "error when show notification ", e2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}
