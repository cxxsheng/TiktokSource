package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552100qNp {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;
    public Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1552100qNp)) {
            return false;
        }
        C1552100qNp c1552100qNp = (C1552100qNp) obj;
        return Intrinsics.areEqual(this.LIZ, c1552100qNp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1552100qNp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1552100qNp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1552100qNp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1552100qNp.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LJ;
        return iHashCode4 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBridgeEvent(funcName=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", callbackId=");
        sb.append(this.LIZJ);
        sb.append(", jsBridge=");
        sb.append(this.LIZLLL);
        sb.append(", iReturn=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1552100qNp(String str, JSONObject jSONObject) {
        this(str, jSONObject, null, null, null);
    }

    public C1552100qNp(String funcName, JSONObject jSONObject, String str, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        this.LIZ = funcName;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
        this.LIZLLL = obj;
        this.LJ = obj2;
    }
}
