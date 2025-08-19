package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236831CZy {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public JSONObject LIZLLL;

    public C2236831CZy() {
        this(0, 0, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236831CZy)) {
            return false;
        }
        C2236831CZy c2236831CZy = (C2236831CZy) obj;
        return this.LIZ == c2236831CZy.LIZ && this.LIZIZ == c2236831CZy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2236831CZy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2236831CZy.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardCommonResult(code=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", errMsg=");
        sb.append(this.LIZJ);
        sb.append(", originData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2236831CZy(int i, int i2, String errMsg, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 1 : i2;
        errMsg = (i3 & 4) != 0 ? "" : errMsg;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = errMsg;
        this.LIZLLL = null;
    }
}
