package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803070VVm {

    @SerializedName("message")
    public String LIZ;

    @SerializedName("data")
    public C803060VVl LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C803070VVm)) {
            return false;
        }
        C803070VVm c803070VVm = (C803070VVm) obj;
        return Intrinsics.areEqual(this.LIZ, c803070VVm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c803070VVm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C803060VVl c803060VVl = this.LIZIZ;
        return iHashCode + (c803060VVl != null ? c803060VVl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoUserPassportNoticeResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C803060VVl LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C803070VVm() {
        this("", null);
    }

    public C803070VVm(String str, C803060VVl c803060VVl) {
        this.LIZ = str;
        this.LIZIZ = c803060VVl;
    }
}
