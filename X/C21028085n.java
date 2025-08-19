package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21028085n {

    @SerializedName("err_no")
    public final Integer LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21028085n)) {
            return false;
        }
        C21028085n c21028085n = (C21028085n) obj;
        return Intrinsics.areEqual(this.LIZ, c21028085n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21028085n.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadTaskResponseData(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C21028085n() {
        this(null, null);
    }

    public C21028085n(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
