package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Fmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404620Fmz extends AbstractC404640Fn1 {
    public final Integer LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final Map<String, Object> LIZLLL;

    public C404620Fmz() {
        this(null, null, null, 15);
    }

    @Override // X.AbstractC404640Fn1
    public final JSONObject LIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC404640Fn1
    public final Integer LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC404640Fn1
    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Integer num = this.LIZ;
        int iHashCode4 = 0;
        if (num == null) {
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        int i = iHashCode * 31;
        String str = this.LIZIZ;
        if (str == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        int i2 = (i + iHashCode2) * 31;
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = jSONObject.hashCode();
        }
        int i3 = (i2 + iHashCode3) * 31;
        Map<String, Object> map = this.LIZLLL;
        if (map != null) {
            iHashCode4 = map.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomEvent(eventCode=");
        sb.append(this.LIZ);
        sb.append(", eventName=");
        sb.append((Object) this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", customAttributes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404620Fmz)) {
            return false;
        }
        C404620Fmz c404620Fmz = (C404620Fmz) obj;
        if (Intrinsics.areEqual(this.LIZ, c404620Fmz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404620Fmz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404620Fmz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404620Fmz.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C404620Fmz(Integer num, String str, JSONObject jSONObject, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        jSONObject = (i & 4) != 0 ? null : jSONObject;
        Map<String, Object> mapEmptyMap = (i & 8) != 0 ? MapsKt__MapsKt.emptyMap() : null;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
        this.LIZLLL = mapEmptyMap;
    }
}
