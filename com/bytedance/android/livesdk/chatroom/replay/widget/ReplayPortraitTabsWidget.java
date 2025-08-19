package com.bytedance.android.livesdk.chatroom.replay.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPortraitTabsWidget extends LiveRecyclableWidget {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 184));

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40fb;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            if (FoldScreenUtils.LIZJ(newConfig) == 0) {
                contentView.setVisibility(4);
            } else {
                contentView.setVisibility(0);
            }
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        DataCenter dataCenter;
        Episode episodeLIZ;
        EpisodeBasicInfo episodeBasicInfo;
        MultiTab replaysTabs;
        List<MultiTab.TabItem> validTabs;
        Episode episodeLIZ2;
        EpisodeBasicInfo episodeBasicInfo2;
        MultiTab replaysTabs2;
        List<MultiTab.TabItem> validTabs2;
        Context context;
        Resources resources;
        enableSubWidgetManager();
        if (!LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && (context = this.context) != null && (resources = context.getResources()) != null && resources.getConfiguration() != null && FoldScreenUtils.LJFF() && VSSettingKeys.LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE.getValue().booleanValue()) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            Configuration configuration = this.context.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            if (FoldScreenUtils.LIZJ(configuration) == 0) {
                contentView.setVisibility(4);
            } else {
                contentView.setVisibility(0);
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (episodeLIZ2 = DataCenterExtensionsKt.LIZ(dataCenter2)) != null && (episodeBasicInfo2 = episodeLIZ2.episodeBasicInfo) != null && (replaysTabs2 = episodeBasicInfo2.getReplaysTabs()) != null && (validTabs2 = replaysTabs2.getValidTabs()) != null && validTabs2.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && (dataCenter = this.dataCenter) != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (episodeBasicInfo = episodeLIZ.episodeBasicInfo) != null && (replaysTabs = episodeBasicInfo.getReplaysTabs()) != null && (validTabs = replaysTabs.getValidTabs()) != null) {
            if (!(validTabs instanceof Collection) || !validTabs.isEmpty()) {
                Iterator<T> it = validTabs.iterator();
                while (it.hasNext()) {
                    if (((MultiTab.TabItem) it.next()).getTabId() == 5) {
                    }
                }
            }
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("multi_selected_tab_id", 5L);
            }
            this.subWidgetManager.load(R.id._1c__res_0x7f0ab245, (Widget) new ReplayReplayTabWidget(), false);
            return;
        }
        Widget widget = (Widget) this.a.getValue();
        if (widget != null) {
            this.subWidgetManager.load(R.id._1c__res_0x7f0ab245, widget, false);
        }
    }
}
