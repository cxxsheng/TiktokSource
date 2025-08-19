package com.bytedance.android.live.livepullstream.api;

import X.C04NF;
import X.C0ZP4;
import X.InterfaceC1525505rO;
import X.InterfaceC910700ZhJ;
import X.InterfaceC910710ZhK;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;

@ServiceLookup("com.bytedance.android.live.livepullstream.PullStreamService")
/* loaded from: classes16.dex */
public interface IPullStreamService extends InterfaceC910700ZhJ {
    /* synthetic */ ILivePlayerClient getLivePlayerClient(long j, Bundle bundle);

    C04NF getLivePlayerOptimizer();

    InterfaceC1525505rO getLiveStatusErrorView(Context context, C0ZP4 c0zp4);

    InterfaceC910710ZhK getStreamStrategyOptimizer();

    /* synthetic */ int loadLibrary(int i, String str, ClassLoader classLoader);

    @Override // X.InterfaceC908260ZdN
    /* synthetic */ int loadLibrary(String str);

    @Override // X.InterfaceC910700ZhJ
    /* synthetic */ boolean preCreateSurface(Context context, long j, Bundle bundle);

    @Override // X.InterfaceC910700ZhJ
    /* synthetic */ boolean prePullStream(long j, Bundle bundle);

    void tryInstallBMFPlugin();

    void tryInstallPullStreamPlugin();
}
