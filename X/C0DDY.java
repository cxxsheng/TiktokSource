package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDY {

    @SerializedName("feedback_board")
    public final C0DDZ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0DDY) && Intrinsics.areEqual(this.LIZ, ((C0DDY) obj).LIZ);
    }

    public final int hashCode() {
        C0DDZ c0ddz = this.LIZ;
        if (c0ddz == null) {
            return 0;
        }
        return c0ddz.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackBoardResp(feedbackBoard=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0DDZ LIZ() {
        return this.LIZ;
    }

    public C0DDY() {
        this(null);
    }

    public C0DDY(C0DDZ c0ddz) {
        this.LIZ = c0ddz;
    }
}
