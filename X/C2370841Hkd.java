package X;

import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370841Hkd {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String text) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @JvmStatic
    public static final void LIZJ(String text, Throwable throwable) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InterfaceC2371021Hkv interfaceC2371021Hkv = C2370781HkX.LJIJI.LIZIZ;
        if (interfaceC2371021Hkv != null) {
            interfaceC2371021Hkv.loge("safemode", text, throwable, 1);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String text) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC2371021Hkv interfaceC2371021Hkv = C2370781HkX.LJIJI.LIZIZ;
        if (interfaceC2371021Hkv != null) {
            String str = String.format("%s %s", Arrays.copyOf(new Object[]{tag, text}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            interfaceC2371021Hkv.loge("safemode", str, 1);
        }
    }

    @JvmStatic
    public static final void LJ(String tag, String text) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC2371021Hkv interfaceC2371021Hkv = C2370781HkX.LJIJI.LIZIZ;
        if (interfaceC2371021Hkv != null) {
            String str = String.format("%s %s", Arrays.copyOf(new Object[]{tag, text}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            interfaceC2371021Hkv.logi("safemode", str, 1);
        }
    }
}
