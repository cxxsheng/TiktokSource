package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Fn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404630Fn0 extends AbstractC404640Fn1 {
    public final Integer LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final Map<String, Object> LIZLLL;

    public C404630Fn0() {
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
        Integer num = this.LIZ;
        int iHashCode3 = 0;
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
        if (jSONObject != null) {
            iHashCode3 = jSONObject.hashCode();
        }
        return ((i2 + iHashCode3) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogoutEvent(eventCode=");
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

    public C404630Fn0(Object obj) {
        Map<String, Object> customAttributes = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(customAttributes, "customAttributes");
        this.LIZ = null;
        this.LIZIZ = "LogoutEvent";
        this.LIZJ = null;
        this.LIZLLL = customAttributes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404630Fn0)) {
            return false;
        }
        C404630Fn0 c404630Fn0 = (C404630Fn0) obj;
        if (Intrinsics.areEqual(this.LIZ, c404630Fn0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404630Fn0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404630Fn0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404630Fn0.LIZLLL)) {
            return true;
        }
        return false;
    }
}
