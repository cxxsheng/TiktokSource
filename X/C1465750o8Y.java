package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465750o8Y {

    @SerializedName("interact_entrance_item")
    public final C1465730o8W LIZ;

    @SerializedName("can_continue")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1465750o8Y)) {
            return false;
        }
        C1465750o8Y c1465750o8Y = (C1465750o8Y) obj;
        return Intrinsics.areEqual(this.LIZ, c1465750o8Y.LIZ) && this.LIZIZ == c1465750o8Y.LIZIZ;
    }

    public final int hashCode() {
        C1465730o8W c1465730o8W = this.LIZ;
        return ((c1465730o8W == null ? 0 : c1465730o8W.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinuePlayResponse(interactEntranceItem=");
        sb.append(this.LIZ);
        sb.append(", canContinue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final C1465730o8W LIZIZ() {
        return this.LIZ;
    }

    public C1465750o8Y() {
        this(null, false);
    }

    public C1465750o8Y(C1465730o8W c1465730o8W, boolean z) {
        this.LIZ = c1465730o8W;
        this.LIZIZ = z;
    }
}
