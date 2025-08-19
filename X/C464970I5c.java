package X;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0I5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C464970I5c implements InterfaceC465140I5t {
    public final /* synthetic */ RunnableC464980I5d LIZ;

    public C464970I5c(RunnableC464980I5d runnableC464980I5d) {
        this.LIZ = runnableC464980I5d;
    }

    public final void LIZIZ(C465100I5p c465100I5p) {
        C0I5G.LIZ().LIZ.LJIIJ = Long.valueOf(System.currentTimeMillis());
        RunnableC464980I5d runnableC464980I5d = this.LIZ;
        QmiHandler.removeMessages2(runnableC464980I5d.c.b, runnableC464980I5d.a.LIZLLL().intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.a.LIZIZ());
        sb.append("onSuccess# 工作执行成功, 移除成功的任务，开始处理结果......");
        C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb));
        int i = C465080I5n.LIZ[c465100I5p.LJ.ordinal()];
        if (i != 1 && i != 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ.a.LIZIZ());
            sb2.append("onSuccess# 未找到指定任务: ");
            sb2.append(c465100I5p);
            C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb2));
            return;
        }
        AbstractC465130I5s abstractC465130I5sLIZ = C465110I5q.LIZ(WorkerStatusEnum.SUCCESS_NOT_BEEN_REACHED_POLLING_TIME);
        if (abstractC465130I5sLIZ == null) {
            return;
        }
        RunnableC464980I5d runnableC464980I5d2 = this.LIZ;
        Integer num = runnableC464980I5d2.b;
        AbstractC465070I5m abstractC465070I5m = runnableC464980I5d2.a;
        C0I54 c0i54 = runnableC464980I5d2.c;
        abstractC465130I5sLIZ.LIZ(num, abstractC465070I5m, c465100I5p, c0i54.b, c0i54.a);
    }

    public final void LIZ(C465100I5p c465100I5p) {
        C0I5G.LIZ().LIZ.LJIIJ = Long.valueOf(System.currentTimeMillis());
        switch (C465080I5n.LIZ[c465100I5p.LJ.ordinal()]) {
            case 3:
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.a.LIZIZ());
                sb.append("onFailure# 任务无网络：");
                sb.append(c465100I5p);
                C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb));
                AbstractC465130I5s abstractC465130I5sLIZ = C465110I5q.LIZ(WorkerStatusEnum.ERROR_NET_NOT_READY);
                if (abstractC465130I5sLIZ == null) {
                    return;
                }
                RunnableC464980I5d runnableC464980I5d = this.LIZ;
                Integer num = runnableC464980I5d.b;
                AbstractC465070I5m abstractC465070I5m = runnableC464980I5d.a;
                C0I54 c0i54 = runnableC464980I5d.c;
                abstractC465130I5sLIZ.LIZ(num, abstractC465070I5m, c465100I5p, c0i54.b, c0i54.a);
                return;
            case 4:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ.a.LIZIZ());
                sb2.append("onFailure# 任务失败重试：");
                sb2.append(c465100I5p);
                C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb2));
                AbstractC465130I5s abstractC465130I5sLIZ2 = C465110I5q.LIZ(WorkerStatusEnum.ERROR_RETRY);
                if (abstractC465130I5sLIZ2 == null) {
                    return;
                }
                RunnableC464980I5d runnableC464980I5d2 = this.LIZ;
                Integer num2 = runnableC464980I5d2.b;
                AbstractC465070I5m abstractC465070I5m2 = runnableC464980I5d2.a;
                C0I54 c0i542 = runnableC464980I5d2.c;
                abstractC465130I5sLIZ2.LIZ(num2, abstractC465070I5m2, c465100I5p, c0i542.b, c0i542.a);
                return;
            case 5:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZ.a.LIZIZ());
                sb3.append("onFailure# 任务失败重试次数达到上限：");
                sb3.append(c465100I5p);
                C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb3));
                RunnableC464980I5d runnableC464980I5d3 = this.LIZ;
                QmiHandler.removeMessages2(runnableC464980I5d3.c.b, runnableC464980I5d3.a.LIZLLL().intValue());
                AbstractC465130I5s abstractC465130I5sLIZ3 = C465110I5q.LIZ(WorkerStatusEnum.ERROR_RETRY_COUNT_UPPER_LIMIT);
                if (abstractC465130I5sLIZ3 == null) {
                    return;
                }
                RunnableC464980I5d runnableC464980I5d4 = this.LIZ;
                Integer num3 = runnableC464980I5d4.b;
                AbstractC465070I5m abstractC465070I5m3 = runnableC464980I5d4.a;
                C0I54 c0i543 = runnableC464980I5d4.c;
                abstractC465130I5sLIZ3.LIZ(num3, abstractC465070I5m3, c465100I5p, c0i543.b, c0i543.a);
                return;
            case 6:
            case 7:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LIZ.a.LIZIZ());
                sb4.append("onFailure# 任务执行中抛出异常：");
                sb4.append(c465100I5p);
                C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb4));
                RunnableC464980I5d runnableC464980I5d5 = this.LIZ;
                QmiHandler.removeMessages2(runnableC464980I5d5.c.b, runnableC464980I5d5.a.LIZLLL().intValue());
                AbstractC465130I5s abstractC465130I5sLIZ4 = C465110I5q.LIZ(WorkerStatusEnum.ERROR_WORKER_EXECUTE_EXCEPTION);
                if (abstractC465130I5sLIZ4 == null) {
                    return;
                }
                RunnableC464980I5d runnableC464980I5d6 = this.LIZ;
                Integer num4 = runnableC464980I5d6.b;
                AbstractC465070I5m abstractC465070I5m4 = runnableC464980I5d6.a;
                C0I54 c0i544 = runnableC464980I5d6.c;
                abstractC465130I5sLIZ4.LIZ(num4, abstractC465070I5m4, c465100I5p, c0i544.b, c0i544.a);
                return;
            case 8:
                RunnableC464980I5d runnableC464980I5d7 = this.LIZ;
                QmiHandler.removeMessages2(runnableC464980I5d7.c.b, runnableC464980I5d7.a.LIZLLL().intValue());
                RunnableC464980I5d runnableC464980I5d8 = this.LIZ;
                ((CopyOnWriteArraySet) runnableC464980I5d8.c.f).add(runnableC464980I5d8.a.LIZLLL());
                final C464960I5b c464960I5b = this.LIZ.c.e;
                synchronized (c464960I5b) {
                    try {
                        if (c464960I5b.LIZJ) {
                            C0HQY.LIZLLL("[network_monitor] ", "===已经开启监听===");
                        }
                        if (!c464960I5b.LIZJ && c464960I5b.LIZ != null) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                c464960I5b.LIZIZ();
                            } else {
                                IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0I5k
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context, Intent intent) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(intent);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    public final void LIZ(Intent intent) {
                                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                            PlayerJatoHelper.onReceiverReceive();
                                        }
                                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && c464960I5b.LJI != null) {
                                            C0HQY.LIZLLL("[network_monitor] ", "广播监听# 网络类型发生变化，开始回调~~~");
                                            sendEmptyMessage(1);
                                        }
                                    }
                                };
                                c464960I5b.getClass();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c464960I5b.LIZ, broadcastReceiver, intentFilter);
                            }
                            IntentFilter intentFilter2 = new IntentFilter("android.intent.action.SIM_STATE_CHANGED");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c464960I5b.LIZ, new BroadcastReceiver() { // from class: X.0I5g
                                public AsyncContext _async_context;

                                @Override // android.content.BroadcastReceiver
                                public final void onReceive(Context context, Intent intent) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZ(intent);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZ(Intent intent) {
                                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                        PlayerJatoHelper.onReceiverReceive();
                                    }
                                    if ("android.intent.action.SIM_STATE_CHANGED".equals(intent.getAction())) {
                                        String stringExtra = intent.getStringExtra("ss");
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("广播监听# SIM卡类型发生变化，当前状态=");
                                        sb5.append(stringExtra);
                                        C0HQY.LIZLLL("[network_monitor] ", StringBuilderCache.release(sb5));
                                        if ("READY".equals(stringExtra) && c464960I5b.LJI != null) {
                                            C0HQY.LIZLLL("[network_monitor] ", "广播监听# SIM卡类型已经READY，开始回调~");
                                            sendEmptyMessage(2);
                                        }
                                    }
                                }
                            }, intentFilter2);
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "NetworkStatusMonitor_start_mMainHandler");
                            c464960I5b.LJII = transmitHandler;
                            ThreadMethodProxy.start(c464960I5b.LJFF);
                            final Looper looper = c464960I5b.LJFF.getLooper();
                            TransmitHandler transmitHandler2 = new TransmitHandler(looper, c464960I5b) { // from class: X.0I5a
                                public final SoftReference<C464960I5b> r;

                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    try {
                                        StackCarrier.replay(message);
                                        LJI(message);
                                    } finally {
                                        StackCarrier.restore();
                                    }
                                }

                                public final void LJI(Message message) {
                                    Context context;
                                    Runnable runnable;
                                    TransmitHandler transmitHandler3;
                                    TelephonyManager telephonyManager;
                                    SoftReference<C464960I5b> softReference = this.r;
                                    if (softReference != null && softReference.get() != null) {
                                        final C464960I5b c464960I5b2 = this.r.get();
                                        if (message != null) {
                                            int i = message.what;
                                            if (i == 1) {
                                                String str = c464960I5b2.LIZLLL;
                                                c464960I5b2.LIZLLL = C0HMC.LIZLLL(c464960I5b2.LIZ);
                                                C0HQY.LIZLLL("[network_monitor] ", O.C("收到回调# lastNetworkType=", str, ", mCurrentNetworkType=", c464960I5b2.LIZLLL));
                                                if (!TextUtils.isEmpty(str) && c464960I5b2.LIZIZ != null && !Objects.equals(str, c464960I5b2.LIZLLL)) {
                                                    TransmitHandler transmitHandler4 = c464960I5b2.LJII;
                                                    if (transmitHandler4 != null) {
                                                        transmitHandler4.post(new Runnable() { // from class: X.0I5Z
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                C0HQY.LIZLLL("[network_monitor] ", "收到回调# 网络状态发生变化，开始回调给Worker管理器派发任务~");
                                                                C464960I5b c464960I5b3 = c464960I5b2;
                                                                C0I5D c0i5d = c464960I5b3.LIZIZ;
                                                                String str2 = c464960I5b3.LIZLLL;
                                                                C0I54 c0i545 = (C0I54) c0i5d;
                                                                c0i545.getClass();
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("onNetworkTypeChange# 当前Worker集合size=");
                                                                sb5.append(((CopyOnWriteArraySet) c0i545.f).size());
                                                                C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb5));
                                                                str2.getClass();
                                                                if (!str2.equals("NETWORK_TYPE_MOBILE") && !str2.equals("NETWORK_TYPE_WIFI_AND_MOBILE")) {
                                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                                    sb6.append("onNetworkTypeChange# 不处理，当前网络类型=");
                                                                    sb6.append(str2);
                                                                    C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb6));
                                                                    return;
                                                                }
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("onNetworkTypeChange# 收到网络类型变化的回调，触发防抖机制，开始执行伪码逻辑，执行集合=");
                                                                sb7.append(c0i545.f);
                                                                C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb7));
                                                                c0i545.LIZIZ();
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    return;
                                                }
                                                C0HQY.LJFF("[network_monitor] ", O.C("收到回调# 网络状态未发生变化,lastNetworkType=", str, ", mCurrentNetworkType=", c464960I5b2.LIZLLL));
                                                return;
                                            }
                                            if (i != 2 || (context = c464960I5b2.LIZ) == null) {
                                                return;
                                            }
                                            try {
                                                telephonyManager = (TelephonyManager) context.getSystemService("phone");
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.kite_device.mon.NetworkStatusMonitor", "runOnNonUIThread", "java/lang/Exception", ProfileManager.VERSION);
                                                C0HQY.LIZJ("[network_monitor] ", e);
                                            }
                                            if (telephonyManager != null && C464960I5b.LIZ(telephonyManager) == 5) {
                                                runnable = new Runnable() { // from class: X.0I5A
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C0I5E c0i5e = c464960I5b2.LJ;
                                                        if (c0i5e != null) {
                                                            C0I54 c0i545 = (C0I54) c0i5e;
                                                            c0i545.getClass();
                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                            sb5.append("onSimCardChange# 收到SIM卡切换的回调，开始执行伪码逻辑，触发防抖机制，执行集合=");
                                                            sb5.append(c0i545.f);
                                                            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb5));
                                                            c0i545.LIZIZ();
                                                        }
                                                    }
                                                };
                                                transmitHandler3 = c464960I5b2.LJII;
                                                if (transmitHandler3 != null) {
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            }
                                            C0HQY.LJFF("[network_monitor] ", "回调失败# 当前SIM卡未就绪~~");
                                            runnable = null;
                                            transmitHandler3 = c464960I5b2.LJII;
                                            if (transmitHandler3 != null || runnable == null) {
                                                return;
                                            }
                                            transmitHandler3.post(runnable);
                                        }
                                    }
                                }

                                {
                                    this.r = new SoftReference<>(c464960I5b);
                                }
                            };
                            QmiHandler.setName2(transmitHandler2, "NetworkStatusMonitor_start_mThreadHandler");
                            c464960I5b.LJI = (HandlerC464950I5a) transmitHandler2;
                            c464960I5b.LIZJ = true;
                            C0HQY.LIZLLL("[network_monitor] ", "开启网络广播监听~~~");
                        }
                        c464960I5b.LIZLLL = C0HMC.LIZLLL(c464960I5b.LIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.kite_device.mon.NetworkStatusMonitor", "st", "java/lang/Exception", ProfileManager.VERSION);
                        C0HQY.LIZJ("[network_monitor] ", e);
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LIZ.a.LIZIZ());
                sb5.append("onFailure# 网络异常，开启网络类型监听. result=");
                sb5.append(c465100I5p);
                sb5.append(", worker_type=");
                sb5.append(this.LIZ.a.LIZLLL());
                C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb5));
                AbstractC465130I5s abstractC465130I5sLIZ5 = C465110I5q.LIZ(WorkerStatusEnum.ERROR_MONITOR_NETWORK_STATUS);
                if (abstractC465130I5sLIZ5 == null) {
                    return;
                }
                RunnableC464980I5d runnableC464980I5d9 = this.LIZ;
                Integer num5 = runnableC464980I5d9.b;
                AbstractC465070I5m abstractC465070I5m5 = runnableC464980I5d9.a;
                C0I54 c0i545 = runnableC464980I5d9.c;
                abstractC465130I5sLIZ5.LIZ(num5, abstractC465070I5m5, c465100I5p, c0i545.b, c0i545.a);
                return;
            default:
                RunnableC464980I5d runnableC464980I5d10 = this.LIZ;
                QmiHandler.removeMessages2(runnableC464980I5d10.c.b, runnableC464980I5d10.a.LIZLLL().intValue());
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LIZ.a.LIZIZ());
                sb6.append("onFailure# 未找到指定任务: ");
                sb6.append(c465100I5p);
                C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb6));
                return;
        }
    }
}
