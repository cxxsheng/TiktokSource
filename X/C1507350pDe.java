package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.reporter.DitoCommonReporter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507350pDe {
    public static final C1507350pDe LIZ = new C1507350pDe();

    public final void LIZLLL(String str) {
        HostServiceUtilsKt.LJJLIIIJJI().LIZIZ(str);
    }

    public final void LIZJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        HostServiceUtilsKt.LIZ().LIZ(throwable);
    }

    public final void LIZ(String str, String str2) {
        HostServiceUtilsKt.LJJLIIIJJI().LIZ(str, str2);
    }

    public final void LIZIZ(DitoCommonReporter.CheckException checkException, String str, Map map) {
        HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(checkException, str, map);
    }
}
