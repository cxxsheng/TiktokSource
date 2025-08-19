package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964100b5R {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("toast")
    public final C964110b5S LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964100b5R)) {
            return false;
        }
        C964100b5R c964100b5R = (C964100b5R) obj;
        return Intrinsics.areEqual(this.LIZ, c964100b5R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964100b5R.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C964110b5S c964110b5S = this.LIZIZ;
        return iHashCode + (c964110b5S != null ? c964110b5S.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggTaskData(taskId=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964110b5S LIZ() {
        return this.LIZIZ;
    }

    public C964100b5R() {
        this(null, null);
    }

    public C964100b5R(String str, C964110b5S c964110b5S) {
        this.LIZ = str;
        this.LIZIZ = c964110b5S;
    }
}
