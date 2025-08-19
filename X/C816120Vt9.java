package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailVH;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816120Vt9 implements SimpleViewHolderConfig {
    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean enableLongPress() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final int getType() {
        return 38;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean needLeftModule() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean needRightModule() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean shouldShow(TypeParams typeParams) {
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        return Intrinsics.areEqual(typeParams.getEventType(), "record_inspire_detail");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        SimpleFeedRootModuleConfig simpleFeedRootModuleConfig = new SimpleFeedRootModuleConfig();
        simpleFeedRootModuleConfig.rightModuleVisible(false);
        simpleFeedRootModuleConfig.leftModuleVisible(false);
        simpleFeedRootModuleConfig.enableLongPress(true);
        simpleFeedRootModuleConfig.enablePinch(false);
        params.setSimpleConfig(simpleFeedRootModuleConfig);
        return new RecordInspireDetailVH(params);
    }
}
