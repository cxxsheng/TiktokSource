package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Fmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404610Fmy extends AbstractC404640Fn1 {
    public final Integer LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final Map<String, Object> LIZLLL;

    public C404610Fmy() {
        this(null);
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
        sb.append("LoginEvent(eventCode=");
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

    public C404610Fmy(Object obj) {
        Map<String, Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        this.LIZ = null;
        this.LIZIZ = "LoginEvent";
        this.LIZJ = null;
        this.LIZLLL = mapEmptyMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404610Fmy)) {
            return false;
        }
        C404610Fmy c404610Fmy = (C404610Fmy) obj;
        if (Intrinsics.areEqual(this.LIZ, c404610Fmy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404610Fmy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404610Fmy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404610Fmy.LIZLLL)) {
            return true;
        }
        return false;
    }
}
