package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XNR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNR {
    public static JSONObject LIZ(C837850Wn6 c837850Wn6) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = c837850Wn6.keys();
        if (itKeys == null) {
            return null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkExpressionValueIsNotNull(next, "keysIterable.next()");
            linkedList.add(next);
        }
        try {
            Object[] array = linkedList.toArray(new String[0]);
            if (array != null) {
                return new JSONObject(c837850Wn6, (String[]) array);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timon_monitor_impl.uti.jso11", "copyJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return c837850Wn6;
        }
    }
}
