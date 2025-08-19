package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08EM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EM {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final JsonElement LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08EM)) {
            return false;
        }
        C08EM c08em = (C08EM) obj;
        return this.LIZ == c08em.LIZ && Intrinsics.areEqual(this.LIZIZ, c08em.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08em.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MangoTasksResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C08EM() {
        this(-1, null, null);
    }

    public C08EM(int i, String str, JsonElement jsonElement) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = jsonElement;
    }
}
