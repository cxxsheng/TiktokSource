package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324990kTW {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final C1324980kTV LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1324990kTW)) {
            return false;
        }
        C1324990kTW c1324990kTW = (C1324990kTW) obj;
        return Intrinsics.areEqual(this.LIZ, c1324990kTW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1324990kTW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1324990kTW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1324990kTW.LIZLLL) && Intrinsics.areEqual(this.LJ, c1324990kTW.LJ) && Intrinsics.areEqual(this.LJFF, c1324990kTW.LJFF) && Intrinsics.areEqual(this.LJI, c1324990kTW.LJI) && Intrinsics.areEqual(this.LJII, c1324990kTW.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1324980kTV c1324980kTV = this.LJII;
        return iHashCode6 + (c1324980kTV != null ? c1324980kTV.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopyToClipboardRequest(templateId=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", musicId=");
        sb.append(this.LIZJ);
        sb.append(", musicBeginTime=");
        sb.append(this.LIZLLL);
        sb.append(", token=");
        sb.append(this.LJ);
        sb.append(", downloadUrl=");
        sb.append(this.LJFF);
        sb.append(", serverSchema=");
        sb.append(this.LJI);
        sb.append(", jumpToLvRequest=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1324990kTW(Long l, String str, String str2, Long l2, String token, String str3, String str4, C1324980kTV c1324980kTV, int i) {
        str2 = (i & 4) != 0 ? null : str2;
        l2 = (i & 8) != 0 ? null : l2;
        token = (i & 16) != 0 ? "bpea-videocut_template_new_user" : token;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        c1324980kTV = (i & 128) != 0 ? null : c1324980kTV;
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l2;
        this.LJ = token;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = c1324980kTV;
    }
}
