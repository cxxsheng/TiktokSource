package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0p0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499210p0W {
    public final AnchorType LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1499210p0W)) {
            return false;
        }
        C1499210p0W c1499210p0W = (C1499210p0W) obj;
        return this.LIZ == c1499210p0W.LIZ && Intrinsics.areEqual(this.LIZIZ, c1499210p0W.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1499210p0W.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Base(type=");
        sb.append(this.LIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1499210p0W(AnchorType type, JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = jSONObject;
        this.LIZJ = str;
    }
}
