package X;

import com.bytedance.ies.ugc.statisticlogger.SessionChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Utc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790930Utc {
    public final SessionChangeType LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C790930Utc)) {
            return false;
        }
        C790930Utc c790930Utc = (C790930Utc) obj;
        return this.LIZ == c790930Utc.LIZ && this.LIZIZ == c790930Utc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c790930Utc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c790930Utc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionChangeEvent(type=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", session=");
        sb.append(this.LIZJ);
        sb.append(", app_log=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C790930Utc(SessionChangeType type, long j, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = j;
        this.LIZJ = str;
        this.LIZLLL = jSONObject;
    }
}
