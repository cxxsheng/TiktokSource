package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Z8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Z8 implements InterfaceC1772706qA, C07VH {
    public final VSApplicationScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C06Z8(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.InterfaceC1772706qA
    public final IPlayerProgressService LIZ(DataCenter dataCenter) {
        return ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(dataCenter);
    }

    @Override // X.InterfaceC1772706qA
    public final void releaseService(DataCenter dataCenter) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start do PlayerBrickService release for dataCenter:");
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.w("VSPlayerServiceImpl", StringBuilderCache.release(sb));
        ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLJJJJJIL(dataCenter);
    }
}
