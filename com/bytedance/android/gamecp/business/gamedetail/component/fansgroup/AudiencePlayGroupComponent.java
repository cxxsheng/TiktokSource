package com.bytedance.android.gamecp.business.gamedetail.component.fansgroup;

import X.C19643411mX;
import X.C19664911q0;
import X.C19674411rX;
import X.C19691611uJ;
import X.C19691811uL;
import X.C19691911uM;
import X.C19692411uR;
import X.C637502Ty;
import X.C780402uV;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudiencePlayGroupComponent extends GameDetailComponent<C19691811uL> {
    public AudiencePlayGroupComponent() {
        super("fans_group");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19691811uL> pureWidget, JSONObject jSONObject) {
        GroupJoinStatus groupJoinStatus;
        if (pureWidget != null) {
            C19674411rX<S> c19674411rX = new C19674411rX<>("game_fans_group_join");
            C19691811uL c19691811uL = (C19691811uL) this.LJ;
            if (c19691811uL == null || (groupJoinStatus = c19691811uL.LJII) == null) {
                groupJoinStatus = GroupJoinStatus.JOIN_NOW;
            }
            pureWidget.bindState(c19674411rX, new C19691611uJ(groupJoinStatus));
            pureWidget.connectStore(new C19674411rX<>("game_fans_group_join"), null, AFLambdaS453S0000000_39.get$arr$(17));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<C19691911uM> listLIZ;
        C19691911uM c19691911uM;
        GroupJoinStatus groupJoinStatus;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            C780402uV c780402uV = (C780402uV) C637502Ty.LJII(C780402uV.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (c780402uV != null && (listLIZ = c780402uV.LIZ()) != null && (c19691911uM = (C19691911uM) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                String strLIZIZ = C19643411mX.LIZIZ(jSONObject);
                String strLIZLLL = c19691911uM.LIZLLL();
                String strLJFF = c19691911uM.LJFF();
                String strValueOf = String.valueOf(c19691911uM.LJII());
                Long lLJ = c19691911uM.LJ();
                String strLJI = c19691911uM.LJI();
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsKt.mutableListOf(c19691911uM.LIZIZ()));
                C19692411uR c19692411uR = GroupJoinStatus.Companion;
                Integer numLIZ = c19691911uM.LIZ();
                c19692411uR.getClass();
                GroupJoinStatus[] groupJoinStatusArrValues = GroupJoinStatus.values();
                int length = groupJoinStatusArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        groupJoinStatus = groupJoinStatusArrValues[i2];
                        int status = groupJoinStatus.getStatus();
                        if (numLIZ != null && status == numLIZ.intValue()) {
                            break;
                        }
                        i2++;
                    } else {
                        groupJoinStatus = GroupJoinStatus.JOIN_NOW;
                        break;
                    }
                }
                return new C19691811uL(strLIZIZ, strLIZLLL, strLJFF, strValueOf, lLJ, strLJI, imageModel, groupJoinStatus, c19691911uM.LIZJ());
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19691811uL> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19691811uL>, Unit> function1) {
        return new AudiencePlayGroupWidget(new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 133));
    }
}
