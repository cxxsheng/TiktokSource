package com.bytedance.android.live.platformplayer.api;

import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes52.dex */
public interface ILivePlatformPlayerInnerDrawOptimizer {
    void attachInnerDraw(PagerAdapter pagerAdapter);

    void detachInnerDraw();

    void optimizePlayer(int i, boolean z, Room room);
}
