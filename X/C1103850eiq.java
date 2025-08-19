package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103850eiq {
    public static Keva LIZ() {
        return Keva.getRepo("ies_im_core");
    }

    public static String LIZIZ() {
        String string = LIZ().getString("token", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
