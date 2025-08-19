package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20284014Ih extends AbstractC20284114Ii {
    public final String LIZLLL;
    public String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final HashMap<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20284014Ih)) {
            return false;
        }
        C20284014Ih c20284014Ih = (C20284014Ih) obj;
        return Intrinsics.areEqual(this.LIZLLL, c20284014Ih.LIZLLL) && Intrinsics.areEqual(this.LJ, c20284014Ih.LJ) && Intrinsics.areEqual(this.LJFF, c20284014Ih.LJFF) && Intrinsics.areEqual(this.LJI, c20284014Ih.LJI) && Intrinsics.areEqual(this.LJII, c20284014Ih.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZLLL.hashCode() * 31;
        String str = this.LJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap<String, String> map = this.LJII;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Remote(musicKey=");
        sb.append(this.LIZLLL);
        sb.append(", proxyUrl=");
        sb.append(this.LJ);
        sb.append(", urlList=");
        sb.append(this.LJFF);
        sb.append(", urlKey=");
        sb.append(this.LJI);
        sb.append(", headers=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC20284114Ii
    public final String LIZ() {
        return this.LIZLLL;
    }

    public C20284014Ih(String musicKey, List urlList, HashMap map) {
        Intrinsics.checkNotNullParameter(musicKey, "musicKey");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        this.LIZLLL = musicKey;
        this.LJ = null;
        this.LJFF = urlList;
        this.LJI = null;
        this.LJII = map;
    }
}
