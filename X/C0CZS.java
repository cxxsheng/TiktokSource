package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CZS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZS {
    public final String LIZ;
    public final boolean LIZIZ;
    public final JSONObject LIZJ;

    public C0CZS() {
        this(7, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZS)) {
            return false;
        }
        C0CZS c0czs = (C0CZS) obj;
        return Intrinsics.areEqual(this.LIZ, c0czs.LIZ) && this.LIZIZ == c0czs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0czs.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Strategy {name: ");
        sb.append(this.LIZ);
        sb.append(", enable: ");
        sb.append(this.LIZIZ);
        sb.append(", extra: ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0CZS(int i, String name, boolean z) {
        name = (i & 1) != 0 ? "" : name;
        z = (i & 2) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = null;
    }
}
