package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1FSB, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FSB implements InterfaceC2332971GDs, C1FSC {
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final ConcurrentHashMap<String, Object> LIZJ = new ConcurrentHashMap<>();

    @Override // X.C1FSC
    public void release() {
        if (!this.LIZIZ.compareAndSet(false, true)) {
            return;
        }
        Enumeration<Object> enumerationElements = this.LIZJ.elements();
        while (enumerationElements.hasMoreElements()) {
            try {
                Object objNextElement = enumerationElements.nextElement();
                if (objNextElement instanceof C1FSC) {
                    ((C1FSC) objNextElement).release();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.BaseContext", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.LIZJ.clear();
    }

    public final String LIZIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.hashCode());
        sb.append(String.valueOf(hashCode()));
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ(C1FSC c1fsc) {
        if (this.LIZIZ.get()) {
            return null;
        }
        String strLIZIZ = LIZIZ(c1fsc);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            this.LIZJ.putIfAbsent(strLIZIZ, c1fsc);
        }
        return strLIZIZ;
    }

    @Override // X.InterfaceC2332971GDs
    public final Object get(String str) {
        if (this.LIZIZ.get() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.LIZJ.get(str);
    }

    @Override // X.InterfaceC2332971GDs
    public final Object remove(String str) {
        if (this.LIZIZ.get() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.LIZJ.remove(str);
    }

    @Override // X.InterfaceC2332971GDs
    public final String LIZ(Object obj, String str) {
        if (this.LIZIZ.get() || obj == null || TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZJ.putIfAbsent(str, obj);
        return str;
    }
}
