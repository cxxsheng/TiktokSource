package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686240Qp9 {
    public static final boolean LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.x2 == 15) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.x2 == 2) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(InterfaceC686230Qp8 interfaceC686230Qp8) {
        Intrinsics.checkNotNullParameter(interfaceC686230Qp8, "<this>");
        FamiliarRecordPageUtil.LIZJ.getClass();
        return Intrinsics.areEqual(FamiliarRecordPageUtil.LJIIIZ, interfaceC686230Qp8.P1());
    }

    public static final boolean LIZ(InterfaceC686230Qp8 interfaceC686230Qp8) {
        Intrinsics.checkNotNullParameter(interfaceC686230Qp8, "<this>");
        String strT8 = interfaceC686230Qp8.t8();
        if (LIZJ(interfaceC686230Qp8)) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, strT8) || Intrinsics.areEqual(FamiliarRecordPageUtil.LJIIZILJ, strT8)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJ(InterfaceC686230Qp8 interfaceC686230Qp8) {
        Intrinsics.checkNotNullParameter(interfaceC686230Qp8, "<this>");
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LJIIIIZZ, interfaceC686230Qp8.P1()) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117428), interfaceC686230Qp8.P1()) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f11742a), interfaceC686230Qp8.P1()) && !Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117429), interfaceC686230Qp8.P1())) {
            return false;
        }
        return true;
    }
}
