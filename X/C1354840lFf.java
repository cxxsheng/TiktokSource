package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0lFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354840lFf {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354840lFf)) {
            return false;
        }
        C1354840lFf c1354840lFf = (C1354840lFf) obj;
        return Intrinsics.areEqual(this.LIZ, c1354840lFf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354840lFf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354840lFf.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateAnchorEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1354840lFf(Aweme aweme, String str, JSONObject jSONObject) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
    }
}
