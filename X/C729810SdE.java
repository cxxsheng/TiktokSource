package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729810SdE {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C729810SdE)) {
            return false;
        }
        C729810SdE c729810SdE = (C729810SdE) obj;
        return Intrinsics.areEqual(this.LIZ, c729810SdE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c729810SdE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c729810SdE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c729810SdE.LIZLLL) && Intrinsics.areEqual(this.LJ, c729810SdE.LJ) && Intrinsics.areEqual(this.LJFF, c729810SdE.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCreationInfo(creationId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", autoASR=");
        sb.append(this.LIZJ);
        sb.append(", customVideoURI=");
        sb.append(this.LIZLLL);
        sb.append(", defaultVideoURI=");
        sb.append(this.LJ);
        sb.append(", isImageAlbumStyle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C729810SdE(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = 0;
    }
}
