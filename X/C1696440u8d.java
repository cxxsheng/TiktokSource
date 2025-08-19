package X;

import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;

/* renamed from: X.0u8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696440u8d {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        SmartHARService.Companion.getClass();
        ISmartHARService iSmartHARService = C135L.LIZ;
        if (iSmartHARService.enable() && iSmartHARService.getLastStatus() == 3) {
            return true;
        }
        return false;
    }
}
