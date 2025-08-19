package com.bytedance.android.live.revenue.service.link;

import X.C03HK;
import X.InterfaceC21036817Dv;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.platformplayer.layout.LivePlayerEvent;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedRevenueContextImpl implements InterfaceC21036817Dv {
    public final IFeedRevenueContext LIZ;
    public final MediatorLiveData LIZIZ;

    @Override // X.InterfaceC21036817Dv
    public final MediatorLiveData getPlayerEvent() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21036817Dv
    public final boolean getInnerMovePlayer() {
        return this.LIZ.getInnerMovePlayer();
    }

    public FeedRevenueContextImpl(IFeedRevenueContext base) {
        MediatorLiveData mediatorLiveData;
        Intrinsics.checkNotNullParameter(base, "base");
        this.LIZ = base;
        LiveData<LivePlayerEvent> playerEvent = base.getPlayerEvent();
        if (playerEvent != null) {
            mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.addSource(playerEvent, new C03HK(new ALambdaS927S0100000_43(mediatorLiveData, 267)));
        } else {
            mediatorLiveData = null;
        }
        this.LIZIZ = mediatorLiveData;
    }
}
