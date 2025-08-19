package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadBitmapException;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadImageFeatureException;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913450Zlk {
    public static void LIZJ(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static void LIZIZ(C910250Zga response, String scene) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, scene);
        map.put("status", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_feature_report", map, Room.class, C274780Aj3.class);
    }

    public static void LIZ(Throwable error, String scene) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, scene);
        map.put("status", "0");
        String message = error.getMessage();
        if (message == null) {
            message = "unknown error";
        }
        map.put("error", message);
        if (error instanceof UploadBitmapException) {
            map.put("type", "0");
            map.put("error_code", String.valueOf(((UploadBitmapException) error).getCode()));
        } else if (error instanceof UploadImageFeatureException) {
            map.put("type", ProfileManager.VERSION);
            map.put("error_code", String.valueOf(((UploadImageFeatureException) error).getCode()));
        } else {
            map.put("type", "3");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_feature_report", map, Room.class, C274780Aj3.class);
    }
}
