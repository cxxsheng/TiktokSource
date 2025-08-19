package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GO3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GO3 {
    public final Integer LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GO3)) {
            return false;
        }
        C0GO3 c0go3 = (C0GO3) obj;
        return Intrinsics.areEqual(this.LIZ, c0go3.LIZ) && this.LIZIZ == c0go3.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAICreationLoadingSceneStates(progress=");
        sb.append(this.LIZ);
        sb.append(", show=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GO3(Integer num, boolean z) {
        this.LIZ = num;
        this.LIZIZ = z;
    }
}
