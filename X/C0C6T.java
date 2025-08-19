package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6T {

    @SerializedName("feedback_id")
    public final long LIZ;

    @SerializedName("err_code")
    public final int LIZIZ;

    @SerializedName("message")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0C6T)) {
            return false;
        }
        C0C6T c0c6t = (C0C6T) obj;
        return this.LIZ == c0c6t.LIZ && this.LIZIZ == c0c6t.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0c6t.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractGamePostFeedbackResponse(feedbackId=");
        sb.append(this.LIZ);
        sb.append(", errCode=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0C6T(long j, int i, String str) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
