package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126600fJX {

    @SerializedName("side_quest")
    public final C1126580fJV LIZ;

    @SerializedName("lottery_draw")
    public final C1126580fJV LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126600fJX)) {
            return false;
        }
        C1126600fJX c1126600fJX = (C1126600fJX) obj;
        return Intrinsics.areEqual(this.LIZ, c1126600fJX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126600fJX.LIZIZ);
    }

    public final int hashCode() {
        C1126580fJV c1126580fJV = this.LIZ;
        int iHashCode = (c1126580fJV == null ? 0 : c1126580fJV.hashCode()) * 31;
        C1126580fJV c1126580fJV2 = this.LIZIZ;
        return iHashCode + (c1126580fJV2 != null ? c1126580fJV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardRedPackTask(sideQuest=");
        sb.append(this.LIZ);
        sb.append(", lotteryDraw=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1126580fJV LIZ() {
        return this.LIZIZ;
    }

    public final C1126580fJV LIZIZ() {
        return this.LIZ;
    }

    public C1126600fJX() {
        this(null, null);
    }

    public C1126600fJX(C1126580fJV c1126580fJV, C1126580fJV c1126580fJV2) {
        this.LIZ = c1126580fJV;
        this.LIZIZ = c1126580fJV2;
    }
}
