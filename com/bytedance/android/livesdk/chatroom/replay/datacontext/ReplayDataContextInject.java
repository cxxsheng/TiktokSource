package com.bytedance.android.livesdk.chatroom.replay.datacontext;

import X.AnonymousClass0701;
import X.C1627510sLS;
import X.C183P;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayDataContextInject {
    public final List<Pair<C1627510sLS, Disposable>> LIZ = new ArrayList();

    public final void LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Pair pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(108));
        C183P.LIZLLL(Integer.valueOf(dataCenter.hashCode() + 483071972), (C1627510sLS) pairLIZ.getFirst());
        Pair pairLIZ2 = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(107));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ2.getFirst();
        int iHashCode = dataCenter.hashCode();
        AnonymousClass0701.LIZIZ().LJJI();
        C183P.LIZLLL(Integer.valueOf(iHashCode - 1897823386), c1627510sLS);
        ((ArrayList) this.LIZ).add(pairLIZ);
        ((ArrayList) this.LIZ).add(pairLIZ2);
    }
}
