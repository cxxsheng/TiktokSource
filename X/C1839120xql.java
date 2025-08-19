package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839120xql {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C1839120xql(String conversationId, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        str5 = (i & 128) != 0 ? null : str5;
        str6 = (i & 256) != 0 ? null : str6;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = z;
        this.LJFF = false;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
    }
}
