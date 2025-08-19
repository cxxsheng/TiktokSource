package X;

import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C737900SqH implements InterfaceC737870SqE {
    public final BaseShortVideoContext LIZ;

    @Override // X.InterfaceC737870SqE
    public final String getPoiData() {
        return this.LIZ.poiData;
    }

    @Override // X.InterfaceC737870SqE
    public final EditContextModel getEditContextModel() {
        EditContextModel editContextModel = this.LIZ.getEditContextModel();
        Intrinsics.checkNotNullExpressionValue(editContextModel, "getEditContextModel(...)");
        return editContextModel;
    }

    @Override // X.InterfaceC737870SqE
    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // X.InterfaceC737870SqE
    public FeatureConfig getFeatureConfig() {
        CreationData creationData;
        BaseShortVideoContext baseShortVideoContext = this.LIZ;
        if (!(baseShortVideoContext instanceof CreationData) || (creationData = (CreationData) baseShortVideoContext) == null) {
            return null;
        }
        return creationData.getFeatureConfig();
    }

    @Override // X.InterfaceC737870SqE
    public final PublishModel getPublishModel() {
        PublishModel publishModel = this.LIZ.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // X.InterfaceC737870SqE
    public final SocialData getSocialData() {
        SocialData socialData = this.LIZ.getSocialData();
        Intrinsics.checkNotNullExpressionValue(socialData, "getSocialData(...)");
        return socialData;
    }

    @Override // X.InterfaceC737870SqE
    public final boolean LIZ() {
        BaseShortVideoContext baseShortVideoContext = this.LIZ;
        if ((baseShortVideoContext instanceof CreationData) && CreationReviewerExtKt.Z((CreationData) baseShortVideoContext)) {
            return true;
        }
        return false;
    }

    public C737900SqH(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }
}
