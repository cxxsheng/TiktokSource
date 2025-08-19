package X;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarly;
import com.ss.android.ugc.aweme.property.ToolRecordPreInitDelAudioPermissionChecker;
import com.ss.android.ugc.aweme.property.ToolRecordPreInitVeRecorder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCameraPosition;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import java.io.Serializable;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(Intent intent) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        BasicCameraPosition position;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("creation");
        if (serializableExtra instanceof Creation) {
            creation = (Creation) serializableExtra;
        } else {
            creation = null;
        }
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null && (position = basic.getPosition()) != null) {
            if (position == BasicCameraPosition.BasicCameraBack) {
                return 0;
            }
            if (position == BasicCameraPosition.BasicCameraPositionFront) {
                return 1;
            }
        }
        int intExtra = intent.getIntExtra("extra_camera_facing", -1);
        if (intExtra > -1) {
            return new C0RSG().LIZIZ(intExtra);
        }
        return new C0RSG().LIZJ(true);
    }

    public static boolean LIZIZ(Activity activity, Intent intent, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (ToolRecordPreInitVeRecorder.LIZ() <= 1 || !LIZJ(activity, intent, str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Activity activity, Intent intent, String str) {
        boolean zLJIILIIL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (((Boolean) ToolRecordPreInitDelAudioPermissionChecker.LIZ.getValue()).booleanValue()) {
            zLJIILIIL = CreativePermissionManager.LJ(41, activity);
        } else {
            zLJIILIIL = CreativePermissionManager.LJIILIIL(41, activity);
        }
        boolean booleanExtra = intent.getBooleanExtra("extra_is_pre_open_camera_skip_shoot_way", false);
        if (!zLJIILIIL) {
            return false;
        }
        RecordConfig.Companion companion = RecordConfig.Companion;
        C696880RFb.LIZ.getClass();
        if (!companion.isOpenCameraTab(C696880RFb.LIZ(intent, str)) || !EnableInitCameraEarly.LIZ()) {
            return false;
        }
        if ((!ArraysKt___ArraysKt.contains(new String[]{"direct_shoot", "single_song", "prop_page", "duet", "im_shoot", "reality", "draft_again", "flash_mob_sticker", "prop_card", "prop_reuse"}, str) && !booleanExtra) || intent.getIntExtra("retake_shoot_mode", -1) == 1) {
            return false;
        }
        return true;
    }
}
