package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1677, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1677 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public AnonymousClass1677(String str, String str2, String str3, String awemeId, String authorId, String previousEnterFrom, String toUserId, String str4, int i) {
        String str5;
        String str6;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        str3 = (i & 4) != 0 ? "" : str3;
        awemeId = (i & 8) != 0 ? "" : awemeId;
        authorId = (i & 16) != 0 ? "" : authorId;
        if ((i & 32) != 0) {
            str5 = "";
        } else {
            str5 = "chat";
        }
        previousEnterFrom = (i & 64) != 0 ? "" : previousEnterFrom;
        toUserId = (i & 128) != 0 ? "" : toUserId;
        if ((i & 256) != 0) {
            str6 = "";
        } else {
            str6 = "click_poi_entrance";
        }
        str4 = (i & 512) != 0 ? "" : str4;
        String str7 = (i & 1024) == 0 ? "message" : "";
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(previousEnterFrom, "previousEnterFrom");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = awemeId;
        this.LJ = authorId;
        this.LJFF = str5;
        this.LJI = previousEnterFrom;
        this.LJII = toUserId;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str4;
        this.LJIIJ = str7;
    }
}
