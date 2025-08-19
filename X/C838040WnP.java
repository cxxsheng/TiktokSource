package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WnP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838040WnP {
    public final String LIZ;
    public final String LIZIZ = "ai_comment";
    public final String LIZJ = "click_ai_information";
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C838040WnP)) {
            return false;
        }
        C838040WnP c838040WnP = (C838040WnP) obj;
        return Intrinsics.areEqual(this.LIZ, c838040WnP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c838040WnP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c838040WnP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c838040WnP.LIZLLL) && Intrinsics.areEqual(this.LJ, c838040WnP.LJ) && Intrinsics.areEqual(this.LJFF, c838040WnP.LJFF) && Intrinsics.areEqual(this.LJI, c838040WnP.LJI) && Intrinsics.areEqual(this.LJII, c838040WnP.LJII);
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
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCloneFormatPageParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", formatId=");
        sb.append(this.LIZLLL);
        sb.append(", formatOwnerId=");
        sb.append(this.LJ);
        sb.append(", formatDigitalId=");
        sb.append(this.LJFF);
        sb.append(", imBotId=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C838040WnP(String str, String str2, String str3, String str4, String str5, Map map) {
        this.LIZ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = map;
    }
}
