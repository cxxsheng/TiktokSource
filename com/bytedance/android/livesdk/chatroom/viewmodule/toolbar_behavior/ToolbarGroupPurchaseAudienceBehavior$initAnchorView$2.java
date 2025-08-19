package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.C1295704vQ;
import X.InterfaceC1618660s7B;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public /* synthetic */ class ToolbarGroupPurchaseAudienceBehavior$initAnchorView$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ToolbarGroupPurchaseAudienceBehavior$initAnchorView$2(Object obj) {
        super(1, obj, ToolbarGroupPurchaseAudienceBehavior.class, "openGoodsDetail", "openGoodsDetail(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        String strCreateBtmSourceToken;
        String strLIZ;
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ;
        long id;
        ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior = (ToolbarGroupPurchaseAudienceBehavior) this.receiver;
        if (str == null) {
            toolbarGroupPurchaseAudienceBehavior.getClass();
            return;
        }
        Activity activityLIZ = C1295704vQ.LIZ(toolbarGroupPurchaseAudienceBehavior.a);
        InterfaceC1618660s7B liveGoodsDetailDialogFragment = null;
        if (!(activityLIZ instanceof AppCompatActivity)) {
            activityLIZ = null;
        }
        if (activityLIZ != null && (iHostLiveLocalLifeLIZJ = toolbarGroupPurchaseAudienceBehavior.LIZJ()) != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("life_req_id", toolbarGroupPurchaseAudienceBehavior.f.optString("request_id"));
            Room room = toolbarGroupPurchaseAudienceBehavior.d;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            pairArr[1] = TuplesKt.to("life_room_id", String.valueOf(id));
            strCreateBtmSourceToken = iHostLiveLocalLifeLIZJ.createBtmSourceToken(activityLIZ, "c565869.d0", MapsKt__MapsKt.mutableMapOf(pairArr));
        } else {
            strCreateBtmSourceToken = null;
        }
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ2 = toolbarGroupPurchaseAudienceBehavior.LIZJ();
        if (iHostLiveLocalLifeLIZJ2 != null) {
            String strLIZ2 = toolbarGroupPurchaseAudienceBehavior.LIZ(str, strCreateBtmSourceToken);
            DataCenter dataCenter = toolbarGroupPurchaseAudienceBehavior.b;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                strLIZ = "";
            }
            liveGoodsDetailDialogFragment = iHostLiveLocalLifeLIZJ2.getLiveGoodsDetailDialogFragment(strLIZ2, true, strLIZ);
        }
        toolbarGroupPurchaseAudienceBehavior.f6388m = liveGoodsDetailDialogFragment;
        if (liveGoodsDetailDialogFragment == null) {
            return;
        }
        liveGoodsDetailDialogFragment.show(toolbarGroupPurchaseAudienceBehavior.a, "live_goods_detail_dialog_fragment");
    }
}
