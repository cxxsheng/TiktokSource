package com.bytedance.android.live.effect.sticker.presenter;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final /* synthetic */ class LiveStickerDataManager$fetchAllSticker$fetchEffectChannelListener$1$onSuccess$1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
    public LiveStickerDataManager$fetchAllSticker$fetchEffectChannelListener$1$onSuccess$1(Object obj) {
        super(1, obj, LiveStickerDataManager.class, "getEffectDownloadStatusSync", "getEffectDownloadStatusSync(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Effect p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((LiveStickerDataManager) this.receiver).LJJII().isEffectDownloaded(p0));
    }
}
