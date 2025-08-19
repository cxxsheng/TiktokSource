package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722380uoT {

    @SerializedName("dark")
    public C1722390uoU LIZ;

    @SerializedName("light")
    public C1722390uoU LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1722380uoT)) {
            return false;
        }
        C1722380uoT c1722380uoT = (C1722380uoT) obj;
        return Intrinsics.areEqual(this.LIZ, c1722380uoT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1722380uoT.LIZIZ);
    }

    public final int hashCode() {
        C1722390uoU c1722390uoU = this.LIZ;
        int iHashCode = (c1722390uoU == null ? 0 : c1722390uoU.hashCode()) * 31;
        C1722390uoU c1722390uoU2 = this.LIZIZ;
        return iHashCode + (c1722390uoU2 != null ? c1722390uoU2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleBgConfig(bubbleColorDark=");
        sb.append(this.LIZ);
        sb.append(", bubbleColorLight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1722390uoU LIZ() {
        return this.LIZ;
    }

    public final C1722390uoU LIZIZ() {
        return this.LIZIZ;
    }

    public C1722380uoT() {
        this(new C1722390uoU("E66675FF", "E60A8BFF", "FF0A8BFF"), new C1722390uoU("FF6675FF", "FF0A8BFF", "FF0A8BFF"));
    }

    public C1722380uoT(C1722390uoU c1722390uoU, C1722390uoU c1722390uoU2) {
        this.LIZ = c1722390uoU;
        this.LIZIZ = c1722390uoU2;
    }
}
