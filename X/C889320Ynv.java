package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ynv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889320Ynv {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final JSONObject LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C889320Ynv)) {
            return false;
        }
        C889320Ynv c889320Ynv = (C889320Ynv) obj;
        return Intrinsics.areEqual(this.LIZ, c889320Ynv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c889320Ynv.LIZIZ) && this.LIZJ == c889320Ynv.LIZJ && Intrinsics.areEqual(this.LIZLLL, c889320Ynv.LIZLLL) && this.LJ == c889320Ynv.LJ && Intrinsics.areEqual(this.LJFF, c889320Ynv.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.LJFF;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSearchCommentPanelEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", awemeIndex=");
        sb.append(this.LIZJ);
        sb.append(", commentId=");
        sb.append(this.LIZLLL);
        sb.append(", isShowInput=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C889320Ynv(String awemeId, String sessionId, boolean z, int i, String commentId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        this.LIZ = awemeId;
        this.LIZIZ = sessionId;
        this.LIZJ = i;
        this.LIZLLL = commentId;
        this.LJ = z;
        this.LJFF = jSONObject;
    }
}
