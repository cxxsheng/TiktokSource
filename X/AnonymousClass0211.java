package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0211, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0211 {
    public final boolean LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0211)) {
            return false;
        }
        AnonymousClass0211 anonymousClass0211 = (AnonymousClass0211) obj;
        return this.LIZ == anonymousClass0211.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0211.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0211.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return ((i + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPitayaResult(success=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0211(String error, JSONObject jSONObject, boolean z) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = z;
        this.LIZIZ = jSONObject;
        this.LIZJ = error;
    }
}
