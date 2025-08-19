package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621610sBw implements C07VH, InterfaceC1621560sBr {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1621560sBr
    public final void showLiveCommonInnerPush(LivePushInfo pushInfo) {
        Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostAction.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IHostAction) iServiceLJIIJ).showLiveCommonInnerPush(pushInfo);
    }

    @Override // X.InterfaceC1621560sBr
    public final void startLive(Context context, long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostAction.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IHostAction) iServiceLJIIJ).startLive(context, j, bundle);
    }
}
