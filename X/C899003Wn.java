package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C899003Wn {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C899003Wn)) {
            return false;
        }
        C899003Wn c899003Wn = (C899003Wn) obj;
        return Intrinsics.areEqual(this.LIZ, c899003Wn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c899003Wn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c899003Wn.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlienCardTemplateIdxInfo(aid=");
        sb.append(this.LIZ);
        sb.append(", businessInfo=");
        sb.append(this.LIZIZ);
        sb.append(", businessInfoJSON=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C899003Wn(String aid, String str, JSONObject businessInfoJSON) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(businessInfoJSON, "businessInfoJSON");
        this.LIZ = aid;
        this.LIZIZ = str;
        this.LIZJ = businessInfoJSON;
    }
}
