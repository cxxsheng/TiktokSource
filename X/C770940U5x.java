package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMob;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770940U5x implements TrackParamsCondition {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{CameraShootMode.SHOOT_MODE_PHOTO.getLabel(), "text", "fast_shoot"});

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
    public final Map<String, String> getPresetEventTrackParams(TrackingContext trackingContext) {
        Map<String, String> items;
        String str;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraMob mob;
        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
        FeatureConfig featureConfig = trackingContext.getFeatureConfig();
        if (featureConfig != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (mob = feature.getMob()) != null) {
            items = mob.getItems();
        } else {
            items = null;
        }
        if (items == null || (str = items.get("is_social_camera")) == null) {
            str = "0";
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_social_camera", str));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
    public final boolean shouldAppendParams(TrackingContext trackingContext, Map<String, String> currentParams) {
        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
        Intrinsics.checkNotNullParameter(currentParams, "currentParams");
        String str = currentParams.get("from_status");
        String str2 = currentParams.get("to_status");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fromStatus = ");
        sb.append(str);
        sb.append(", toStatus = ");
        sb.append(str2);
        log.d("ChangeRecordModeCondition", StringBuilderCache.release(sb));
        List<String> list = LIZ;
        if (CollectionsKt___CollectionsKt.contains(list, str) && CollectionsKt___CollectionsKt.contains(list, str2)) {
            return true;
        }
        return false;
    }
}
