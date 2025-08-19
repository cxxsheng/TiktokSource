package X;

import android.hardware.Camera;
import com.GlobalProxyLancet;
import java.util.Collection;
import java.util.List;

/* renamed from: X.0w2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769450w2O {
    public static final /* synthetic */ int LIZ = 0;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(";");
    }

    public static String LIZ(Collection collection, String... strArr) {
        if (collection != null) {
            for (String str : strArr) {
                if (collection.contains(str)) {
                    return str;
                }
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(Camera.Parameters parameters, boolean z) {
        String strLIZ;
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z) {
            strLIZ = LIZ(supportedFlashModes, "torch", "on");
        } else {
            strLIZ = LIZ(supportedFlashModes, "off");
        }
        if (strLIZ != null && !strLIZ.equals(parameters.getFlashMode())) {
            parameters.setFlashMode(strLIZ);
        }
    }
}
