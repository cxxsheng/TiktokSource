package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ynw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889330Ynw {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C889330Ynw)) {
            return false;
        }
        C889330Ynw c889330Ynw = (C889330Ynw) obj;
        return Intrinsics.areEqual(this.LIZ, c889330Ynw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c889330Ynw.LIZIZ) && this.LIZJ == c889330Ynw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c889330Ynw.LIZLLL) && Intrinsics.areEqual(this.LJ, c889330Ynw.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return ((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSearchSharePanelEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", awemeIndex=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C889330Ynw(String awemeId, String sessionId, int i, JSONObject jSONObject, String type) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = awemeId;
        this.LIZIZ = sessionId;
        this.LIZJ = i;
        this.LIZLLL = jSONObject;
        this.LJ = type;
    }
}
