package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0G9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415120G9j {
    public final boolean LIZ;
    public final C415130G9k LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415120G9j)) {
            return false;
        }
        C415120G9j c415120G9j = (C415120G9j) obj;
        return this.LIZ == c415120G9j.LIZ && Intrinsics.areEqual(this.LIZIZ, c415120G9j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c415120G9j.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C415130G9k c415130G9k = this.LIZIZ;
        int iHashCode = (i + (c415130G9k == null ? 0 : c415130G9k.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskResult(success=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(", output=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C415120G9j(boolean z, C415130G9k c415130G9k, JSONObject jSONObject) {
        this.LIZ = z;
        this.LIZIZ = c415130G9k;
        this.LIZJ = jSONObject;
    }
}
