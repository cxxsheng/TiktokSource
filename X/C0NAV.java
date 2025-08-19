package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAV {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final HashMap<String, Object> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NAV)) {
            return false;
        }
        C0NAV c0nav = (C0NAV) obj;
        return Intrinsics.areEqual(this.LIZ, c0nav.LIZ) && this.LIZIZ == c0nav.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0nav.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nav.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nav.LJ) && Intrinsics.areEqual(this.LJFF, c0nav.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap<String, Object> map = this.LJFF;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallLynxCardPreloadInfo(cardSchema=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", itemID=");
        sb.append(this.LIZJ);
        sb.append(", cardUrl=");
        sb.append(this.LIZLLL);
        sb.append(", cardData=");
        sb.append(this.LJ);
        sb.append(", trackCommonData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NAV(int i, String cardSchema, String str, String cardUrl, String str2, HashMap map) {
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
        this.LIZ = cardSchema;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = cardUrl;
        this.LJ = str2;
        this.LJFF = map;
    }
}
