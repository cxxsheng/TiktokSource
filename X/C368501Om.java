package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368501Om {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368501Om)) {
            return false;
        }
        C368501Om c368501Om = (C368501Om) obj;
        return this.LIZ == c368501Om.LIZ && Intrinsics.areEqual(this.LIZIZ, c368501Om.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateAuthResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C368501Om() {
        this(0, null);
    }

    public C368501Om(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
