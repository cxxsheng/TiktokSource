package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979330bU0 {

    @SerializedName("task_data_config")
    public final C781202ud LIZ;

    @SerializedName("task_info")
    public AtomicTaskStruct LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979330bU0)) {
            return false;
        }
        C979330bU0 c979330bU0 = (C979330bU0) obj;
        return Intrinsics.areEqual(this.LIZ, c979330bU0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c979330bU0.LIZIZ);
    }

    public final int hashCode() {
        C781202ud c781202ud = this.LIZ;
        int iHashCode = (c781202ud == null ? 0 : c781202ud.hashCode()) * 31;
        AtomicTaskStruct atomicTaskStruct = this.LIZIZ;
        return iHashCode + (atomicTaskStruct != null ? atomicTaskStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientAiTaskInfo(config=");
        sb.append(this.LIZ);
        sb.append(", taskInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C781202ud LIZ() {
        return this.LIZ;
    }

    public final AtomicTaskStruct LIZIZ() {
        return this.LIZIZ;
    }

    public C979330bU0() {
        this(null, null);
    }

    public C979330bU0(C781202ud c781202ud, AtomicTaskStruct atomicTaskStruct) {
        this.LIZ = c781202ud;
        this.LIZIZ = atomicTaskStruct;
    }
}
