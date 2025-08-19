package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368801Op {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368801Op)) {
            return false;
        }
        C368801Op c368801Op = (C368801Op) obj;
        return Intrinsics.areEqual(this.LIZ, c368801Op.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368801Op.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionBaseResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C368801Op() {
        this(-1, "");
    }

    public C368801Op(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
