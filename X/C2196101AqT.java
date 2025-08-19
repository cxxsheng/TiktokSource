package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196101AqT {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final Integer LIZLLL;
    public final Long LJ;
    public final C2197541Asn LJFF;
    public final C2197551Aso LJI;

    public C2196101AqT() {
        this(null, null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiversionDialogSongData(songId=");
        sb.append(this.LIZ);
        sb.append(", songType=");
        sb.append(this.LIZIZ);
        sb.append(", songIdList=");
        sb.append(this.LIZJ);
        sb.append(", hitStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", hitStrategyV2=");
        sb.append(this.LJ);
        sb.append(", config=");
        sb.append(this.LJFF);
        sb.append(", artistConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2196101AqT)) {
            return false;
        }
        C2196101AqT c2196101AqT = (C2196101AqT) obj;
        if (!Intrinsics.areEqual(c2196101AqT.LIZ, this.LIZ) || !Intrinsics.areEqual(c2196101AqT.LIZIZ, this.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C2196101AqT(String str, String str2, List list, Integer num, Long l, C2197541Asn c2197541Asn, C2197551Aso c2197551Aso, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        list = (i & 4) != 0 ? null : list;
        num = (i & 8) != 0 ? null : num;
        l = (i & 16) != 0 ? null : l;
        c2197541Asn = (i & 32) != 0 ? null : c2197541Asn;
        c2197551Aso = (i & 64) != 0 ? null : c2197551Aso;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = num;
        this.LJ = l;
        this.LJFF = c2197541Asn;
        this.LJI = c2197551Aso;
    }
}
