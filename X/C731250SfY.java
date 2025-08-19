package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.port.in.recommend.State;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731250SfY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<C731170SfQ> LIZLLL;
    public final State LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C731250SfY() {
        String str = null;
        this(str, str, str, str, str, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C731250SfY)) {
            return false;
        }
        C731250SfY c731250SfY = (C731250SfY) obj;
        return Intrinsics.areEqual(this.LIZ, c731250SfY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c731250SfY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c731250SfY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c731250SfY.LIZLLL) && this.LJ == c731250SfY.LJ && Intrinsics.areEqual(this.LJFF, c731250SfY.LJFF) && Intrinsics.areEqual(this.LJI, c731250SfY.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C731170SfQ> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        State state = this.LJ;
        int iHashCode5 = (iHashCode4 + (state == null ? 0 : state.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFrameUploadResultData(serverAlgorithmUri=");
        sb.append(this.LIZ);
        sb.append(", localAlgorithmUri=");
        sb.append(this.LIZIZ);
        sb.append(", localFeature=");
        sb.append(this.LIZJ);
        sb.append(", frameItemsList=");
        sb.append(this.LIZLLL);
        sb.append(", state=");
        sb.append(this.LJ);
        sb.append(", cloudFeature=");
        sb.append(this.LJFF);
        sb.append(", contentUnderstandingKey=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C731250SfY(String str, String str2, String str3, String str4, String str5, int i) {
        State state;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        String str10 = (i & 1) != 0 ? null : str;
        str9 = (i & 2) != 0 ? null : str9;
        str8 = (i & 4) != 0 ? null : str8;
        if ((i & 16) != 0) {
            state = State.INIT;
        } else {
            state = null;
        }
        this(str10, str9, str8, null, state, (i & 32) != 0 ? null : str7, (i & 64) != 0 ? null : str6);
    }

    public C731250SfY(String str, String str2, String str3, List<C731170SfQ> list, State state, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = state;
        this.LJFF = str4;
        this.LJI = str5;
    }

    public static C731250SfY LIZ(C731250SfY c731250SfY, String str, String str2, String str3, State state, String str4, String str5, int i) {
        List<C731170SfQ> list;
        String str6 = str5;
        String str7 = str4;
        State state2 = state;
        String str8 = str3;
        String str9 = str2;
        String str10 = str;
        if ((i & 1) != 0) {
            str10 = c731250SfY.LIZ;
        }
        if ((i & 2) != 0) {
            str9 = c731250SfY.LIZIZ;
        }
        if ((i & 4) != 0) {
            str8 = c731250SfY.LIZJ;
        }
        if ((i & 8) != 0) {
            list = c731250SfY.LIZLLL;
        } else {
            list = null;
        }
        if ((i & 16) != 0) {
            state2 = c731250SfY.LJ;
        }
        if ((i & 32) != 0) {
            str7 = c731250SfY.LJFF;
        }
        if ((i & 64) != 0) {
            str6 = c731250SfY.LJI;
        }
        return new C731250SfY(str10, str9, str8, list, state2, str7, str6);
    }
}
