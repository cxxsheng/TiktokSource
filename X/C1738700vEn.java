package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738700vEn {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738700vEn)) {
            return false;
        }
        C1738700vEn c1738700vEn = (C1738700vEn) obj;
        return Intrinsics.areEqual(this.LIZ, c1738700vEn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1738700vEn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1738700vEn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1738700vEn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1738700vEn.LJ) && Intrinsics.areEqual(this.LJFF, c1738700vEn.LJFF) && Intrinsics.areEqual(this.LJI, c1738700vEn.LJI) && Intrinsics.areEqual(this.LJII, c1738700vEn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1738700vEn.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StorageScreenshotInfo(path=");
        sb.append(this.LIZ);
        sb.append(", md5=");
        sb.append(this.LIZIZ);
        sb.append(", anchorSceneName=");
        sb.append(this.LIZJ);
        sb.append(", anchorType=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(", name=");
        sb.append(this.LJFF);
        sb.append(", schema=");
        sb.append(this.LJI);
        sb.append(", extraParams=");
        sb.append(this.LJII);
        sb.append(", namePrefix=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1738700vEn(String str, String str2, String anchorSceneName, String anchorType, String icon, String name, String schema, String str3, Map extraParams) {
        Intrinsics.checkNotNullParameter(anchorSceneName, "anchorSceneName");
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = anchorSceneName;
        this.LIZLLL = anchorType;
        this.LJ = icon;
        this.LJFF = name;
        this.LJI = schema;
        this.LJII = extraParams;
        this.LJIIIIZZ = str3;
    }
}
