package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ub7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779460Ub7 {

    @SerializedName("serial_follow")
    public C779450Ub6 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C779460Ub7) && Intrinsics.areEqual(this.LIZ, ((C779460Ub7) obj).LIZ);
    }

    public final int hashCode() {
        C779450Ub6 c779450Ub6 = this.LIZ;
        if (c779450Ub6 == null) {
            return 0;
        }
        return c779450Ub6.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskClientRequest(followTaskRequest=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779460Ub7() {
        this(null);
    }

    public final void LIZ(C779450Ub6 c779450Ub6) {
        this.LIZ = c779450Ub6;
    }

    public C779460Ub7(C779450Ub6 c779450Ub6) {
        this.LIZ = c779450Ub6;
    }
}
