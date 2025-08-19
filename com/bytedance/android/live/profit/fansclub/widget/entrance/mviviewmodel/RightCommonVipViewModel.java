package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1651970syu;
import X.C17YI;
import X.C17ZD;
import X.C17ZF;
import X.C21068617Qb;
import X.C21085517Wo;
import X.C21085617Wp;
import X.C21086117Wu;
import X.C21086217Wv;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC289520BGh;
import X.InterfaceC824070WEg;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class RightCommonVipViewModel extends AbstractC21113517d4<C17ZD, C17ZF, AbstractC21084817Wh> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZF();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZD, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(17);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        EntranceDataSource entranceDataSourceLIZ;
        String jumpSchema;
        C17ZF state = (C17ZF) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C21085517Wo) {
            C21086117Wu.LIZ(c1651970syu, state);
        }
        if (action instanceof C17YI) {
            C21086117Wu.LIZ(c1651970syu, state);
        }
        if (action instanceof C21085617Wp) {
            C21086117Wu.LIZ(c1651970syu, state);
        }
        if ((action instanceof C21086217Wv) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = entranceDataSourceLIZ.LIZJ();
            if (iAnchorCommonVipInfoLIZJ == null || (jumpSchema = iAnchorCommonVipInfoLIZJ.getJumpSchema()) == null) {
                jumpSchema = "";
            }
            if (!StringsKt__StringsKt.isBlank(jumpSchema)) {
                ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(entranceDataSourceLIZ.getContext(), jumpSchema);
            }
        }
    }
}
