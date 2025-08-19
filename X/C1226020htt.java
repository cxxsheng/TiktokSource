package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0htt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226020htt {

    @SerializedName("top")
    public final C1226030htu LIZ;

    @SerializedName("bottom")
    public final C1226030htu LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1226020htt)) {
            return false;
        }
        C1226020htt c1226020htt = (C1226020htt) obj;
        return Intrinsics.areEqual(this.LIZ, c1226020htt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1226020htt.LIZIZ);
    }

    public final int hashCode() {
        C1226030htu c1226030htu = this.LIZ;
        int iHashCode = (c1226030htu == null ? 0 : c1226030htu.hashCode()) * 31;
        C1226030htu c1226030htu2 = this.LIZIZ;
        return iHashCode + (c1226030htu2 != null ? c1226030htu2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewUIInfo(top=");
        sb.append(this.LIZ);
        sb.append(", bottom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1226030htu LIZ() {
        return this.LIZIZ;
    }

    public final C1226030htu LIZIZ() {
        return this.LIZ;
    }

    public C1226020htt() {
        this(null, null);
    }

    public C1226020htt(C1226030htu c1226030htu, C1226030htu c1226030htu2) {
        this.LIZ = c1226030htu;
        this.LIZIZ = c1226030htu2;
    }
}
