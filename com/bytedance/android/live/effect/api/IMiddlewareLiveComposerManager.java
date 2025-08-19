package com.bytedance.android.live.effect.api;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;

/* loaded from: classes52.dex */
public interface IMiddlewareLiveComposerManager {

    /* loaded from: classes25.dex */
    public interface CurrentStickerChangeListener {
        void beforeAdd(String str, Sticker sticker);

        void onChange(boolean z, String str, Sticker sticker);
    }

    void addCurrentSticker(String str, Sticker sticker, String str2);

    void addCurrentStickerChangeListener(CurrentStickerChangeListener currentStickerChangeListener);

    List<Sticker> getCurrentSticker(String str);

    void removeCurrentPanelSticker(String str, String str2);

    void removeCurrentSticker(String str, Sticker sticker, String str2);

    void removeCurrentStickerChangeListener(CurrentStickerChangeListener currentStickerChangeListener);
}
