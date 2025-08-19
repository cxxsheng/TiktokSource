package X;

import android.content.SharedPreferences;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;

/* renamed from: X.0g5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156390g5a {
    public static float LIZ;
    public static boolean LIZIZ;

    public static float LIZ() {
        float deviceScore;
        if (LIZIZ) {
            float f = LIZ;
            if (f > 0.0f) {
                return f;
            }
        }
        ILuckyCatService iLuckyCatService = (ILuckyCatService) UgServiceMgr.get(ILuckyCatService.class);
        if (iLuckyCatService != null) {
            deviceScore = iLuckyCatService.getDeviceScore();
        } else {
            ILuckyDogContainerService iLuckyDogContainerService = (ILuckyDogContainerService) UgServiceMgr.get(ILuckyDogContainerService.class);
            if (iLuckyDogContainerService != null) {
                deviceScore = iLuckyDogContainerService.getDeviceScore();
            } else {
                deviceScore = 0.0f;
            }
        }
        if (deviceScore > 0.0f) {
            LIZ = deviceScore;
            if (!LIZIZ) {
                C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
                float f2 = LIZ;
                c1150310fvmLIZ.LJ("device_score");
                SharedPreferences.Editor editorEdit = c1150310fvmLIZ.LIZ.edit();
                editorEdit.putFloat("device_score", f2);
                editorEdit.apply();
                LIZIZ = true;
            }
        }
        if (LIZ <= 0) {
            C1150310fvm c1150310fvmLIZ2 = C1150310fvm.LIZ();
            c1150310fvmLIZ2.LJ("device_score");
            LIZ = c1150310fvmLIZ2.LIZ.getFloat("device_score", 0.0f);
        }
        return LIZ;
    }
}
