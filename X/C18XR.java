package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18XR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C21342218Xh c21342218Xh) {
        if (c21342218Xh == null) {
            return false;
        }
        String strLJIIJJI = C21342318Xi.LJIIJJI(c21342218Xh);
        String strLJIILLIIL = C21342318Xi.LJIILLIIL(c21342218Xh);
        if (TextUtils.isEmpty(strLJIIJJI) || TextUtils.isEmpty(strLJIILLIIL)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(C18YD splashAd) {
        C21342218Xh c21342218Xh;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        C21342918Xo c21342918Xo = splashAd.V2;
        if (c21342918Xo != null && (c21342218Xh = c21342918Xo.LIZ) != null) {
            return C21342318Xi.LJJI(c21342218Xh, C18WR.LJII());
        }
        return false;
    }
}
