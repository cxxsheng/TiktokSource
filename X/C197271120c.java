package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.120c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197271120c {
    public final String LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197271120c)) {
            return false;
        }
        C197271120c c197271120c = (C197271120c) obj;
        return Intrinsics.areEqual(this.LIZ, c197271120c.LIZ) && this.LIZIZ == c197271120c.LIZIZ && Intrinsics.areEqual(this.LIZJ, c197271120c.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c197271120c.LIZLLL) && Intrinsics.areEqual(this.LJ, c197271120c.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameLaunchResult(cloudGameId=");
        sb.append(this.LIZ);
        sb.append(", resultType=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(", reportParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197271120c(int i, Integer num, String cloudGameId, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(cloudGameId, "cloudGameId");
        this.LIZ = cloudGameId;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = jSONObject;
    }
}
