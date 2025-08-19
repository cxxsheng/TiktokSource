package X;

import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921130zz2 {
    public static final boolean LIZ(PublishPageParams publishPageParams) {
        PagePublish pagePublish;
        Intrinsics.checkNotNullParameter(publishPageParams, "<this>");
        FeatureConfig featureConfig = publishPageParams.a.getFeatureConfig();
        if (featureConfig != null && (pagePublish = featureConfig.getPagePublish()) != null && pagePublish.getComponentLoadMode() == ComponentLoadMode.INCREASE) {
            return true;
        }
        return false;
    }
}
