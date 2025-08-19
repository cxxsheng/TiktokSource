package com.bytedance.android.livesdk.chatroom.vs_base.base.service.out;

import X.C07VH;
import X.C1704406f9;
import X.C1739306km;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162304Zu;
import X.InterfaceC1725006iT;
import X.InterfaceC1725306iW;
import X.InterfaceC1753406n3;
import X.InterfaceC1753706n6;
import X.InterfaceC282530AvY;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayExternalBaseDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class ReplayExternalCommonService implements C07VH, InterfaceC1753706n6 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(238));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1753706n6
    public final InterfaceC1753406n3 LIZIZ() {
        InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
        if (interfaceC1725306iWLIZ != null) {
            return interfaceC1725306iWLIZ.LIZIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseCommonService
    public final IReplayExternalBaseDataContext replayBaseDataContext(DataCenter dataCenter) {
        return LJFF(dataCenter);
    }

    @Override // X.InterfaceC1753706n6
    public final boolean LIZJ(DataCenter dataCenter) {
        if (dataCenter != null) {
            ReplayDataContext.Q.getClass();
            if (C1704406f9.LIZIZ(dataCenter) != null) {
                return true;
            }
            return false;
        }
        ReplayDataContext.Q.getClass();
        if (C1704406f9.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1753706n6
    public final ReplayDataContext LJFF(DataCenter dataCenter) {
        if (dataCenter == null) {
            ReplayDataContext.Q.getClass();
            return C1704406f9.LIZ();
        }
        ReplayDataContext.Q.getClass();
        return C1704406f9.LIZIZ(dataCenter);
    }

    @Override // X.InterfaceC1753706n6
    public final InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> LIZLLL(DataCenter dataCenter) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.B.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[29])) != null) {
            return (InterfaceC1144304Sw) interfaceC1162304Zu.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1753706n6
    public final InterfaceC282530AvY LIZ(long j, Bundle bundle) {
        InterfaceC1725006iT interfaceC1725006iT = (InterfaceC1725006iT) this.a.getValue();
        if (interfaceC1725006iT != null) {
            return interfaceC1725006iT.LIZ(j, bundle);
        }
        return null;
    }
}
