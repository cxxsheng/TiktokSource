package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552720LfH {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("fe_config")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C552720LfH)) {
            return false;
        }
        C552720LfH c552720LfH = (C552720LfH) obj;
        return this.LIZ == c552720LfH.LIZ && Intrinsics.areEqual(this.LIZIZ, c552720LfH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c552720LfH.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C552720LfH() {
        this(false, "", "");
    }

    public final boolean LIZLLL() {
        if (C1020003s3.LIZIZ(this.LIZIZ) && C1020003s3.LIZIZ(this.LIZJ)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotChannelBackgroundConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", feConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final boolean LJ(C552720LfH c552720LfH) {
        if (this == c552720LfH) {
            return true;
        }
        if (!Intrinsics.areEqual(C552720LfH.class, C552720LfH.class)) {
            return false;
        }
        Intrinsics.checkNotNull(c552720LfH, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundConfig");
        if (C1020003s3.LIZ(this.LIZIZ, c552720LfH.LIZIZ) && C1020003s3.LIZ(this.LIZJ, c552720LfH.LIZJ)) {
            return true;
        }
        return false;
    }

    public C552720LfH(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
