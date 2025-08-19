package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.PaidLiveApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidProductData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0nzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460080nzP implements C078W, InterfaceC1459480nyR {
    public static final /* synthetic */ int j = 0;
    public final Context a;
    public final boolean b;
    public final String c;
    public DataCenter d;
    public Room e;
    public boolean f;
    public CompositeDisposable g;
    public final String h;
    public final String i;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final String LIZJ() {
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        PaidProductData paidProductData;
        PaidProductData.ToolBar toolBar;
        String str;
        Room room = this.e;
        if (room != null && (paidLiveData = room.paidLiveData) != null && paidLiveData.getPaidProductData() != null) {
            Room room2 = this.e;
            if (room2 == null || (paidLiveData2 = room2.paidLiveData) == null || (paidProductData = paidLiveData2.getPaidProductData()) == null || (toolBar = paidProductData.toolBar) == null || (str = toolBar.sixJumpUrl) == null) {
                return "";
            }
            return str;
        }
        String strLIZLLL = C1440340nTZ.LIZ.getValue().LIZLLL();
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    public final String LIZLLL() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.t6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[195])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final void LJII() {
        List<Integer> value;
        String str;
        InterfaceC1162204Zt<List<Integer>> interfaceC1162204ZtAl1;
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            C07P7 c07p7LIZJ = C07NN.LIZLLL(dataCenter).LIZJ();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2);
            LiveMode streamType = null;
            if (roomContextLIZLLL != null && (interfaceC1162204ZtAl1 = roomContextLIZLLL.al1()) != null) {
                value = interfaceC1162204ZtAl1.getValue();
            } else {
                value = null;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(LIZJ()).buildUpon().appendQueryParameter("enter_from_merge", "room_bottom").appendQueryParameter("list_type", "live").appendQueryParameter("paid_live_create_rights", c07p7LIZJ.LJIIZILJ(value)).appendQueryParameter("replay_right", LIZLLL());
            Room room = this.e;
            if (room != null) {
                streamType = room.getStreamType();
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("live_type", C0C7G.LIZ(streamType));
            if (C633300Olx.LIZ.getValue().booleanValue()) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("ticket_explain_manage_version", str);
            if (!TextUtils.isEmpty((CharSequence) dataCenter.get("data_paid_live_sell_ticket_id", ""))) {
                builderAppendQueryParameter3.appendQueryParameter("ticket_id", (String) dataCenter.get("data_paid_live_sell_ticket_id", ""));
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.a, builderAppendQueryParameter3.toString());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openFromToolbar: ");
            sb.append(builderAppendQueryParameter3);
            ALogger.i("ToolbarPaidLiveTicketAnchorBehavior", StringBuilderCache.release(sb));
        }
    }

    public final void LJI() {
        List<Integer> value;
        String strLJ;
        PaidLiveData paidLiveData;
        Room room;
        PaidLiveData paidLiveData2;
        PaidProductData paidProductData;
        PaidProductData.ToolBar toolBar;
        String str;
        InterfaceC1162204Zt<List<Integer>> interfaceC1162204ZtAl1;
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            C07P7 c07p7LIZJ = C07NN.LIZLLL(dataCenter).LIZJ();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2);
            LiveMode streamType = null;
            if (roomContextLIZLLL != null && (interfaceC1162204ZtAl1 = roomContextLIZLLL.al1()) != null) {
                value = interfaceC1162204ZtAl1.getValue();
            } else {
                value = null;
            }
            String strLJIIZILJ = c07p7LIZJ.LJIIZILJ(value);
            C633300Olx c633300Olx = C633300Olx.LIZ;
            if (c633300Olx.getValue().booleanValue()) {
                strLJ = LIZJ();
            } else {
                Room room2 = this.e;
                if (room2 == null || (paidLiveData = room2.paidLiveData) == null || paidLiveData.getPaidProductData() == null ? (strLJ = C1440340nTZ.LIZ.getValue().LJ()) == null : !((room = this.e) != null && (paidLiveData2 = room.paidLiveData) != null && (paidProductData = paidLiveData2.getPaidProductData()) != null && (toolBar = paidProductData.toolBar) != null && (strLJ = toolBar.sixJumpUrl) != null)) {
                    strLJ = "";
                }
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(strLJ).buildUpon().appendQueryParameter("enter_from_merge", "room_more").appendQueryParameter("enter_method", "more_page").appendQueryParameter("list_type", "live").appendQueryParameter("paid_live_create_rights", strLJIIZILJ).appendQueryParameter("replay_right", LIZLLL());
            Room room3 = this.e;
            if (room3 != null) {
                streamType = room3.getStreamType();
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("live_type", C0C7G.LIZ(streamType));
            if (c633300Olx.getValue().booleanValue()) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("ticket_explain_manage_version", str);
            if (!TextUtils.isEmpty((CharSequence) dataCenter.get("data_paid_live_sell_ticket_id", ""))) {
                builderAppendQueryParameter3.appendQueryParameter("ticket_id", (String) dataCenter.get("data_paid_live_sell_ticket_id", ""));
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.a, builderAppendQueryParameter3.toString());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openFromMoreDialog: ");
            sb.append(builderAppendQueryParameter3);
            ALogger.i("ToolbarPaidLiveTicketAnchorBehavior", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1460080nzP.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_paid_live_sell_ticket_id", "");
        }
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_paid_live_sell_ticket_owner_id", "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fq(X.C1888507Lc r9) {
        /*
            r8 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r8.d
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZ(r0)
            boolean r0 = r8.b
            if (r0 != 0) goto Lb9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            r4 = 0
            if (r2 == 0) goto Lb6
            java.lang.String r1 = "data_paid_live_sell_ticket_owner_id"
            java.lang.String r0 = ""
            java.lang.Object r1 = r2.get(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
        L18:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            if (r0 == 0) goto Lb3
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
        L20:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 1
            r6 = 0
            if (r0 != 0) goto Lb1
            if (r3 == 0) goto Laf
            com.bytedance.android.live.base.model.user.User r0 = r3.getOwner()
            if (r0 == 0) goto Laf
            java.lang.String r0 = r0.getIdString()
        L34:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto Lb1
            r2 = 1
        L3b:
            r0 = 4
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "live_room"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r5[r6] = r0
            if (r3 == 0) goto L4e
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r3.getStreamType()
        L4e:
            java.lang.String r1 = X.C0C7G.LIZ(r4)
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5[r7] = r0
            if (r2 == 0) goto Lac
            java.lang.String r1 = "1"
        L5e:
            java.lang.String r0 = "is_creator_anchor"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 2
            r5[r4] = r0
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZJ
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r2, r0, r4)
            if (r0 == 0) goto L7f
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L84
        L7f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L84:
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
            java.lang.String r0 = "livesdk_paidlive_carry_ticket_sale_bottom_icon_show"
            r2.sendLog(r0, r3, r1)
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZIZ()
            return
        Lac:
            java.lang.String r1 = "0"
            goto L5e
        Laf:
            r0 = r4
            goto L34
        Lb1:
            r2 = 0
            goto L3b
        Lb3:
            r3 = r4
            goto L20
        Lb6:
            r1 = r4
            goto L18
        Lb9:
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1460080nzP.Fq(X.07Lc):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r9) {
        /*
            r8 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.d
            r3 = 0
            if (r2 == 0) goto La1
            java.lang.String r1 = "data_paid_live_sell_ticket_owner_id"
            java.lang.String r0 = ""
            java.lang.Object r1 = r2.get(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
        Lf:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 1
            r6 = 0
            if (r0 != 0) goto L9f
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.e
            if (r0 == 0) goto L9d
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.getIdString()
        L25:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L9f
            r2 = 1
        L2c:
            r0 = 4
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "live_room"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r5[r6] = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.e
            if (r0 == 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r3 = r0.getStreamType()
        L41:
            java.lang.String r1 = X.C0C7G.LIZ(r3)
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5[r7] = r0
            if (r2 == 0) goto L9a
            java.lang.String r1 = "1"
        L51:
            java.lang.String r0 = "is_creator_anchor"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 2
            r5[r4] = r0
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.d
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r2, r0, r4)
            if (r0 == 0) goto L72
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L77
        L72:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L77:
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
            r2.sendLog(r9, r3, r1)
            return
        L9a:
            java.lang.String r1 = "0"
            goto L51
        L9d:
            r0 = r3
            goto L25
        L9f:
            r2 = 0
            goto L2c
        La1:
            r1 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1460080nzP.LJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r9) {
        /*
            r8 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.d
            r3 = 0
            if (r2 == 0) goto Lad
            java.lang.String r1 = "data_paid_live_sell_ticket_owner_id"
            java.lang.String r0 = ""
            java.lang.Object r1 = r2.get(r1, r0)
            java.lang.String r1 = (java.lang.String) r1
        Lf:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 1
            r6 = 0
            if (r0 != 0) goto Lab
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.e
            if (r0 == 0) goto La8
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getIdString()
        L25:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto Lab
            r2 = 1
        L2c:
            r0 = 5
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            java.lang.String r0 = "click_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r9)
            r5[r6] = r0
            java.lang.String r1 = "enter_from_merge"
            java.lang.String r0 = "live_room"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r5[r7] = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.e
            if (r0 == 0) goto L49
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r3 = r0.getStreamType()
        L49:
            java.lang.String r1 = X.C0C7G.LIZ(r3)
            java.lang.String r0 = "live_type"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 2
            r5[r4] = r0
            if (r2 == 0) goto La5
            java.lang.String r1 = "1"
        L5a:
            java.lang.String r0 = "is_creator_anchor"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r5[r0] = r1
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.d
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r2, r0, r4)
            if (r0 == 0) goto L7b
            X.04Zt r0 = r0.al1()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L80
        L7b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L80:
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "carry_ticket_authorization_level_v2"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r5[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r5)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r1[r6] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r7] = r0
            java.lang.String r0 = "livesdk_paidlive_carry_ticket_sale_pop_click"
            r2.sendLog(r0, r3, r1)
            return
        La5:
            java.lang.String r1 = "0"
            goto L5a
        La8:
            r0 = r3
            goto L25
        Lab:
            r2 = 0
            goto L2c
        Lad:
            r1 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1460080nzP.LJFF(java.lang.String):void");
    }

    public C1460080nzP(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = "ToolbarPaidLiveTicketAnchorBehavior";
        this.h = "onEntProductionPagePopupStateChange";
        this.i = "onEntProductionPageClose";
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (this.f) {
            return;
        }
        this.f = true;
        this.d = dataCenter;
        this.g = new CompositeDisposable();
        this.e = (Room) dataCenter.get("data_room", (String) null);
        if (PaidLiveTicketSaleHelper.LIZIZ == null) {
            PaidLiveTicketSaleHelper.LIZIZ = this;
        }
        if (this.b) {
            LJ("livesdk_paidlive_carry_ticket_sale_more_icon_show");
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CompositeDisposable compositeDisposable = this.g;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.g = null;
        this.f = false;
        if (NewCommonSlotOpt.LIZIZ()) {
            dataCenter.removeObserver(PaidLiveTicketSaleHelper.LIZLLL);
            Disposable disposable = PaidLiveTicketSaleHelper.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            PaidLiveTicketSaleHelper.LIZ = null;
            PaidLiveTicketSaleHelper.LIZIZ = null;
            PaidLiveTicketSaleHelper.LIZJ = null;
        }
    }

    @Override // X.InterfaceC1459480nyR
    public final void LIZ(int i, Long l) throws NumberFormatException {
        long jLongValue;
        long j2;
        String str;
        Ref.LongRef longRef = new Ref.LongRef();
        long id = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        longRef.element = jLongValue;
        Room room = this.e;
        if (room != null && room.getId() > 0) {
            if (i == 0 && l == null) {
                DataCenter dataCenter = this.d;
                if (dataCenter != null && (str = (String) dataCenter.get("data_paid_live_sell_ticket_id", "0")) != null) {
                    j2 = Long.parseLong(str);
                } else {
                    j2 = 0;
                }
                longRef.element = j2;
            }
            if (longRef.element <= 0) {
                return;
            }
            C1713006gX.LIZLLL().getClass();
            PaidLiveApi paidLiveApi = (PaidLiveApi) LiveClient.get().getService(PaidLiveApi.class);
            Room room2 = this.e;
            if (room2 != null) {
                id = room2.getId();
            }
            Observable<C941030aUE<TicketData>> observableBindTicket = paidLiveApi.bindTicket(id, longRef.element, i);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableBindTicket.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS80S0201000_30(i, this, longRef, 9), 485), new AConsumerS117S0100000_30((Function1) AFLambdaS369S0000000_15.get$arr$(124), 485));
            CompositeDisposable compositeDisposable = this.g;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.C1460080nzP r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1460080nzP.LIZIZ(X.0nzP, android.view.View):void");
    }
}
