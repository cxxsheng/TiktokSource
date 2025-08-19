package X;

import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100U implements IFlowControlService {
    public final CreationData a;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMEditorInitFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    public C100U(CreationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CreationReviewerExtKt.LLLJ(this.a)) {
            FeatureConfig featureConfig = this.a.getFeatureConfig();
            if (featureConfig != null) {
                FeatureConfigUtilsKt.forceCloseEditorMusic(featureConfig);
            }
            FeatureConfig featureConfig2 = this.a.getFeatureConfig();
            if (featureConfig2 != null) {
                FeatureConfigUtilsKt.forceCloseEditorAutoCaption(featureConfig2);
            }
            FeatureConfig featureConfig3 = this.a.getFeatureConfig();
            if (featureConfig3 != null) {
                FeatureConfigUtilsKt.forceCloseEditorEffect(featureConfig3);
            }
            FeatureConfig featureConfig4 = this.a.getFeatureConfig();
            if (featureConfig4 != null) {
                FeatureConfigUtilsKt.forceCloseEditorCustomSticker(featureConfig4);
            }
            FeatureConfig featureConfig5 = this.a.getFeatureConfig();
            if (featureConfig5 != null) {
                FeatureConfigUtilsKt.forceCloseEditorStickerSetDuration(featureConfig5);
                return true;
            }
            return true;
        }
        return true;
    }
}
