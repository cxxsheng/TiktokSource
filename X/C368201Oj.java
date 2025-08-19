package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368201Oj {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368201Oj)) {
            return false;
        }
        C368201Oj c368201Oj = (C368201Oj) obj;
        return this.LIZ == c368201Oj.LIZ && Intrinsics.areEqual(this.LIZIZ, c368201Oj.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportCancelMemoryPushResponse(status_code=");
        sb.append(this.LIZ);
        sb.append(", status_msg=");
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

    public C368201Oj() {
        this(-1, null);
    }

    public C368201Oj(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
