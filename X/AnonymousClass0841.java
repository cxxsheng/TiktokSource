package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0841, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0841 {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0841)) {
            return false;
        }
        AnonymousClass0841 anonymousClass0841 = (AnonymousClass0841) obj;
        return this.LIZ == anonymousClass0841.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0841.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayedCheckResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0841() {
        this(0, null);
    }

    public AnonymousClass0841(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
