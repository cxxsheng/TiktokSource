package X;

import android.os.Message;
import android.os.MessageQueue;
import com.bytedance.android.ec.core.anchorv3.BasePdpMessageOptWorker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346470DbO {
    public static Message LIZIZ(MessageQueue messageQueue) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        try {
            Field value = BasePdpMessageOptWorker.LJI.getValue();
            if (value != null) {
                obj = value.get(messageQueue);
            } else {
                obj = null;
            }
            if (!(obj instanceof Message)) {
                return null;
            }
            return (Message) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion", "gme", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Object LIZ(Message message) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Object obj = null;
        if (message.what != 159) {
            return null;
        }
        if (BasePdpMessageOptWorker.LJFF == null) {
            try {
                declaredField = message.obj.getClass().getDeclaredField("mLifecycleStateRequest");
                declaredField.setAccessible(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion", "glif1sta1re", "java/lang/Exception", ProfileManager.VERSION);
                declaredField = null;
            }
            BasePdpMessageOptWorker.LJFF = declaredField;
        }
        try {
            Field field = BasePdpMessageOptWorker.LJFF;
            if (field != null) {
                obj = field.get(message.obj);
                return obj;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.anc.BasePdpMessageOptWorker$Companion", "glif1sta1re", "java/lang/Exception", ProfileManager.VERSION);
        }
        return obj;
    }
}
