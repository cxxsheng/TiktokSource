package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505610JlU {

    @SerializedName("share_id")
    public final String LIZ;

    @SerializedName("anchor_title")
    public final String LIZIZ;

    @SerializedName("no_anchor_attach_apps")
    public final String LIZJ;

    @SerializedName("icon")
    public final String LIZLLL;

    @SerializedName("open_platform_key")
    public final String LJ;

    @SerializedName("effect_info")
    public final C505580JlR LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505610JlU)) {
            return false;
        }
        C505610JlU c505610JlU = (C505610JlU) obj;
        return Intrinsics.areEqual(this.LIZ, c505610JlU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505610JlU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505610JlU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c505610JlU.LIZLLL) && Intrinsics.areEqual(this.LJ, c505610JlU.LJ) && Intrinsics.areEqual(this.LJFF, c505610JlU.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C505580JlR c505580JlR = this.LJFF;
        return iHashCode5 + (c505580JlR != null ? c505580JlR.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareIdDataInfo(shareId=");
        sb.append(this.LIZ);
        sb.append(", anchorTitle=");
        sb.append(this.LIZIZ);
        sb.append(", noAnchorAttachApps=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", openPlatformKey=");
        sb.append(this.LJ);
        sb.append(", effectInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C505580JlR LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C505610JlU() {
        this(null, null, null, null, null, null);
    }

    public C505610JlU(String str, String str2, String str3, String str4, String str5, C505580JlR c505580JlR) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = c505580JlR;
    }
}
