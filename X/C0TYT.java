package X;

import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0S1H veEditor, VEVideoEncodeSettings settings, VEWatermarkParam vEWatermarkParam) {
        int i;
        VESize watermarkVideoRes;
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(settings, "settings");
        VESize videoRes = settings.getVideoRes();
        if (videoRes == null) {
            return;
        }
        if (vEWatermarkParam != null && (watermarkVideoRes = settings.getWatermarkVideoRes()) != null && watermarkVideoRes.width > videoRes.width && watermarkVideoRes.height > videoRes.height) {
            videoRes = watermarkVideoRes;
        }
        int i2 = videoRes.width;
        if (i2 > 0 && (i = videoRes.height) > 0) {
            veEditor.LLILIL(i2, i);
        }
    }
}
