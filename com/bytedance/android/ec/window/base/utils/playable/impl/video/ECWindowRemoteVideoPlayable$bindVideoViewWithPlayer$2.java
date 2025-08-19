package com.bytedance.android.ec.window.base.utils.playable.impl.video;

import X.C613160NuZ;
import android.content.Context;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowRemoteVideoPlayable$bindVideoViewWithPlayer$2 extends FunctionReferenceImpl implements Function0<ECVideoPlayer> {
    public ECWindowRemoteVideoPlayable$bindVideoViewWithPlayer$2(Object obj) {
        super(0, obj, C613160NuZ.class, "generatePlayer", "generatePlayer()Lcom/bytedance/android/shopping/widget/ecvideoplayer/ECVideoPlayer;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ECVideoPlayer invoke() {
        C613160NuZ c613160NuZ = (C613160NuZ) this.receiver;
        c613160NuZ.getClass();
        Context context = c613160NuZ.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECVideoPlayer eCVideoPlayer = new ECVideoPlayer(context, AVScene.WINDOW_INNER_FLOW);
        eCVideoPlayer.LJIILL(c613160NuZ.e);
        return eCVideoPlayer;
    }
}
