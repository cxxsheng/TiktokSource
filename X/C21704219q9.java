package X;

import com.bytedance.lynx.webview.internal.LogExCallback;
import com.bytedance.lynx.webview.internal.Setting;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21704219q9 {
    public static final Object LIZ = new Object();
    public static LogExCallback LIZIZ = null;
    public static C21707519qg LIZJ = null;
    public static volatile Map<Integer, Vector<String>> LIZLLL = new ConcurrentHashMap();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);

    public static boolean LIZIZ() {
        if (!LJ.get()) {
            return false;
        }
        synchronized (LIZ) {
            if (((ConcurrentHashMap) LIZLLL).size() > 0 && (LIZJ != null || LIZIZ != null)) {
                Iterator it = ((ConcurrentHashMap) LIZLLL).entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Iterator it2 = ((Vector) entry.getValue()).iterator();
                    if (it2.hasNext()) {
                        LIZJ(((Integer) entry.getKey()).intValue(), (String) it2.next());
                        it2.remove();
                    } else {
                        it.remove();
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.19qg] */
    public static void LIZLLL() {
        synchronized (C21704219q9.class) {
            AtomicBoolean atomicBoolean = LJ;
            if (atomicBoolean.get()) {
                return;
            }
            if (Setting.LIZLLL().LIZJ("sdk_enable_normal_write", false) || C21699719pQ.LIZ) {
                LIZJ = new LogExCallback() { // from class: X.19qg
                    @Override // com.bytedance.lynx.webview.internal.LogExCallback
                    public final void onLogExd(String str, String str2) {
                    }

                    @Override // com.bytedance.lynx.webview.internal.LogExCallback
                    public final void onLogExe(String str, String str2) {
                    }

                    @Override // com.bytedance.lynx.webview.internal.LogExCallback
                    public final void onLogExi(String str, String str2) {
                    }
                };
            }
            if (!Setting.LIZLLL().LIZJ("sdk_enable_alog_write", true)) {
                LIZIZ = null;
            }
            if (atomicBoolean.compareAndSet(false, true)) {
            }
        }
    }

    public static void LIZJ(int i, String str) {
        LogExCallback logExCallback;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && (logExCallback = LIZIZ) != null) {
                        logExCallback.onLogExe("LYNX_TT_WEBVIEW_BACKEND", str);
                        return;
                    }
                    return;
                }
                LogExCallback logExCallback2 = LIZIZ;
                if (logExCallback2 == null) {
                    return;
                }
                logExCallback2.onLogExi("LYNX_TT_WEBVIEW_BACKEND", str);
                return;
            }
            LogExCallback logExCallback3 = LIZIZ;
            if (logExCallback3 == null) {
                return;
            }
            logExCallback3.onLogExd("LYNX_TT_WEBVIEW_BACKEND", str);
            return;
        }
        LogExCallback logExCallback4 = LIZIZ;
        if (logExCallback4 == null) {
            return;
        }
        logExCallback4.onLogExe("LYNX_TT_WEBVIEW_BACKEND", str);
    }

    public static void LIZ(int i, String str) {
        synchronized (LIZ) {
            AtomicBoolean atomicBoolean = LJFF;
            if (atomicBoolean.get()) {
                return;
            }
            Vector vector = (Vector) ((ConcurrentHashMap) LIZLLL).get(Integer.valueOf(i));
            if (vector == null) {
                vector = new Vector();
            }
            vector.add(str);
            ((ConcurrentHashMap) LIZLLL).put(Integer.valueOf(i), vector);
            if (vector.size() < 200) {
                return;
            }
            atomicBoolean.compareAndSet(false, true);
            ((ConcurrentHashMap) LIZLLL).clear();
        }
    }
}
