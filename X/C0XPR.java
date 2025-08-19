package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XPR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XPR {

    @SerializedName("sidebar")
    public final C0XPQ LIZ;

    @SerializedName("profile_sidebar")
    public final C0XPQ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XPR)) {
            return false;
        }
        C0XPR c0xpr = (C0XPR) obj;
        return Intrinsics.areEqual(this.LIZ, c0xpr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xpr.LIZIZ);
    }

    public final int hashCode() {
        C0XPQ c0xpq = this.LIZ;
        int iHashCode = (c0xpq == null ? 0 : c0xpq.hashCode()) * 31;
        C0XPQ c0xpq2 = this.LIZIZ;
        return iHashCode + (c0xpq2 != null ? c0xpq2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageCombineBody(sidebar=");
        sb.append(this.LIZ);
        sb.append(", profileSidebar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0XPQ LIZ() {
        return this.LIZIZ;
    }

    public final C0XPQ LIZIZ() {
        return this.LIZ;
    }

    public C0XPR() {
        this(null, null);
    }

    public C0XPR(C0XPQ c0xpq, C0XPQ c0xpq2) {
        this.LIZ = c0xpq;
        this.LIZIZ = c0xpq2;
    }
}
