package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061270dcA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final LogPbBean LJI;
    public final String LJII;
    public final InterfaceC1051350dMA LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061270dcA)) {
            return false;
        }
        C1061270dcA c1061270dcA = (C1061270dcA) obj;
        return Intrinsics.areEqual(this.LIZ, c1061270dcA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1061270dcA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1061270dcA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1061270dcA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1061270dcA.LJ) && this.LJFF == c1061270dcA.LJFF && Intrinsics.areEqual(this.LJI, c1061270dcA.LJI) && Intrinsics.areEqual(this.LJII, c1061270dcA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1061270dcA.LJIIIIZZ);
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
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJFF) * 31;
        LogPbBean logPbBean = this.LJI;
        int iHashCode6 = (iHashCode5 + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJIIIIZZ;
        return iHashCode7 + (interfaceC1051350dMA != null ? interfaceC1051350dMA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowEmojiMobParams(emojiType=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", searchKeyword=");
        sb.append(this.LIZLLL);
        sb.append(", emojiUri=");
        sb.append(this.LJ);
        sb.append(", emojiIndex=");
        sb.append(this.LJFF);
        sb.append(", logPb=");
        sb.append(this.LJI);
        sb.append(", enterFrom=");
        sb.append(this.LJII);
        sb.append(", commentTrackNode=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1061270dcA(String str, String str2, String str3, String str4, String str5, int i, LogPbBean logPbBean, String str6, InterfaceC1051350dMA interfaceC1051350dMA) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = i;
        this.LJI = logPbBean;
        this.LJII = str6;
        this.LJIIIIZZ = interfaceC1051350dMA;
    }
}
