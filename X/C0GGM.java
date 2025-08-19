package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGM {

    @SerializedName("task_info")
    public C1140280ffb LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0GGM) && Intrinsics.areEqual(this.LIZ, ((C0GGM) obj).LIZ);
    }

    public final int hashCode() {
        C1140280ffb c1140280ffb = this.LIZ;
        if (c1140280ffb == null) {
            return 0;
        }
        return c1140280ffb.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalTaskGetResponseData(taskInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GGM() {
        this(null);
    }

    public C0GGM(C1140280ffb c1140280ffb) {
        this.LIZ = c1140280ffb;
    }
}
