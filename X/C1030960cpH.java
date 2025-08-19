package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.favorites.model.CompassInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030960cpH {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("medium")
    public final C1031040cpP LIZIZ;

    @SerializedName("compass")
    public final CompassInfo LIZJ;

    @SerializedName("format")
    public final C03U1 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030960cpH)) {
            return false;
        }
        C1030960cpH c1030960cpH = (C1030960cpH) obj;
        return this.LIZ == c1030960cpH.LIZ && Intrinsics.areEqual(this.LIZIZ, c1030960cpH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030960cpH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030960cpH.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1031040cpP c1031040cpP = this.LIZIZ;
        int iHashCode = (i + (c1031040cpP == null ? 0 : c1031040cpP.hashCode())) * 31;
        CompassInfo compassInfo = this.LIZJ;
        int iHashCode2 = (iHashCode + (compassInfo == null ? 0 : compassInfo.hashCode())) * 31;
        C03U1 c03u1 = this.LIZLLL;
        return iHashCode2 + (c03u1 != null ? c03u1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvideoCollectionStruct(type=");
        sb.append(this.LIZ);
        sb.append(", medium=");
        sb.append(this.LIZIZ);
        sb.append(", compass=");
        sb.append(this.LIZJ);
        sb.append(", format=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CompassInfo LIZ() {
        return this.LIZJ;
    }

    public final C1031040cpP LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1030960cpH() {
        this(-1, null, null, null);
    }

    public C1030960cpH(int i, C1031040cpP c1031040cpP, CompassInfo compassInfo, C03U1 c03u1) {
        this.LIZ = i;
        this.LIZIZ = c1031040cpP;
        this.LIZJ = compassInfo;
        this.LIZLLL = c03u1;
    }
}
