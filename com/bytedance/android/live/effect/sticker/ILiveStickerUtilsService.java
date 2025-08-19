package com.bytedance.android.live.effect.sticker;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* loaded from: classes25.dex */
public interface ILiveStickerUtilsService extends IService {
    Sticker convertStickerBean(Effect effect);
}
