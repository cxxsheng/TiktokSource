package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264131Dcu {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public C2264131Dcu(int i, String groupId, String enterFrom, String type, String isOverdue, String authorityStatus, String position, String isCoverShow, String coverShowContent, String bizLogExtra) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(isOverdue, "isOverdue");
        Intrinsics.checkNotNullParameter(authorityStatus, "authorityStatus");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(isCoverShow, "isCoverShow");
        Intrinsics.checkNotNullParameter(coverShowContent, "coverShowContent");
        Intrinsics.checkNotNullParameter(bizLogExtra, "bizLogExtra");
        this.LIZ = groupId;
        this.LIZIZ = enterFrom;
        this.LIZJ = i;
        this.LIZLLL = type;
        this.LJ = isOverdue;
        this.LJFF = authorityStatus;
        this.LJI = position;
        this.LJII = isCoverShow;
        this.LJIIIIZZ = coverShowContent;
        this.LJIIIZ = bizLogExtra;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2264131Dcu(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        String str9;
        String str10 = str7;
        String str11 = str6;
        String str12 = str5;
        String str13 = str4;
        String str14 = str3;
        int i3 = i;
        String str15 = str2;
        String str16 = (i2 & 1) != 0 ? "" : str;
        str15 = (i2 & 2) != 0 ? "" : str15;
        i3 = (i2 & 4) != 0 ? 0 : i3;
        str14 = (i2 & 8) != 0 ? "" : str14;
        str13 = (i2 & 16) != 0 ? "" : str13;
        str12 = (i2 & 32) != 0 ? "" : str12;
        if ((i2 & 64) != 0) {
            str9 = "";
        } else {
            str9 = null;
        }
        this(i3, str16, str15, str14, str13, str12, str9, (i2 & 128) != 0 ? "" : str11, (i2 & 256) != 0 ? "" : str10, (i2 & 512) == 0 ? str8 : "");
    }
}
