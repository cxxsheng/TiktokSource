package com.bytedance.android.live.platformplayer;

import X.C0QBT;
import android.content.Context;
import com.bytedance.android.live.platformplayer.api.ILivePlayViewProvider;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;

/* loaded from: classes8.dex */
public final class LivePlayViewProvider implements ILivePlayViewProvider {
    @Override // com.bytedance.android.live.platformplayer.api.ILivePlayViewProvider
    public IInteractPlayView getInteractPlayView(Context context) {
        if (context == null) {
            return null;
        }
        return new C0QBT(context, null);
    }
}
