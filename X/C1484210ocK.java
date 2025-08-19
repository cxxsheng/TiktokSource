package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484210ocK {

    @SerializedName("share_play_info")
    public final C2339971Gbw LIZ;

    @SerializedName("share_guide_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484210ocK)) {
            return false;
        }
        C1484210ocK c1484210ocK = (C1484210ocK) obj;
        return Intrinsics.areEqual(this.LIZ, c1484210ocK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484210ocK.LIZIZ);
    }

    public final int hashCode() {
        C2339971Gbw c2339971Gbw = this.LIZ;
        int iHashCode = (c2339971Gbw == null ? 0 : c2339971Gbw.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePlayData(sharePlayInfo=");
        sb.append(this.LIZ);
        sb.append(", shareGuideText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2339971Gbw LIZ() {
        return this.LIZ;
    }

    public C1484210ocK() {
        this(null, null);
    }

    public C1484210ocK(C2339971Gbw c2339971Gbw, String str) {
        this.LIZ = c2339971Gbw;
        this.LIZIZ = str;
    }
}
