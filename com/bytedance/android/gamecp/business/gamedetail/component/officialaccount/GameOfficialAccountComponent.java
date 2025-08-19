package com.bytedance.android.gamecp.business.gamedetail.component.officialaccount;

import X.C1758960vlT;
import X.C19643411mX;
import X.C19664911q0;
import X.C19674411rX;
import X.C19680911sa;
import X.C19681011sb;
import X.C19682411sp;
import X.C637502Ty;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameOfficialAccountComponent extends GameDetailComponent<C19680911sa> {
    public GameOfficialAccountComponent() {
        super("officaial_account");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19680911sa> pureWidget, JSONObject jSONObject) {
        boolean zBooleanValue;
        Boolean bool;
        if (pureWidget != null) {
            C19674411rX<S> c19674411rX = new C19674411rX<>("game_official_follow");
            C19680911sa c19680911sa = (C19680911sa) this.LJ;
            if (c19680911sa != null && (bool = c19680911sa.LJI) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            pureWidget.bindState(c19674411rX, new C1758960vlT(zBooleanValue));
            pureWidget.connectStore(new C19674411rX<>("game_official_follow"), null, AFLambdaS453S0000000_39.get$arr$(25));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<C19681011sb> listLIZ;
        C19681011sb c19681011sb;
        String strLJII;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        C19682411sp c19682411sp = (C19682411sp) C637502Ty.LJII(C19682411sp.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (c19682411sp == null || (listLIZ = c19682411sp.LIZ()) == null || (c19681011sb = (C19681011sb) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null) {
            return null;
        }
        if (GameCpTargetUtils.isSaaS()) {
            strLJII = c19681011sb.LJIIIIZZ();
        } else {
            strLJII = c19681011sb.LJII();
        }
        return new C19680911sa(c19681011sb.LIZLLL(), c19681011sb.LJIIIZ(), C19643411mX.LIZIZ(jSONObject), strLJII, c19681011sb.LJ(), c19681011sb.LIZ(), c19681011sb.LIZJ());
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19680911sa> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19680911sa>, Unit> function1) {
        return new AudienceGameOfficialAccountWidget(new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 187));
    }
}
