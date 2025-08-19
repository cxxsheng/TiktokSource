package com.bytedance.android.live.platformplayer.api;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;

@ServiceLookup("com.bytedance.android.live.platformplayer.LivePlayViewProvider")
/* loaded from: classes8.dex */
public interface ILivePlayViewProvider extends IService {
    IInteractPlayView getInteractPlayView(Context context);
}
