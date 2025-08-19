package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1651970syu;
import X.C17YI;
import X.C17ZE;
import X.C17ZG;
import X.C21068617Qb;
import X.C21085517Wo;
import X.C21085617Wp;
import X.C21086217Wv;
import X.C21108617cH;
import X.C21108717cI;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import X.InterfaceC289520BGh;
import X.InterfaceC824070WEg;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class SingleCommonVipViewModel extends AbstractC21113517d4<C17ZE, C17ZG, AbstractC21084817Wh> implements C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZG();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZE, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(19);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public static void LJJIJIL(C1651970syu c1651970syu, C17ZG c17zg) {
        Object iconOnSingleEntrance;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null) {
            return;
        }
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = entranceDataSourceLIZ.LIZJ();
        if (iAnchorCommonVipInfoLIZJ == null || (iconOnSingleEntrance = iAnchorCommonVipInfoLIZJ.getIconOnSingleEntrance()) == null) {
            iconOnSingleEntrance = (FlexModel) C21248617yr.LIZLLL(IImageModel.class);
        }
        ReadOnlyProperty readOnlyProperty = c17zg.LIZ;
        KProperty<?>[] kPropertyArr = C17ZG.LIZJ;
        InterfaceC21118517ds interfaceC21118517ds = (InterfaceC21118517ds) readOnlyProperty.getValue(c17zg, kPropertyArr[0]);
        Boolean boolValueOf = Boolean.valueOf(entranceDataSourceLIZ.LJIJI());
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(interfaceC21118517ds, boolValueOf);
        C1651970syu.LJIIIZ((InterfaceC21118517ds) c17zg.LIZIZ.getValue(c17zg, kPropertyArr[1]), iconOnSingleEntrance);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJII(C1651970syu c1651970syu, MVIState mVIState, InterfaceC289520BGh action) {
        EntranceDataSource entranceDataSourceLIZ;
        String jumpSchema;
        C17ZG state = (C17ZG) mVIState;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C21085517Wo) {
            LJJIJIL(c1651970syu, state);
        }
        if (action instanceof C17YI) {
            LJJIJIL(c1651970syu, state);
        }
        if (action instanceof C21085617Wp) {
            LJJIJIL(c1651970syu, state);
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
