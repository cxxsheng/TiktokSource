package com.bytedance.android.live.media.api;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.media.impl.MediaService")
/* loaded from: classes34.dex */
public interface IMediaService extends IService {
    View createView(Context context, boolean z);

    View getCloseBtnView(View view);

    int getMediaAnchorResId();

    int getMediaDetailMaskResId();

    int getMediaIntroductionResId();

    int getMediaMoveDownCloseResId();

    int getMediaTitleResId();

    int getMediaWatchNumberResId();

    void hideMediaIntroduction(View view);

    void initMediaView(View view, RecyclableWidgetManager recyclableWidgetManager);

    void prepareReplayWidget(View view, boolean z);

    void setInteractionVisibility(View view, boolean z, boolean z2);
}
