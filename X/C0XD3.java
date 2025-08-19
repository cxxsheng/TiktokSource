package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XD3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XD3 {
    public int LJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public AbstractC829770Wa4 LJFF = C829780Wa5.LIZ;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final C0XD4 LIZ() {
        C0XD4 c0xd4 = new C0XD4();
        String str = this.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c0xd4.LIZ = str;
        String str2 = this.LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c0xd4.LIZJ = str2;
        String str3 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c0xd4.LIZIZ = str3;
        String str4 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c0xd4.LIZLLL = str4;
        String str5 = this.LJ;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        c0xd4.LJ = str5;
        c0xd4.LJFF = 0;
        AbstractC829770Wa4 abstractC829770Wa4 = this.LJFF;
        Intrinsics.checkNotNullParameter(abstractC829770Wa4, "<set-?>");
        c0xd4.LJI = abstractC829770Wa4;
        c0xd4.LJII = this.LJI;
        String str6 = this.LJII;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        c0xd4.LJIIIIZZ = str6;
        String str7 = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str7, "<set-?>");
        c0xd4.LJIIIZ = str7;
        String str8 = this.LJIIIZ;
        Intrinsics.checkNotNullParameter(str8, "<set-?>");
        c0xd4.LJIIJ = str8;
        return c0xd4;
    }

    public final void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZJ = id;
    }

    public final void LIZJ(AbstractC829770Wa4 tipType) {
        Intrinsics.checkNotNullParameter(tipType, "tipType");
        this.LJFF = tipType;
    }

    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final void LJ(String str) {
        if (str == null) {
            str = "null";
        }
        this.LJIIIIZZ = str;
    }
}
