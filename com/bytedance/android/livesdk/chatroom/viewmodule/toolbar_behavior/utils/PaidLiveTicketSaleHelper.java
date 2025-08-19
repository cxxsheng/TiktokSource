package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils;

import X.C1459470nyQ;
import X.InterfaceC1459480nyR;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PaidLiveTicketSaleHelper {
    public static Disposable LIZ;
    public static InterfaceC1459480nyR LIZIZ;
    public static DataCenter LIZJ;
    public static final C1459470nyQ LIZLLL = C1459470nyQ.a;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() {
        /*
            com.bytedance.ies.sdk.widgets.DataCenter r2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            r4 = 0
            if (r2 == 0) goto Laa
            java.lang.String r1 = "data_paid_live_sell_ticket_owner_id"
            java.lang.String r0 = ""
            java.lang.Object r1 = r2.get(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
        Lf:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            if (r0 == 0) goto La7
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
        L17:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 1
            r6 = 0
            if (r0 != 0) goto La5
            if (r3 == 0) goto La3
            com.bytedance.android.live.base.model.user.User r0 = r3.getOwner()
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getIdString()
        L2b:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto La5
            r2 = 1
        L32:
            r0 = 4
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "live_room"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r5[r6] = r0
            if (r3 == 0) goto L45
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r3.getStreamType()
        L45:
            java.lang.String r1 = X.C0C7G.LIZ(r4)
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5[r7] = r0
            if (r2 == 0) goto La0
            java.lang.String r1 = "1"
        L55:
            java.lang.String r0 = "is_creator_anchor"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 2
            r5[r4] = r0
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r2, r0, r4)
            if (r0 == 0) goto L76
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L7b
        L76:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L7b:
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "carry_ticket_authorization_level_v2"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r5[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r5)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r1[r6] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r7] = r0
            java.lang.String r0 = "livesdk_anchor_paidcontent_icon_show"
            r2.sendLog(r0, r3, r1)
            return
        La0:
            java.lang.String r1 = "0"
            goto L55
        La3:
            r0 = r4
            goto L2b
        La5:
            r2 = 0
            goto L32
        La7:
            r3 = r4
            goto L17
        Laa:
            r1 = r4
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZIZ():void");
    }

    public static void LIZ(DataCenter dataCenter) {
        LIZJ = dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("data_live_mini_app_commerce_status", LIZLLL);
        }
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
            LIZ = null;
        }
        LIZ = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("onLiveIntroduceTicketChosen").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(dataCenter, 1092), 488), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(114), 488));
    }
}
