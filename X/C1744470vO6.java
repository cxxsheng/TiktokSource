package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744470vO6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Map<String, String> LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744470vO6)) {
            return false;
        }
        C1744470vO6 c1744470vO6 = (C1744470vO6) obj;
        return Intrinsics.areEqual(this.LIZ, c1744470vO6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1744470vO6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1744470vO6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1744470vO6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1744470vO6.LJ) && Intrinsics.areEqual(this.LJFF, c1744470vO6.LJFF) && Intrinsics.areEqual(this.LJI, c1744470vO6.LJI) && Intrinsics.areEqual(this.LJII, c1744470vO6.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePicInfo(anchorType=");
        sb.append(this.LIZ);
        sb.append(", anchorSceneName=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", extraParams=");
        sb.append(this.LJFF);
        sb.append(", md5=");
        sb.append(this.LJI);
        sb.append(", titlePrefix=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1744470vO6(String anchorType, String anchorSceneName, String iconUrl, String title, String schema, String md5, String str, Map extraParams) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(anchorSceneName, "anchorSceneName");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = anchorType;
        this.LIZIZ = anchorSceneName;
        this.LIZJ = iconUrl;
        this.LIZLLL = title;
        this.LJ = schema;
        this.LJFF = extraParams;
        this.LJI = md5;
        this.LJII = str;
    }
}
