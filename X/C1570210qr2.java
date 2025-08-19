package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570210qr2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1566250qke c1566250qke, String str) {
        if (c1566250qke == null) {
            return;
        }
        C19818112Zc c19818112ZcLIZ = LIZ(c1566250qke, "othershow_fail");
        c19818112ZcLIZ.LIZLLL("turn_guide", "refer");
        c19818112ZcLIZ.LIZJ(str, "fail_reason");
        c19818112ZcLIZ.LIZJ("turn", "trigger_method");
        c19818112ZcLIZ.LJIIIZ();
    }

    public static C19818112Zc LIZ(C1566250qke c1566250qke, String label) {
        String tag = c1566250qke.LIZ;
        String creativeId = c1566250qke.LIZJ;
        String str = c1566250qke.LIZLLL;
        String str2 = c1566250qke.LJ;
        List<String> list = c1566250qke.LJFF;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C1566250qke c1566250qke2 = new C1566250qke(tag, label, creativeId, str, str2, list);
        return C1570220qr3.LIZ(c1566250qke2.LIZ, c1566250qke2.LIZIZ, c1566250qke2.LIZJ, c1566250qke2.LIZLLL, c1566250qke2.LJ, true);
    }
}
