package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20405914mE {
    public static void LIZ(InterfaceC20413314nQ interfaceC20413314nQ, String msg) {
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            IMLog2.LJIIJ(IMModuleTag.CSBBox, msg, null);
        }
    }

    public static void LIZIZ(InterfaceC20413314nQ interfaceC20413314nQ, String msg, Throwable th, int i) {
        Boolean bool = null;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (th != null) {
                IMLog2.LIZLLL(IMModuleTag.CSBBox, msg, th);
            } else {
                IMLog2.LIZJ(IMModuleTag.CSBBox, msg);
            }
        }
    }
}
