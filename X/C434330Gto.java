package X;

import android.net.NetworkInfo;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import org.apache.commons.net.ntp.NTPUDPClient;
import org.apache.commons.net.ntp.TimeInfo;

/* renamed from: X.0Gto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C434330Gto {
    public final PthreadHandlerThreadV2 LIZ;
    public final HandlerC434610GuG LIZIZ;

    public final void LIZ(int i) {
        HandlerC434610GuG handlerC434610GuG;
        if (this.LIZ != null && (handlerC434610GuG = this.LIZIZ) != null) {
            handlerC434610GuG.sendEmptyMessage(i);
        }
    }

    public C434330Gto(final C434240Gtf c434240Gtf) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DnsHandlerThread");
        this.LIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0GuG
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
                String str;
                int type;
                if (message != null && (str = c434240Gtf.U5) != null && !str.equals("null")) {
                    if (message.what != 104 || c434240Gtf.S5 != -1) {
                        C434240Gtf c434240Gtf2 = c434240Gtf;
                        NetworkInfo networkInfoLIZLLL = C435360GvT.LIZLLL(c434240Gtf2.b);
                        try {
                            if (networkInfoLIZLLL != null && networkInfoLIZLLL.isAvailable()) {
                                type = networkInfoLIZLLL.getType();
                                if (type != -1) {
                                    if (type != c434240Gtf2.S5) {
                                        c434240Gtf2.S5 = type;
                                    } else if (c434240Gtf.O5 == null) {
                                    }
                                }
                                C434240Gtf c434240Gtf3 = c434240Gtf;
                                c434240Gtf3.O5 = InetAddress.getByName(c434240Gtf3.U5);
                            } else {
                                type = -1;
                            }
                            C434240Gtf c434240Gtf32 = c434240Gtf;
                            c434240Gtf32.O5 = InetAddress.getByName(c434240Gtf32.U5);
                        } catch (UnknownHostException e) {
                            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService$MyNTPTask$1", "com_ss_videoarch_liveplayer_log_LiveLoggerService$MyNTPTask$1_fork_by_async_handleMessage", "java/net/UnknownHostException", ProfileManager.VERSION);
                            c434240Gtf.O5 = null;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        c434240Gtf2.S5 = type;
                    } else {
                        C434240Gtf c434240Gtf322 = c434240Gtf;
                        c434240Gtf322.O5 = InetAddress.getByName(c434240Gtf322.U5);
                    }
                    if (message.what == 103) {
                        C434240Gtf c434240Gtf4 = c434240Gtf;
                        NTPUDPClient nTPUDPClient = c434240Gtf4.N5;
                        if (nTPUDPClient != null) {
                            try {
                                nTPUDPClient.open();
                                InetAddress inetAddress = c434240Gtf4.O5;
                                if (inetAddress != null) {
                                    TimeInfo time = c434240Gtf4.N5.getTime(inetAddress);
                                    if (time != null) {
                                        long time2 = time.getMessage().getOriginateTimeStamp().getTime();
                                        long time3 = time.getMessage().getReceiveTimeStamp().getTime();
                                        long time4 = time.getMessage().getTransmitTimeStamp().getTime();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        c434240Gtf4.X5 = ((time3 - time2) + (time4 - jCurrentTimeMillis)) / 2;
                                        MyLog.d("zdh", "ori:" + time2 + " rec:" + time3 + " trans:" + time4 + " destTs:" + jCurrentTimeMillis + " diff:" + c434240Gtf4.X5);
                                    }
                                }
                            } catch (SocketException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.log.LiveLoggerService", "ntp", "java/net/SocketException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.vid8.liv16.log.LiveLoggerService", "ntp", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                        if (c434240Gtf.T5) {
                            sendEmptyMessageDelayed(103, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveLoggerService$MyNTPTask_<init>_mHandler");
        this.LIZIZ = (HandlerC434610GuG) transmitHandler;
    }
}
