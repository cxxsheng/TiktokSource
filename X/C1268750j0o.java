package X;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* renamed from: X.0j0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268750j0o implements InterfaceC1267070iy6 {
    public final LinkedList<C1268770j0q> LIZ = new LinkedList<>();
    public LinkedList<C1268830j0w> LIZIZ = new LinkedList<>();

    public final void LIZIZ(long j) throws NoSuchFieldException, SecurityException {
        MessageQueue queue;
        Field declaredField;
        Field declaredField2;
        Object obj;
        Object obj2;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == Looper.myLooper()) {
                queue = Looper.myQueue();
            } else {
                queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
            }
        } else {
            queue = null;
        }
        try {
            declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.MessageQueue").getDeclaredField("mMessages");
            declaredField.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.loo5.LooperMessageManager$CollectionStatePending", "gfie", "java/lang/Exception", ProfileManager.VERSION);
            declaredField = null;
        }
        try {
            declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Message").getDeclaredField("next");
            declaredField2.setAccessible(true);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.loo5.LooperMessageManager$CollectionStatePending", "gfie", "java/lang/Exception", ProfileManager.VERSION);
            declaredField2 = null;
        }
        if (queue != null && declaredField != null && declaredField2 != null) {
            try {
                synchronized (queue) {
                    try {
                        obj = declaredField.get(queue);
                    } catch (IllegalAccessException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.cr.loo5.LooperMessageManager$CollectionStatePending", "gmem1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        obj = null;
                    }
                    Message message = (Message) obj;
                    int i = 0;
                    while (message != null) {
                        int i2 = i + 1;
                        if (i >= 200) {
                            break;
                        }
                        C1268770j0q c1268770j0q = new C1268770j0q();
                        c1268770j0q.LIZ(message, j);
                        this.LIZ.add(c1268770j0q);
                        try {
                            obj2 = declaredField2.get(message);
                        } catch (IllegalAccessException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.cr.loo5.LooperMessageManager$CollectionStatePending", "gmem1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            obj2 = null;
                        }
                        message = (Message) obj2;
                        i = i2;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.loo5.LooperMessageManager$CollectionStatePending", "collectPendingMessage", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1267070iy6
    public final InterfaceC1267070iy6 LIZ(Message message, long j, long j2, long j3) {
        if (message != null) {
            C1268830j0w c1268830j0w = new C1268830j0w();
            c1268830j0w.LIZ(message, j3);
            c1268830j0w.LJ = j;
            c1268830j0w.LJFF = j2;
            this.LIZIZ.add(c1268830j0w);
        }
        return this;
    }
}
