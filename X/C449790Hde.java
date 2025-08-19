package X;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.android.statistics.supporter.model.DataType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Calendar;
import java.util.Date;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* renamed from: X.0Hde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449790Hde implements Handler.Callback, Observer {
    public final TransmitHandler c;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public Message i;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final Context j = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C449790Hde() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pushStatisticThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "PushStatisticsServiceImpl_<init>_mHandler");
        this.c = transmitHandler;
    }

    public final void LIZJ(long j) {
        long jLIZJ = ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LIZJ(this.h);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLoopMessage,loopInterval is ");
        sb.append(jLIZJ);
        C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb));
        long jLJFF = ToolUtils.LJFF();
        Calendar calendar = Calendar.getInstance();
        boolean z = false;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.add(5, 1);
        long timeInMillis = calendar.getTimeInMillis();
        if (jLJFF + jLIZJ >= timeInMillis) {
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "curTime+loopInterval>tomorrow,update loopInterval to tomorrowTimeInMillis - currentTimeMillis");
            QmiHandler.removeMessages2(this.c, 1281955);
            long j2 = timeInMillis - jLJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("发现当前时间+loopInterval之后到明天了，将loopInterval更新为");
            sb2.append(j2);
            sb2.append("以便只统计今天的数据");
            C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("延迟");
            sb3.append(j2);
            sb3.append("毫秒开始新的数据写入逻辑（往新的文件里写入数据），以统计新一天的数据");
            C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb3));
            this.c.sendEmptyMessageDelayed(1281955, j2);
            z = true;
            jLIZJ = j2;
        }
        Message messageObtainMessage = this.c.obtainMessage(1281956);
        Bundle bundle = new Bundle();
        bundle.putLong("loop_interval", jLIZJ);
        bundle.putLong("time_stamp", j);
        bundle.putLong("send_message_time_stamp", jLJFF);
        bundle.putBoolean("is_background", this.h);
        bundle.putBoolean("is_last_message", z);
        messageObtainMessage.setData(bundle);
        QmiHandler.removeMessages2(this.c, 1281956);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("send MSG_UPDATE_ALIVE_DATA_TO_FILE message delay ");
        sb4.append(jLIZJ);
        C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("发送延迟");
        sb5.append(jLIZJ);
        sb5.append("毫秒的消息");
        C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb5));
        this.i = messageObtainMessage;
        this.c.sendMessageDelayed(messageObtainMessage, jLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0152 A[PHI: r15
      0x0152: PHI (r15v1 boolean) = (r15v0 boolean), (r15v4 boolean) binds: [B:33:0x0149, B:28:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.os.Message r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449790Hde.LIZ(android.os.Message):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0HdH] */
    public final void LIZIZ(Message message) throws JSONException {
        long timeInMillis;
        boolean zLIZ;
        if (message == null) {
            C0HZA.LJ("PushStatisticsTag-->PushStatisticsServiceImpl", "msg is null when handleUpdateDataMessage!!");
            return;
        }
        Bundle data = message.getData();
        if (data != null) {
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "handleUpdateDataMessage:data is not null");
            long j = data.getLong("loop_interval");
            long j2 = data.getLong("time_stamp");
            long j3 = data.getLong("send_message_time_stamp");
            boolean z = data.getBoolean("is_background");
            boolean z2 = data.getBoolean("is_last_message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleUpdateDataMessage:start detect network,messageTimeStamp:");
            sb.append(j2);
            sb.append(" sendMessageTimeStamp:");
            sb.append(j3);
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb));
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "update process alive data");
            long jLJFF = ToolUtils.LJFF();
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(j2));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(new Date(jLJFF));
            if (calendar2.get(6) - calendar.get(6) == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("find cross date process doze, start new process, messageTimeStamp is ");
                sb2.append(j2);
                sb2.append(" currentTimeMillis is ");
                sb2.append(jLJFF);
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb2));
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(11, 0);
                calendar3.set(12, 0);
                calendar3.set(13, 0);
                timeInMillis = calendar3.getTimeInMillis();
                long j4 = jLJFF - timeInMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("发现跨天冻结，昨天的存活时长为: ");
                sb3.append(timeInMillis - j2);
                sb3.append(" 今天的存活时长为: ");
                sb3.append(j4);
                C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb3));
                Bundle bundle = new Bundle();
                bundle.putLong("init_duration", j4);
                Message messageObtainMessage = this.c.obtainMessage(1281955);
                messageObtainMessage.setData(bundle);
                this.c.sendMessage(messageObtainMessage);
                z2 = true;
            } else {
                if (calendar2.get(6) - calendar.get(6) > 1) {
                    this.c.sendEmptyMessage(1281955);
                    C0HZA.LIZIZ("PushStatisticsQATag", "发现跨多天的冻结,丢弃本条统计，直接开始新的进程统计任务");
                    return;
                }
                timeInMillis = jLJFF;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("更新");
            sb4.append(this.d);
            sb4.append("文件里进程相关的数据");
            C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb4));
            InterfaceC449890Hdo interfaceC449890HdoLIZIZ = ((C449850Hdk) C449850Hdk.LIZLLL()).LIZIZ();
            String str = this.d;
            String str2 = this.e;
            String str3 = this.f;
            DataType dataType = DataType.PROCESS;
            long j5 = timeInMillis;
            boolean zLJJ = ((C449800Hdf) interfaceC449890HdoLIZIZ).LJJ(str, str2, str3, dataType, timeInMillis, j2, j3, j, true, this.h, z, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zLJJ) {
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "find process dozed,update processSessionId");
                this.f = C449860Hdl.LIZ(this.d, dataType);
                zLIZ = false;
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("开始判断");
                sb5.append(this.d);
                sb5.append("的网络可用性");
                C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb5));
                C449850Hdk c449850Hdk = (C449850Hdk) C449850Hdk.LIZLLL();
                if (c449850Hdk.LJ == null) {
                    synchronized (c449850Hdk) {
                        if (c449850Hdk.LJ == null) {
                            c449850Hdk.LJ = new Object() { // from class: X.0HdH
                                public int LIZ = -1;

                                public static boolean LIZIZ() {
                                    final boolean[] zArr = {false};
                                    C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", "start detect network available with NETWORK_DETECT_MODE_API");
                                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                                    Future<?> futureSubmitRunnable = ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HBe
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", "start request NETWORK_DETECT_URL_PATH");
                                                NetworkClient networkClient = NetworkClient.getDefault();
                                                new StringBuilder();
                                                String str4 = networkClient.get(O.C(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mHost, "/cloudpush/ping/"));
                                                C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", O.C("finish request NETWORK_DETECT_URL_PATH, response: ", str4));
                                                zArr[0] = TextUtils.equals("success", str4);
                                            } finally {
                                                try {
                                                } finally {
                                                }
                                            }
                                        }
                                    });
                                    long j6 = ((C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ()).LIZIZ.LJIILJJIL;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("waiting ");
                                    sb6.append(j6);
                                    sb6.append(" mill for api request detect");
                                    C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", StringBuilderCache.release(sb6));
                                    try {
                                        if (!countDownLatch.await(j6, TimeUnit.MILLISECONDS)) {
                                            boolean zCancel = futureSubmitRunnable.cancel(true);
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append("finish waiting after timeout , cancelNetworkRequest result is ");
                                            sb7.append(zCancel);
                                            C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", StringBuilderCache.release(sb7));
                                        }
                                    } catch (InterruptedException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.pus.a.sta1.supporter.im.NetworkDetectServiceImpl", "isNetworkAvailableByCloudPush", "java/lang/InterruptedException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", "finish waiting , isNetworkAvailable is " + zArr[0]);
                                    return zArr[0];
                                }

                                public final synchronized boolean LIZ(Context context) {
                                    boolean zLIZIZ;
                                    int i;
                                    int i2;
                                    zLIZIZ = false;
                                    if (this.LIZ == -1) {
                                        if (ToolUtils.LJJIIZ(context)) {
                                            i2 = 1;
                                        } else {
                                            i2 = 0;
                                        }
                                        this.LIZ = i2;
                                    }
                                    C449770Hdc c449770Hdc = (C449770Hdc) ((C449850Hdk) C449850Hdk.LIZLLL()).LIZJ();
                                    if (this.LIZ == 1) {
                                        i = c449770Hdc.LIZIZ.LJIIL;
                                    } else {
                                        i = c449770Hdc.LIZIZ.LIZLLL;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("detect network available with networkDetectMode:");
                                    sb6.append(i);
                                    C0HZA.LIZIZ("PushStatisticsTag-->NetworkDetectServiceImpl", StringBuilderCache.release(sb6));
                                    if (i != 0) {
                                        if (i != 1) {
                                            if (i == 2) {
                                                try {
                                                    int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
                                                    if (effectiveConnectionType != -1 && effectiveConnectionType != 0 && effectiveConnectionType != 1) {
                                                        zLIZIZ = true;
                                                    }
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.pus.a.sta1.supporter.im.NetworkDetectServiceImpl", "isNetworkAvailableByTTNet", "java/lang/Throwable", ProfileManager.VERSION);
                                                    C0HZA.LJFF("PushStatisticsTag-->NetworkDetectServiceImpl", "error when detect network available with NETWORK_DETECT_MODE_NQE ", th);
                                                }
                                            }
                                        } else {
                                            zLIZIZ = LIZIZ();
                                        }
                                    } else if (context != null) {
                                        try {
                                            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
                                            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                                                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                                                    zLIZIZ = true;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.pus.a.sta1.supporter.im.NetworkDetectServiceImpl", "isNetworkAvailableBySystemApi", "java/lang/Throwable", ProfileManager.VERSION);
                                            C0HZA.LJFF("PushStatisticsTag-->NetworkDetectServiceImpl", "error when detect network available with NETWORK_DETECT_MODE_SYSTEM", th2);
                                        }
                                    }
                                    return zLIZIZ;
                                }
                            };
                        }
                    }
                }
                zLIZ = c449850Hdk.LJ.LIZ(this.j);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("完成网络可用性判断，当前网络状态：");
                sb6.append(zLIZ);
                C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb6));
            }
            C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "update network alive data");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("更新");
            sb7.append(this.d);
            sb7.append("文件里网络相关的数据");
            C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb7));
            InterfaceC449890Hdo interfaceC449890HdoLIZIZ2 = ((C449850Hdk) C449850Hdk.LIZLLL()).LIZIZ();
            String str4 = this.d;
            String str5 = this.e;
            String str6 = this.g;
            DataType dataType2 = DataType.NETWORK;
            if (((C449800Hdf) interfaceC449890HdoLIZIZ2).LJJ(str4, str5, str6, dataType2, j5, j2, j3, j, zLIZ, this.h, z, System.currentTimeMillis() - jCurrentTimeMillis)) {
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "find network dozed,update processSessionId");
                this.g = C449860Hdl.LIZ(this.d, dataType2);
            }
            boolean zLIZLLL = C0HBG.LIZLLL();
            if (zLIZLLL != this.h) {
                this.h = zLIZLLL;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("detected app ground status changed , mCurIsInBackGround is ");
                sb8.append(this.h);
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb8));
                this.c.sendEmptyMessage(1281957);
            }
            if (!z2) {
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "send next loop message");
                LIZJ(j5);
                return;
            } else {
                C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", "cur is last message , need't send next message , waiting for MSG_ON_NEW_PROCESS_START");
                return;
            }
        }
        C0HZA.LJ("PushStatisticsTag-->PushStatisticsServiceImpl", "data is null from msg!!");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!this.h) {
            if (!zBooleanValue) {
                return;
            }
        } else if (zBooleanValue) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("APP从 ");
        String str2 = "后台";
        if (this.h) {
            str = "后台";
        } else {
            str = "前台";
        }
        sb.append(str);
        sb.append(" 切换到了 ");
        if (!zBooleanValue) {
            str2 = "前台";
        }
        sb.append(str2);
        C0HZA.LIZIZ("PushStatisticsQATag", StringBuilderCache.release(sb));
        this.h = zBooleanValue;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("app ground status changed , isInBackGround is ");
        sb2.append(zBooleanValue);
        C0HZA.LIZIZ("PushStatisticsTag-->PushStatisticsServiceImpl", StringBuilderCache.release(sb2));
        this.c.sendEmptyMessage(1281957);
    }
}
