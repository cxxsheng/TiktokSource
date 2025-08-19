package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902250ZKy {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C902250ZKy)) {
            return false;
        }
        C902250ZKy c902250ZKy = (C902250ZKy) obj;
        return Intrinsics.areEqual(this.LIZ, c902250ZKy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c902250ZKy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiOptExtra(appDataString=");
        sb.append(this.LIZ);
        sb.append(", appDataJson=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C902250ZKy(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
