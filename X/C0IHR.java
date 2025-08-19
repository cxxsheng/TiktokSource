package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.anr.sp.LinkedListProxyForWorks;
import com.bytedance.platform.godzilla.utils.FieldUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.reflect.Field;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.0IHR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHR {
    public static Handler LIZ;
    public static LinkedListProxyForWorks LIZIZ;

    public static void LIZ(Handler handler) {
        if (handler == null) {
            return;
        }
        try {
            Field field = FieldUtils.getField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(Handler.class.getName()), "mCallback");
            if (field == null) {
                return;
            }
            field.setAccessible(true);
            field.set(handler, new Handler.Callback() { // from class: X.0IHS
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LIZ(message);
                        StackCarrier.restore();
                        return true;
                    } catch (Throwable th) {
                        StackCarrier.restore();
                        throw th;
                    }
                }

                public static void LIZ(Message message) {
                    LinkedListProxyForWorks linkedListProxyForWorks;
                    if (message.what == 1) {
                        try {
                            if (C0IHR.LIZ != null && (linkedListProxyForWorks = C0IHR.LIZIZ) != null) {
                                LinkedList linkedList = (LinkedList) linkedListProxyForWorks.clone();
                                C0IHR.LIZIZ.clear();
                                QmiHandler.removeMessages2(C0IHR.LIZ, 1);
                                if (linkedList.size() > 0) {
                                    Iterator it = linkedList.iterator();
                                    while (it.hasNext()) {
                                        ((Runnable) it.next()).run();
                                    }
                                }
                            }
                        } catch (ConcurrentModificationException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pla.god.anr1.sp.QueuedWorkProxyAboveOrEqualsAndroid0$2", "com_bytedance_platform_godzilla_anr_sp_QueuedWorkProxyAboveOrEqualsAndroid0$2_fork_by_async_handleMessage", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                        }
                    }
                }
            });
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.god.anr1.sp.QueuedWorkProxyAboveOrEqualsAndroid0", "hooksHandlerInQueueWork", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pla.god.anr1.sp.QueuedWorkProxyAboveOrEqualsAndroid0", "hooksHandlerInQueueWork", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
