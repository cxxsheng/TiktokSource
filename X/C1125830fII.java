package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125830fII {

    @SerializedName("capsule_begin_bg_icon")
    public final C1125770fIC LIZ;

    @SerializedName("capsule_end_bg_icon")
    public final C1125770fIC LIZIZ;

    @SerializedName("capsule_title")
    public final C1125840fIJ LIZJ;

    @SerializedName("capsule_end_title")
    public final C1125840fIJ LIZLLL;

    @SerializedName("capsule_main_icon")
    public final C1125770fIC LJ;

    @SerializedName("capsule_sub_main_icon")
    public final C1125770fIC LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125830fII)) {
            return false;
        }
        C1125830fII c1125830fII = (C1125830fII) obj;
        return Intrinsics.areEqual(this.LIZ, c1125830fII.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1125830fII.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125830fII.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1125830fII.LIZLLL) && Intrinsics.areEqual(this.LJ, c1125830fII.LJ) && Intrinsics.areEqual(this.LJFF, c1125830fII.LJFF);
    }

    public final int hashCode() {
        C1125770fIC c1125770fIC = this.LIZ;
        int iHashCode = (c1125770fIC == null ? 0 : c1125770fIC.hashCode()) * 31;
        C1125770fIC c1125770fIC2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1125770fIC2 == null ? 0 : c1125770fIC2.hashCode())) * 31;
        C1125840fIJ c1125840fIJ = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1125840fIJ == null ? 0 : c1125840fIJ.hashCode())) * 31;
        C1125840fIJ c1125840fIJ2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1125840fIJ2 == null ? 0 : c1125840fIJ2.hashCode())) * 31;
        C1125770fIC c1125770fIC3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1125770fIC3 == null ? 0 : c1125770fIC3.hashCode())) * 31;
        C1125770fIC c1125770fIC4 = this.LJFF;
        return iHashCode5 + (c1125770fIC4 != null ? c1125770fIC4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskCapsule(capsuleBgIcon=");
        sb.append(this.LIZ);
        sb.append(", capsuleEndIcon=");
        sb.append(this.LIZIZ);
        sb.append(", capsuleTitle=");
        sb.append(this.LIZJ);
        sb.append(", capsuleEndTitle=");
        sb.append(this.LIZLLL);
        sb.append(", capsuleMainIcon=");
        sb.append(this.LJ);
        sb.append(", capsuleSubMainIcon=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1125770fIC LIZ() {
        return this.LIZ;
    }

    public final C1125770fIC LIZIZ() {
        return this.LIZIZ;
    }

    public final C1125840fIJ LIZJ() {
        return this.LIZLLL;
    }

    public final C1125770fIC LIZLLL() {
        return this.LJ;
    }

    public final C1125770fIC LJ() {
        return this.LJFF;
    }

    public final C1125840fIJ LJFF() {
        return this.LIZJ;
    }

    public C1125830fII() {
        this(null, null, null, null, null, null);
    }

    public C1125830fII(C1125770fIC c1125770fIC, C1125770fIC c1125770fIC2, C1125840fIJ c1125840fIJ, C1125840fIJ c1125840fIJ2, C1125770fIC c1125770fIC3, C1125770fIC c1125770fIC4) {
        this.LIZ = c1125770fIC;
        this.LIZIZ = c1125770fIC2;
        this.LIZJ = c1125840fIJ;
        this.LIZLLL = c1125840fIJ2;
        this.LJ = c1125770fIC3;
        this.LJFF = c1125770fIC4;
    }
}
