package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ClN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243901ClN {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final C0JYB LIZJ;

    public /* synthetic */ C2243901ClN() {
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
        if (!Intrinsics.areEqual(C2243901ClN.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.msgcenter.MsgSubscriber");
        C2243901ClN c2243901ClN = (C2243901ClN) obj;
        if (Intrinsics.areEqual(this.LIZ, c2243901ClN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243901ClN.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C2243901ClN(String eventName, Map<String, ? extends Object> map, C0JYB jsEventDelegate) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        this.LIZ = eventName;
        this.LIZIZ = map;
        this.LIZJ = jsEventDelegate;
    }

    public static void LIZ(C2243901ClN c2243901ClN, String eventName, Map map) {
        Object obj;
        c2243901ClN.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0JYB c0jyb = c2243901ClN.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map2 = c2243901ClN.LIZIZ;
        if (map2 == null || (obj = map2.get("containerID")) == null) {
            obj = null;
        }
        if ((obj instanceof String) && obj != null) {
            linkedHashMap.put("containerID", obj);
        }
        c0jyb.LIZ(eventName, map, linkedHashMap);
    }
}
