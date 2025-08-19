package X;

import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866040yYB {
    public static String LIZ;
    public static long LIZIZ = -1;

    public static void LIZ(String pageTag) {
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        LIZ = pageTag;
        LIZIZ = System.currentTimeMillis();
        PlatformAbility.LIZIZ.getPerfOpt().LJJIIZ(pageTag, true);
    }

    public static void LIZIZ(String pageTag) {
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        if (Intrinsics.areEqual(pageTag, LIZ)) {
            if (LIZIZ != -1) {
                LIZIZ = -1L;
            }
            LIZ = null;
            PlatformAbility.LIZIZ.getPerfOpt().LJJIIZ(pageTag, false);
        }
    }
}
