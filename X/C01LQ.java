package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LQ {

    @SerializedName("failed_task_ids")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LQ) && Intrinsics.areEqual(this.LIZ, ((C01LQ) obj).LIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        if (strArr == null) {
            return 0;
        }
        return Arrays.hashCode(strArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationQueueCancelData(taskIds=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LQ() {
        this(null);
    }

    public C01LQ(String[] strArr) {
        this.LIZ = strArr;
    }
}
