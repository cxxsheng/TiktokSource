package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543090LBo {
    public static void LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
        intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
        intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        intent.putExtra("default_camera", ProfileManager.VERSION);
        intent.putExtra("default_mode", "com.huawei.camera2.mode.photo.PhotoMode");
        intent.putExtra("camerafacing", "front");
        intent.putExtra("previous_mode", "front");
    }
}
