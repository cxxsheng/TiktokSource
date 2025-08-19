package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VN6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VN6 {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0VN5 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VN6)) {
            return false;
        }
        C0VN6 c0vn6 = (C0VN6) obj;
        return Intrinsics.areEqual(this.LIZ, c0vn6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vn6.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0VN5 c0vn5 = this.LIZIZ;
        return iHashCode + (c0vn5 != null ? c0vn5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendSmsCodeResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0VN5 LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VN6() {
        this(null, null);
    }

    public C0VN6(String str, C0VN5 c0vn5) {
        this.LIZ = str;
        this.LIZIZ = c0vn5;
    }
}
