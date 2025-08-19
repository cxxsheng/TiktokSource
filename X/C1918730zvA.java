package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918730zvA {

    @SerializedName("process_info")
    public final C1918740zvB LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1918730zvA) && Intrinsics.areEqual(this.LIZ, ((C1918730zvA) obj).LIZ);
    }

    public final int hashCode() {
        C1918740zvB c1918740zvB = this.LIZ;
        if (c1918740zvB == null) {
            return 0;
        }
        return c1918740zvB.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchProcessInfo(processInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1918740zvB LIZ() {
        return this.LIZ;
    }

    public C1918730zvA() {
        this(null);
    }

    public C1918730zvA(C1918740zvB c1918740zvB) {
        this.LIZ = c1918740zvB;
    }
}
