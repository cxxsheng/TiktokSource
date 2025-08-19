package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104390eji {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("task_key")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104390eji)) {
            return false;
        }
        C1104390eji c1104390eji = (C1104390eji) obj;
        return Intrinsics.areEqual(this.LIZ, c1104390eji.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104390eji.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeInfo(toast=");
        sb.append(this.LIZ);
        sb.append(", taskKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1104390eji(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
