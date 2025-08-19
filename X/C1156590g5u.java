package X;

import android.content.SharedPreferences;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerService;
import com.bytedance.ug.sdk.service.UgServiceMgr;

/* renamed from: X.0g5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156590g5u {
    public static float LIZ;
    public static boolean LIZIZ;

    public static float LIZ() {
        float deviceScore;
        float f = 0.0f;
        if (LIZIZ) {
            float f2 = LIZ;
            if (f2 > 0.0f) {
                return f2;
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
                SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
                float f3 = LIZ;
                if (sharePrefHelper.LIZ != null) {
                    sharePrefHelper.LIZIZ("device_score");
                    SharedPreferences.Editor editorEdit = sharePrefHelper.LIZ.edit();
                    editorEdit.putFloat("device_score", f3);
                    editorEdit.apply();
                }
                LIZIZ = true;
            }
        }
        if (LIZ <= 0) {
            SharePrefHelper sharePrefHelper2 = SharePrefHelper.getInstance();
            if (sharePrefHelper2.LIZ != null) {
                sharePrefHelper2.LIZIZ("device_score");
                f = sharePrefHelper2.LIZ.getFloat("device_score", 0.0f);
            }
            LIZ = f;
        }
        return LIZ;
    }
}
