package X;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishPermissionConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEH {
    public static final boolean LIZ(CreationData creationData) {
        PagePublish pagePublish;
        FeaturePublish feature;
        FeaturePublishSettings settings;
        PublishPermissionConfig permission;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig == null || (pagePublish = featureConfig.getPagePublish()) == null || (feature = pagePublish.getFeature()) == null || (settings = feature.getSettings()) == null || (permission = settings.getPermission()) == null || !permission.getEnableOnlySocialPermission()) {
            return false;
        }
        return true;
    }
}
