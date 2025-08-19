package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C474801mJ {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C474801mJ)) {
            return false;
        }
        C474801mJ c474801mJ = (C474801mJ) obj;
        return this.LIZ == c474801mJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c474801mJ.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiProfileDeleteModelResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C474801mJ() {
        this(-1, null);
    }

    public C474801mJ(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
