package X;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.horae.common.Logger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.02a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C654102a8 {
    public static final C654102a8 LIZLLL = new C654102a8();
    public static Method LJ;
    public static Object LJFF;
    public static MessageQueue LJI;
    public static Field LJII;
    public static Field LJIIIIZZ;
    public static Field LJIIIZ;
    public static Field LJIIJ;
    public static Field LJIIJJI;
    public int LIZ;
    public int LIZIZ = -1;
    public HandlerC654202a9 LIZJ;

    public final void LIZIZ() {
        try {
            if (LJI == null || LJII == null || LJIIIIZZ == null || LJFF == null || LJIIIZ == null || LJIIJ == null || LJIIJJI == null) {
                LJI = (MessageQueue) C02T7.LIZ(Looper.class, "mQueue").get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                LJII = C02T7.LIZ(MessageQueue.class, "mMessages");
                LJIIIIZZ = C02T7.LIZ(MessageQueue.class, "mNextBarrierToken");
                Object objLIZIZ = C02T6.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal"), "getInstance", new Object[0]);
                LJFF = objLIZIZ;
                LJIIIZ = C02T7.LIZ(objLIZIZ.getClass(), "mRoots");
                LJIIJ = C02T7.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl"), "mTraversalBarrier");
                LJIIJJI = C02T7.LIZ(Message.class, "next");
                Logger.LIZIZ(Logger.Level.INFO);
            }
            if (LJ == null) {
                LJ = C02T7.LIZIZ(MessageQueue.class, "removeSyncBarrier", Integer.TYPE);
            }
            if (this.LIZJ == null) {
                final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.02a9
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
                        super.handleMessage(message);
                        if (message.what == 1001) {
                            try {
                                int i = message.arg1;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C654102a8.LJ, C654102a8.LJI, new Object[]{Integer.valueOf(i)});
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("force remove lost barrier for:");
                                sb.append(i);
                                StringBuilderCache.release(sb);
                                Logger.LIZIZ(Logger.Level.WARNING);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.horae.java_impl.barrier.BarrierMonitor$BarrierHandler", "com_bytedance_platform_horae_java_impl_barrier_BarrierMonitor$BarrierHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("delete barrier message throwable !!!");
                                sb2.append(e);
                                StringBuilderCache.release(sb2);
                                Logger.LIZIZ(Logger.Level.WARNING);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "BarrierMonitor_initBarrierMonitorReflect_mBarrierHandler");
                this.LIZJ = (HandlerC654202a9) transmitHandler;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.horae.java_impl.barrier.BarrierMonitor", "initBarrierMonitorReflect", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static int LIZ(int i) throws IllegalAccessException, IllegalArgumentException {
        Object obj = LJIIIZ.get(LJFF);
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj2 = arrayList.get(i2);
                if (((Integer) LJIIJ.get(obj2)).intValue() == i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mTraversalBarrier == token : for viewRoot:");
                    sb.append(obj2);
                    StringBuilderCache.release(sb);
                    Logger.LIZIZ(Logger.Level.DEBUG);
                    return -1;
                }
            }
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" mRoots type is:");
        sb2.append(obj);
        StringBuilderCache.release(sb2);
        Logger.LIZ();
        return -1;
    }

    public final int LIZJ(WeakReference<Message> weakReference) {
        try {
            Message message = weakReference.get();
            ArrayList arrayList = new ArrayList();
            Message message2 = message;
            int i = -1;
            for (int i2 = 0; message2 != null && i2 < 5 && message2.getTarget() == null; i2++) {
                int i3 = message2.arg1;
                if (i3 < 0) {
                    break;
                }
                if (i3 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("barrier message:");
                    sb.append(message2);
                    sb.append(" getWhen:");
                    sb.append(message2.getWhen());
                    StringBuilderCache.release(sb);
                    Logger.LIZIZ(Logger.Level.DEBUG);
                }
                i = message2.arg1;
                arrayList.add(Integer.valueOf(i));
                message2 = (Message) LJIIJJI.get(message2);
            }
            int size = arrayList.size();
            if (size > 0) {
                int i4 = 0;
                while (LIZ(((Integer) arrayList.get(i4)).intValue()) >= 0) {
                    i4++;
                    if (i4 >= size) {
                        if (this.LIZIZ != i) {
                            this.LIZ = 0;
                            this.LIZIZ = i;
                        }
                        int iIntValue = ((Integer) LJIIIIZZ.get(LJI)).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("last barrier message token:");
                        sb2.append(i);
                        sb2.append(" MessageQueue::mNextBarrierToken:");
                        sb2.append(iIntValue);
                        StringBuilderCache.release(sb2);
                        Logger.Level level = Logger.Level.INFO;
                        Logger.LIZIZ(level);
                        if (i < iIntValue) {
                            this.LIZ++;
                        }
                        if (this.LIZ < 2) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("token < mNextBarrierToken try again,mCheckTime:");
                            sb3.append(this.LIZ);
                            StringBuilderCache.release(sb3);
                            Logger.LIZIZ(level);
                            return -1;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("firstMsg:");
                        sb4.append(message);
                        StringBuilderCache.release(sb4);
                        Logger.LIZIZ(Logger.Level.WARNING);
                        QmiHandler.removeMessages2(this.LIZJ, 1001);
                        int i5 = -1;
                        int i6 = 0;
                        do {
                            int iIntValue2 = ((Integer) arrayList.get(i6)).intValue();
                            if (iIntValue2 < iIntValue) {
                                Message messageObtainMessage = obtainMessage(1001, iIntValue2, 0);
                                messageObtainMessage.setAsynchronous(true);
                                sendMessage(messageObtainMessage);
                                i5 = iIntValue2;
                            }
                            i6++;
                        } while (i6 < size);
                        this.LIZ = 0;
                        this.LIZIZ = -1;
                        return i5;
                    }
                }
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.horae.java_impl.barrier.BarrierMonitor", "checkAndRemoveDangerBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.LIZIZ(Logger.Level.WARNING);
            return -1;
        }
    }
}
