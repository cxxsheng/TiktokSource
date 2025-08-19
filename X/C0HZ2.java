package X;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceExternalService;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.push.third.PushManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.NotifyService;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HZ2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZ2 implements InterfaceC447370HZk {
    public final Map<Integer, Boolean> LIZ = new ConcurrentHashMap();
    public final C447730HaK LIZIZ = new C447730HaK(this);

    public static void LIZ(Context context) {
        C0HZB.LIZIZ().getClass();
        int iLJJIIJZLJL = C0HZB.LIZJ().LJJIIJZLJL();
        if (iLJJIIJZLJL > -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerAliPush: aliPushType = ");
            sb.append(iLJJIIJZLJL);
            C0HZA.LJI("", StringBuilderCache.release(sb));
            if (!PushManager.inst().needDisableChannelInvoke(context, iLJJIIJZLJL) && C0HZ5.LJIIIZ(iLJJIIJZLJL) && context != null) {
                PushManager.inst().registerPush(context, iLJJIIJZLJL);
            }
        }
    }

    public final boolean LIZIZ(Context context) {
        boolean zLIZJ = false;
        try {
            PushChannelHelper.LJIIJJI(context);
            int i = 6;
            if (C0HZ5.LJIIIZ(6)) {
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("PushStart", O.C("registerUmPush process = ", ToolUtils.LJIIIIZZ(context)));
                }
                PushChannelHelper.LJIIJJI(context);
                PushChannelHelper.LJIIJJI(context);
                zLIZJ = LIZJ(6, context);
            } else {
                i = -1;
            }
            C0HZB.LIZIZ();
            C0HZB.LIZJ().LLJJI(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.SenderService", "registerAliPush", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        C0HZB.LIZIZ();
        Set setKeySet = null;
        if (C0HZB.LJ()) {
            Map<Integer, C0HBJ<C0HZX>> map = PushChannelHelper.LJIIJJI(context).LIZ;
            if (map != null) {
                setKeySet = ((HashMap) map).keySet();
            }
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                zLIZJ |= LIZJ(((Integer) it.next()).intValue(), context);
            }
            LIZLLL(context.getApplicationContext());
            return zLIZJ;
        }
        Map<Integer, C0HBJ<C0HZX>> map2 = PushChannelHelper.LJIIJJI(context).LIZ;
        if (map2 != null) {
            setKeySet = ((HashMap) map2).keySet();
        }
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            if (context != null) {
                PushManager.inst().unregisterPush(context.getApplicationContext(), iIntValue);
            }
        }
        ((ConcurrentHashMap) this.LIZ).clear();
        return zLIZJ;
    }

    public final void LIZLLL(final Context context) {
        boolean z;
        PushTraceExternalService pushTraceExternalService = PushServiceManager.get().getPushTraceExternalService();
        PushTraceSceneType pushTraceSceneType = PushTraceSceneType.ALLIANCE_WAKEUP;
        pushTraceExternalService.getTraceScene(pushTraceSceneType).enterNode("try_start_push_process", "try to start the push process");
        if (ToolUtils.LJJIIZ(context) && !PushServiceManager.get().getIAllianceService().allowStartOthersProcessFromSmp()) {
            z = false;
        } else {
            z = true;
        }
        C0HZ1 c0hz1 = (C0HZ1) C0HZ3.LJIJJLI.LJIIJ();
        c0hz1.LJJ();
        boolean z2 = c0hz1.d;
        if (z && z2) {
            PushServiceManager.get().getPushTraceExternalService().getTraceScene(pushTraceSceneType).enterNode("start_push_process", "Start the push process");
            Intent intent = new Intent(context, (Class<?>) NotifyService.class);
            try {
                if (((C0HBU) C0HKM.LIZ(C0HBU.class)).LJIIIIZZ()) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.SenderService", "tryStartPushProcess", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, new ServiceConnection() { // from class: X.0H9t
                    public AsyncContext _async_context;

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            context.unbindService(this);
                        } finally {
                            try {
                            } finally {
                            }
                        }
                    }
                }, 1);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.SenderService", "tryStartPushProcess", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("SenderService", "start NotifyService failure");
            }
        }
    }

    public final boolean LIZJ(int i, Context context) {
        if (context == null) {
            return false;
        }
        C0HZB.LIZIZ().getClass();
        if (!C0HZB.LJ() && C0HZB.LIZLLL().LJJIIJZLJL()) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (!C0HZ5.LJIIIZ(i) || applicationContext == null || !PushManager.inst().isPushAvailable(applicationContext, i) || PushManager.inst().needDisableChannelInvoke(applicationContext, i)) {
            return false;
        }
        synchronized (this) {
            Boolean bool = (Boolean) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
            if (bool != null && bool.booleanValue()) {
                return true;
            }
            ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(i), Boolean.TRUE);
            if (!C0HZ5.LJIIIZ(i) || applicationContext == null) {
                return false;
            }
            PushManager.inst().registerPush(applicationContext, i);
            return true;
        }
    }
}
