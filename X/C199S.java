package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199S, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199S {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1899660zQP LIZ(String type, C199L eggData, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eggData, "eggData");
        if (Intrinsics.areEqual(type, "like")) {
            C199U c199u = new C199U();
            String str2 = eggData.LJIILIIL;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c199u.a = str2;
            String str3 = eggData.LJIILJJIL;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c199u.b = str3;
            String str4 = eggData.LJIILL;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c199u.c = str4;
            String str5 = eggData.LJ;
            Intrinsics.checkNotNullParameter(str5, "<set-?>");
            c199u.d = str5;
            c199u.e = eggData.LJIILLIIL;
            c199u.f = eggData.LJIIZILJ;
            return c199u;
        }
        if (Intrinsics.areEqual(type, UGCMonitor.EVENT_COMMENT)) {
            C199T c199t = new C199T();
            String str6 = eggData.LJIILIIL;
            Intrinsics.checkNotNullParameter(str6, "<set-?>");
            c199t.e = str6;
            String str7 = eggData.LJIILJJIL;
            Intrinsics.checkNotNullParameter(str7, "<set-?>");
            c199t.f = str7;
            String str8 = eggData.LJIILL;
            Intrinsics.checkNotNullParameter(str8, "<set-?>");
            c199t.g = str8;
            String str9 = eggData.LJI;
            Intrinsics.checkNotNullParameter(str9, "<set-?>");
            c199t.a = str9;
            String str10 = eggData.LJ;
            Intrinsics.checkNotNullParameter(str10, "<set-?>");
            c199t.c = str10;
            String str11 = eggData.LJFF;
            Intrinsics.checkNotNullParameter(str11, "<set-?>");
            c199t.d = str11;
            if (str == null) {
                str = "";
            }
            c199t.b = str;
            c199t.h = eggData.LJIILLIIL;
            c199t.i = eggData.LJIIZILJ;
            return c199t;
        }
        return null;
    }
}
