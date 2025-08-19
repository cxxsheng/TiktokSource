package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915720zqJ {
    public static boolean LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (!Intrinsics.areEqual(sessionId, C1915710zqI.LIZ)) {
            return false;
        }
        int i = C1915710zqI.LIZIZ;
        if (i != 1 && i != 2) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            HostServiceUtilsKt.LJIIIIZZ().e("GDIP", msg);
        } else {
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
        }
    }
}
