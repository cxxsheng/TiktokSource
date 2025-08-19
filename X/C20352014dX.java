package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20352014dX {

    @SerializedName("insert_priority_dict")
    public final C20351714dU LIZ;

    @SerializedName("static_priority_dict")
    public final C20352114dY LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20352014dX)) {
            return false;
        }
        C20352014dX c20352014dX = (C20352014dX) obj;
        return Intrinsics.areEqual(this.LIZ, c20352014dX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20352014dX.LIZIZ);
    }

    public final int hashCode() {
        C20351714dU c20351714dU = this.LIZ;
        int iHashCode = (c20351714dU == null ? 0 : c20351714dU.hashCode()) * 31;
        C20352114dY c20352114dY = this.LIZIZ;
        return iHashCode + (c20352114dY != null ? c20352114dY.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTagsPriority(insertPriorityDict=");
        sb.append(this.LIZ);
        sb.append(", staticPriorityDict=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20351714dU LIZ() {
        return this.LIZ;
    }

    public final C20352114dY LIZIZ() {
        return this.LIZIZ;
    }

    public C20352014dX() {
        this(new C20351714dU(0L, 0L, 0L, 0L, 100000L), new C20352114dY(1401L, 1406L, 3401L, 3406L, 3411L, 3421L, 3426L, 3431L, 5401L, 5406L, 5411L, 5416L, 7401L, 7406L, 7406L, 9401L, 9406L, 9411L, 9421L, 9426L, 9431L, 9436L, 2500L, 11401L, 11406L, 11411L, 100000L));
    }

    public C20352014dX(C20351714dU c20351714dU, C20352114dY c20352114dY) {
        this.LIZ = c20351714dU;
        this.LIZIZ = c20352114dY;
    }
}
