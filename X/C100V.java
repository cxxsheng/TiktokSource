package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100V, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100V implements IFlowControlService {
    public final CreationData a;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMStoryShootEditorInitFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    public C100V(CreationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        FeatureConfig featureConfig;
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processFlow isSingleImage ");
        sb.append(CreationReviewerExtKt.LLZZZIL(this.a));
        sb.append(" isAICreation ");
        sb.append(CreationReviewerExtKt.LLIZLLLIL(this.a));
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        if (CreationReviewerExtKt.LLLJ(this.a) && !CreationReviewerExtKt.LLIZLLLIL(this.a) && (featureConfig = this.a.getFeatureConfig()) != null) {
            FeatureConfigUtilsKt.forceCloseEditorMusic(featureConfig);
            return true;
        }
        return true;
    }
}
