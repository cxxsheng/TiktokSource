package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.setting.StoragePermissionUseTimonOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TCX {
    public static boolean LIZ(Context context) {
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !StoragePermissionUseTimonOpt.INSTANCE.isSdkSupport() && !CreativePermissionManager.LJFF(9, context)) {
            return false;
        }
        C2317371Fga.LJIIL.getClass();
        Boolean bool = (Boolean) new C0TCY().LIZ();
        C2317371Fga.LJIIL.getClass();
        SharePrefCacheItem<Boolean> autoSaveVideo = SharePrefCache.inst().getAutoSaveVideo();
        autoSaveVideo.getClass();
        if (!SharePrefCacheItem.LIZ().contains(autoSaveVideo.LIZIZ)) {
            return true;
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @JvmStatic
    public static boolean LIZIZ(Context context, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (LIZ(context) && C747240TCt.LIZ(model)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZJ(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (LIZ(context) && C747240TCt.LIZIZ(creationData)) {
            return true;
        }
        return false;
    }
}
