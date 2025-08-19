package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524430pfC extends C1524290pey {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524430pfC)) {
            return false;
        }
        C1524430pfC c1524430pfC = (C1524430pfC) obj;
        return this.LIZ == c1524430pfC.LIZ && Intrinsics.areEqual(this.LIZIZ, c1524430pfC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524430pfC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1524430pfC.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode = (i + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.LIZLLL;
        return iHashCode2 + (jSONObject3 != null ? jSONObject3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecoveryConfigModel(forceCloseAll=");
        sb.append(this.LIZ);
        sb.append(", aspect=");
        sb.append(this.LIZIZ);
        sb.append(", strategy=");
        sb.append(this.LIZJ);
        sb.append(", plugin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524430pfC() {
        this(false, null, null, null);
    }

    public C1524430pfC(boolean z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        super(null);
        this.LIZ = z;
        this.LIZIZ = jSONObject;
        this.LIZJ = jSONObject2;
        this.LIZLLL = jSONObject3;
    }
}
