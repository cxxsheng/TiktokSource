package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.common.SimpleFeedRootModuleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816130VtA implements SimpleViewHolderConfig {
    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean enableLongPress() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final int getType() {
        return 51;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean needLeftModule() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean needRightModule() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final boolean shouldShow(TypeParams typeParams) {
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.SimpleViewHolderConfig
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams producerParams) {
        Intrinsics.checkNotNullParameter(producerParams, "producerParams");
        SimpleFeedRootModuleConfig simpleFeedRootModuleConfig = new SimpleFeedRootModuleConfig();
        simpleFeedRootModuleConfig.rightModuleVisible(true);
        simpleFeedRootModuleConfig.leftModuleVisible(true);
        producerParams.setSimpleConfig(simpleFeedRootModuleConfig);
        return new SimpleFeedViewHolder(producerParams);
    }
}
