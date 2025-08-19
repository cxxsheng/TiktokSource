package Y;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1641610siC;
import X.C17AI;
import X.C17G4;
import X.C20936016pX;
import X.C210220178d;
import X.C210232178p;
import X.InterfaceC1162204Zt;
import X.InterfaceC20867216eR;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkAnchorMicDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.MultiLinkSelfAnchorMicDialog;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS39S1100000_43 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void onClick$0(ACListenerS39S1100000_43 aCListenerS39S1100000_43, View view) {
        MultiLinkAnchorMicDialog.onCreate$lambda$19((MultiLinkAnchorMicDialog) aCListenerS39S1100000_43.l1, aCListenerS39S1100000_43.s0, view);
    }

    public static final void onClick$1(ACListenerS39S1100000_43 aCListenerS39S1100000_43, View view) {
        MultiLinkSelfAnchorMicDialog.onAttachedToWindow$lambda$2(aCListenerS39S1100000_43.s0, (MultiLinkSelfAnchorMicDialog) aCListenerS39S1100000_43.l1, view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$2(ACListenerS39S1100000_43 aCListenerS39S1100000_43, View view) {
        String string;
        String idString;
        String string2;
        String battleId;
        IBattleRecord iBattleRecord;
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        IBattleRecord iBattleRecord2;
        IBattleRecord iBattleRecord3;
        IRoomBase iRoomBaseSF0;
        IBaseUser owner;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Function1<? super Boolean, Unit> function1;
        String str = aCListenerS39S1100000_43.s0;
        C210220178d c210220178d = (C210220178d) aCListenerS39S1100000_43.l1;
        C1641610siC c1641610siC = new C1641610siC(str);
        C210232178p c210232178p = c210220178d.c;
        if (c210232178p != null && (function1 = c210232178p.LJIIJ) != null) {
            function1.invoke(Boolean.TRUE);
        }
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        Context context = c210220178d.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c17ai.W7(context, c1641610siC.LIZJ(), c210220178d.y);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C17G4 c17g4 = c210220178d.f;
        String str2 = "";
        if (c17g4 == null || (room = c17g4.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        C17G4 c17g42 = c210220178d.f;
        if (c17g42 == null || (iRoomBaseSF0 = c17g42.sF0()) == null || (owner = iRoomBaseSF0.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        C210232178p c210232178p2 = c210220178d.c;
        if (c210232178p2 == null || (iBattleRecord3 = c210232178p2.LIZIZ) == null || (string2 = Long.valueOf(iBattleRecord3.getChannelId()).toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("channel_id", string2);
        C210232178p c210232178p3 = c210220178d.c;
        if (c210232178p3 == null || (iBattleRecord2 = c210232178p3.LIZIZ) == null || (battleId = iBattleRecord2.getBattleId()) == null) {
            battleId = "";
        }
        linkedHashMap.put("pk_id", battleId);
        linkedHashMap.put("btn_type", "level");
        C210232178p c210232178p4 = c210220178d.c;
        if (c210232178p4 != null && (iBattleRecord = c210232178p4.LIZIZ) != null && (battleUserInfo = iBattleRecord.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
            str2 = userId;
        }
        linkedHashMap.put("click_user_id", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_all_pk_records_choice_panel_detail_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public ACListenerS39S1100000_43(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
