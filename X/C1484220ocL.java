package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484220ocL {

    @SerializedName("share_play_info")
    public final String LIZ;

    @SerializedName("share_guide_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484220ocL)) {
            return false;
        }
        C1484220ocL c1484220ocL = (C1484220ocL) obj;
        return Intrinsics.areEqual(this.LIZ, c1484220ocL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484220ocL.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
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

    public final String LIZ() {
        return this.LIZ;
    }

    public C1484220ocL() {
        this(null, null);
    }

    public C1484220ocL(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
