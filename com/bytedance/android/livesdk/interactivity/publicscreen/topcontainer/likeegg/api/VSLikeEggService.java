package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.api;

import X.C07VH;
import X.C2308711FIk;
import X.InterfaceC1758406nr;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggTopViewManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideTrayManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideViewManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class VSLikeEggService implements InterfaceC1758406nr, C07VH {
    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    public boolean canShow() {
        return C2308711FIk.LIZ;
    }

    @Override // X.InterfaceC1758406nr
    public Object getLikeEggTopViewManager(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new LikeEggTopViewManager(context, dataCenter);
    }

    public IGuideViewManager initLikeEggManager(ViewGroup rootView, DataCenter dataCenter, IGuideTrayManager guideTrayManager) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(guideTrayManager, "guideTrayManager");
        return new LikeEggManager(rootView, dataCenter, guideTrayManager);
    }
}
