package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976610bPc {

    @SerializedName("negative_feedback_setting")
    public final C994130brs LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C976610bPc) && Intrinsics.areEqual(this.LIZ, ((C976610bPc) obj).LIZ);
    }

    public final int hashCode() {
        C994130brs c994130brs = this.LIZ;
        if (c994130brs == null) {
            return 0;
        }
        return c994130brs.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedConfigStruct(feedbackSetting=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C994130brs LIZ() {
        return this.LIZ;
    }

    public C976610bPc() {
        this(null);
    }

    public C976610bPc(C994130brs c994130brs) {
        this.LIZ = c994130brs;
    }
}
