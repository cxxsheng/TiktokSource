package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ClM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243891ClM {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final C0JY8 LIZJ;

    public /* synthetic */ C2243891ClM() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgSubscriber(eventName=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", jsEventDelegate=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        Map<String, Object> map = this.LIZIZ;
        if (map != null) {
            iHashCode = map.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2243891ClM.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.live.msgcenter.MsgSubscriber");
        C2243891ClM c2243891ClM = (C2243891ClM) obj;
        if (Intrinsics.areEqual(this.LIZ, c2243891ClM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243891ClM.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C2243891ClM(String eventName, Map<String, ? extends Object> map, C0JY8 jsEventDelegate) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        this.LIZ = eventName;
        this.LIZIZ = map;
        this.LIZJ = jsEventDelegate;
    }

    public static void LIZ(C2243891ClM c2243891ClM, String eventName, Map map) {
        Object obj;
        c2243891ClM.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0JY8 c0jy8 = c2243891ClM.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map2 = c2243891ClM.LIZIZ;
        if (map2 == null || (obj = map2.get("containerID")) == null) {
            obj = null;
        }
        if ((obj instanceof String) && obj != null) {
            linkedHashMap.put("containerID", obj);
        }
        c0jy8.LIZ(eventName, map, linkedHashMap);
    }
}
