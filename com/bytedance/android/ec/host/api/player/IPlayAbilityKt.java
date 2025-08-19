package com.bytedance.android.ec.host.api.player;

import android.view.View;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IPlayAbilityKt {
    public static final ECVideoPlayerView getECPlayerView(IPlayAbility iPlayAbility) {
        Intrinsics.checkNotNullParameter(iPlayAbility, "<this>");
        View view = iPlayAbility.view();
        if (view instanceof ECVideoPlayerView) {
            return (ECVideoPlayerView) view;
        }
        return null;
    }
}
