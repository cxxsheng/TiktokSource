package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604610rkW extends C0PWU {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final IText LIZLLL;
    public final String LJ;
    public final TextAlignType LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604610rkW)) {
            return false;
        }
        C1604610rkW c1604610rkW = (C1604610rkW) obj;
        return this.LIZ == c1604610rkW.LIZ && this.LIZIZ == c1604610rkW.LIZIZ && this.LIZJ == c1604610rkW.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1604610rkW.LIZLLL) && Intrinsics.areEqual(this.LJ, c1604610rkW.LJ) && this.LJFF == c1604610rkW.LJFF && Intrinsics.areEqual(this.LJI, c1604610rkW.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        IText iText = this.LIZLLL;
        int iHashCode = (i2 + (iText == null ? 0 : iText.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str2 = this.LJI;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAssetDress(assetId=");
        sb.append(this.LIZ);
        sb.append(", textWidth=");
        sb.append(this.LIZIZ);
        sb.append(", textHeight=");
        sb.append(this.LIZJ);
        sb.append(", templateText=");
        sb.append(this.LIZLLL);
        sb.append(", avatarBorderDressId=");
        sb.append(this.LJ);
        sb.append(", textAlignType=");
        sb.append(this.LJFF);
        sb.append(", schema=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1604610rkW(long j, long j2, long j3, IText iText, String str, TextAlignType textAlignType, String str2) {
        Intrinsics.checkNotNullParameter(textAlignType, "textAlignType");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = iText;
        this.LJ = str;
        this.LJFF = textAlignType;
        this.LJI = str2;
    }
}
