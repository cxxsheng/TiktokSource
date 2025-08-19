package com.bytedance.android.live.platformplayer.layout;

import java.nio.ByteBuffer;

/* loaded from: classes16.dex */
public interface ILivePlayerLayoutManager {
    void LIZ();

    String getLayoutName();

    void init(ILivePlayerPosition iLivePlayerPosition);

    void onLayout(String str, LivePlayerLayoutContext livePlayerLayoutContext, String str2);

    void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext livePlayerLayoutContext, String str);

    void reset();

    boolean shouldDeal(String str, LivePlayerLayoutContext livePlayerLayoutContext);

    boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext livePlayerLayoutContext);
}
