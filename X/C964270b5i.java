package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0b5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964270b5i implements InterfaceC961690b1Y {
    public final WeakReference<Object> LIZ;
    public final WeakReference<Function0<Map<String, Object>>> LIZIZ;
    public Map<String, Object> LIZJ = new LinkedHashMap();
    public final Map<String, Object> LIZLLL = new LinkedHashMap();
    public final Map<String, Object> LJ = new LinkedHashMap();

    @Override // X.InterfaceC961690b1Y
    public final Map<String, Object> LIZ() {
        Map<String, Object> mapLIZIZ = LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZJ);
        linkedHashMap.putAll(mapLIZIZ);
        linkedHashMap.putAll(this.LIZLLL);
        return linkedHashMap;
    }

    public final Map<String, Object> LIZIZ() {
        Object obj;
        Function0<Map<String, Object>> function0;
        Map<String, Object> mapInvoke;
        WeakReference<Object> weakReference = this.LIZ;
        if (weakReference != null) {
            obj = weakReference.get();
        } else {
            obj = null;
        }
        if (obj instanceof InterfaceC961690b1Y) {
            Map<String, Object> mapLIZ = ((InterfaceC961690b1Y) obj).LIZ();
            if (mapLIZ == null) {
                return this.LJ;
            }
            return mapLIZ;
        }
        WeakReference<Function0<Map<String, Object>>> weakReference2 = this.LIZIZ;
        if (weakReference2 != null && (function0 = weakReference2.get()) != null && (mapInvoke = function0.invoke()) != null) {
            return mapInvoke;
        }
        return this.LJ;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtendSourceWrapper(any=");
        WeakReference<Object> weakReference = this.LIZ;
        if (weakReference != null) {
            obj = weakReference.get();
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append(", lastDataMap=");
        sb.append(this.LIZJ);
        sb.append(", unitNodeMap=");
        sb.append(this.LIZLLL);
        sb.append("  crrentsource=");
        sb.append(LIZIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964270b5i(WeakReference<Object> weakReference, WeakReference<Function0<Map<String, Object>>> weakReference2) {
        this.LIZ = weakReference;
        this.LIZIZ = weakReference2;
    }
}
