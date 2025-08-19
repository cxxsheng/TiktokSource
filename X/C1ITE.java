package X;

import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.LiveCloudGameCloseReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ITE, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITE implements ILiveCloudGameStatusListener {
    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener
    public final void onGameHide() {
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener
    public final void onGameOpenSuc() {
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener
    public final void onGameShow() {
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener
    public final void onGameClose(LiveCloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        throw null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.ILiveCloudGameStatusListener
    public final void onGameOpenFail(LiveCloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        throw null;
    }
}
