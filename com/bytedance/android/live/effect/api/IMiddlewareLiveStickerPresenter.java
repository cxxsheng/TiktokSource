package com.bytedance.android.live.effect.api;

import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;

/* loaded from: classes52.dex */
public interface IMiddlewareLiveStickerPresenter {

    /* loaded from: classes25.dex */
    public interface SyncStickerListener {
        void onSyncStickersFailed();

        void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse);
    }

    void syncLiveStickers(String str, SyncStickerListener syncStickerListener);
}
