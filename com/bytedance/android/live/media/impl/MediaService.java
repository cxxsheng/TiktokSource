package com.bytedance.android.live.media.impl;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class MediaService implements IMediaService {
    @Override // com.bytedance.android.live.media.api.IMediaService
    public View getCloseBtnView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaAnchorResId() {
        return R.id.qm6;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaDetailMaskResId() {
        return R.id.qno;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaIntroductionResId() {
        return R.id.qn__res_0x7f0a6e94;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaMoveDownCloseResId() {
        return R.id.qnb;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaTitleResId() {
        return R.id.qoy;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public int getMediaWatchNumberResId() {
        return R.id.qnh;
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void hideMediaIntroduction(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void initMediaView(View view, RecyclableWidgetManager manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void prepareReplayWidget(View view, boolean z) {
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void setInteractionVisibility(View container, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public MediaService() {
        ServiceManager.registerService(IMediaService.class, this);
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public View createView(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
