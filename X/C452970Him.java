package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0Him, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452970Him {
    public static final Queue<InvocationHandler> LIZ = new ConcurrentLinkedQueue();

    public static void LIZ(String str, Object... objArr) {
        HashMap map = new HashMap();
        map.put("name", str);
        map.put("args", objArr);
        Object[] objArr2 = {"ttwebviewdelegate", 1, map};
        Iterator it = ((ConcurrentLinkedQueue) LIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InvocationHandler) it.next()).invoke(null, null, objArr2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.Monitor", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Monitors: error occurs when executing ");
                sb.append(objArr[0]);
                C21704119q8.LIZIZ(StringBuilderCache.release(sb), th.toString());
            }
        }
    }
}
