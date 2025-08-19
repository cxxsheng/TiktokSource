package X;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;

/* renamed from: X.0INt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C469820INt {
    public final HandlerThread LIZ;
    public final HandlerC470010IOm LIZIZ;

    public C469820INt() {
        try {
            if (!PlayerSettingCenter.getEnableCommonThreadReplaceEngineNew()) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("vcloud.engine.download.tasks");
                this.LIZ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
            } else {
                this.LIZ = ThreadUtil.getHandlerThread("vcloud.engine.download.tasks");
            }
            final Looper looper = this.LIZ.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0IOm
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public static void LJI(Message message) {
                    C470020IOn c470020IOn;
                    try {
                        Object obj = message.obj;
                        if (!(obj instanceof ArrayList)) {
                            TTVideoEngineLog.d("TTVideoEngine.Downloader", "[downloader] obj should instance of ArrayList");
                            return;
                        }
                        ArrayList arrayList = (ArrayList) obj;
                        C470050IOq c470050IOq = (C470050IOq) arrayList.get(0);
                        int i = message.what;
                        if (i != 10) {
                            if (i == 11 && arrayList.size() == 2 && (c470020IOn = (C470020IOn) arrayList.get(1)) != null) {
                                c470050IOq.LJFF(c470020IOn.LIZ, c470020IOn.LIZIZ);
                                return;
                            }
                            return;
                        }
                        c470050IOq.getClass();
                        C438960H3b c438960H3b = new C438960H3b(null, "TTVideoEngine_download_database_v01");
                        c470050IOq.LJII = c438960H3b;
                        if (!c438960H3b.LIZLLL) {
                            return;
                        }
                        TTVideoEngineLog.d("TTVideoEngine.Downloader", "[downloader] open db success");
                        c470050IOq.LJFF = c470050IOq.LIZ();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.tt.do.Downloader$TaskThread$1", "com_ss_ttvideoengine_download_Downloader$TaskThread$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        TTVideoEngineLog.d(th);
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "Downloader$TaskThread_<init>_mHandler");
            this.LIZIZ = (HandlerC470010IOm) transmitHandler;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.do.dow56", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            this.LIZ = null;
            this.LIZIZ = null;
        }
    }
}
