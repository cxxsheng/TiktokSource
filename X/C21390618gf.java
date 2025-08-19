package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21390618gf {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21390618gf)) {
            return false;
        }
        C21390618gf c21390618gf = (C21390618gf) obj;
        return Intrinsics.areEqual(this.LIZ, c21390618gf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21390618gf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21390618gf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21390618gf.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.LIZLLL;
        return iHashCode3 + (jSONObject2 != null ? jSONObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickMobParams(tag=");
        sb.append((Object) this.LIZ);
        sb.append(", refer=");
        sb.append((Object) this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(", adExtraData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21390618gf() {
        this("", "", null, null);
    }

    public C21390618gf(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
    }
}
