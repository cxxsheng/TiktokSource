package com.bytedance.android.ec.store.utils.playable.impl.video;

import X.C605690NiW;
import android.content.Context;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECRemoteVideoPlayable$bindVideoViewWithPlayer$2 extends FunctionReferenceImpl implements Function0<ECVideoPlayer> {
    public ECRemoteVideoPlayable$bindVideoViewWithPlayer$2(Object obj) {
        super(0, obj, C605690NiW.class, "generatePlayer", "generatePlayer()Lcom/bytedance/android/shopping/widget/ecvideoplayer/ECVideoPlayer;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ECVideoPlayer invoke() {
        C605690NiW c605690NiW = (C605690NiW) this.receiver;
        c605690NiW.getClass();
        Context context = c605690NiW.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECVideoPlayer eCVideoPlayer = new ECVideoPlayer(context, AVScene.WINDOW_INNER_FLOW);
        eCVideoPlayer.LJIILL(c605690NiW.e);
        return eCVideoPlayer;
    }
}
