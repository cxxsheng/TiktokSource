package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215140hcL {

    @SerializedName("deep_answer_complete")
    public final C1215110hcI LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1215140hcL) && Intrinsics.areEqual(this.LIZ, ((C1215140hcL) obj).LIZ);
    }

    public final int hashCode() {
        C1215110hcI c1215110hcI = this.LIZ;
        if (c1215110hcI == null) {
            return 0;
        }
        return c1215110hcI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandContent(deepAnswerComplete=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1215110hcI LIZ() {
        return this.LIZ;
    }

    public C1215140hcL() {
        this(null);
    }

    public C1215140hcL(C1215110hcI c1215110hcI) {
        this.LIZ = c1215110hcI;
    }
}
