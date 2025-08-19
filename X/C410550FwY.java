package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410550FwY {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("is_compensate")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410550FwY)) {
            return false;
        }
        C410550FwY c410550FwY = (C410550FwY) obj;
        return Intrinsics.areEqual(this.LIZ, c410550FwY.LIZ) && this.LIZIZ == c410550FwY.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdTreasureBoxRequest(taskKey=");
        sb.append(this.LIZ);
        sb.append(", isCompensate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C410550FwY() {
        this(null, 0);
    }

    public C410550FwY(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
