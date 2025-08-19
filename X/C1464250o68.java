package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcastgame.InteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464250o68 extends LiveRecyclableWidget implements Observer<KVData> {
    public final InterfaceC1464760o6x a;
    public InterfaceC1464850o76 b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.dataCenter.removeObserver("cmd_dismiss_dialog_end", this);
        this.dataCenter.removeObserver("cmd_interact_game_startup", this);
    }

    public C1464250o68(InterfaceC1464760o6x interfaceC1464760o6x) {
        this.a = interfaceC1464760o6x;
        InteractGameService.Companion.getClass();
        C1464710o6s c1464710o6s = (C1464710o6s) InteractGameService.diComponent;
        c1464710o6s.getClass();
        this.b = c1464710o6s.LIZ.LIZIZ.get();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.dataCenter.observe("cmd_dismiss_dialog_end", this);
        this.dataCenter.observe("cmd_interact_game_startup", this);
        Object obj = this.dataCenter.get("data_room_id", (String) 0L);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        long jLongValue = ((Number) obj).longValue();
        InteractGameLocalStatusUtils.LIZJ("last_room_id", String.valueOf(LivePluginProperties.LIVE_INTERACTIVE_GAME_STATUS.LIZ().get("room_id")));
        InteractGameLocalStatusUtils.LIZJ("room_id", String.valueOf(jLongValue));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        String strLIZIZ = null;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -484116140 && key.equals("cmd_interact_game_startup")) {
            C1465310o7q.LJFF("InteractGameStartupWidget", "receive startup cmd");
            C1463530o4y c1463530o4y = (C1463530o4y) kVData.getData();
            if (c1463530o4y != null) {
                if (c1463530o4y.LIZ() == null && c1463530o4y.a != InteractID.Blinked.getValue()) {
                    C1465310o7q.LJFF("InteractGameStartupWidget", "gameExtra is null, can't start game");
                    ToastUtil.centerToast(R.string.__res_0x7f1197bf);
                    return;
                }
                Object[] objArr = new Object[6];
                objArr[0] = "interact id: ";
                objArr[1] = Integer.valueOf(c1463530o4y.a);
                objArr[2] = ", name: ";
                objArr[3] = c1463530o4y.b;
                objArr[4] = ", appid: ";
                C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
                if (c1464280o6BLIZ != null) {
                    strLIZIZ = c1464280o6BLIZ.LIZIZ();
                }
                objArr[5] = strLIZIZ;
                C1465310o7q.LJFF("InteractGameStartupWidget", objArr);
                IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class);
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                iInteractGameService.tryGetSwitchGameConfirmDialog(c1463530o4y, context, dataCenter, new ALambdaS555S0200000_30(this, c1463530o4y, 59), AFLambdaS328S0000000_30.get$arr$(246));
            }
        }
    }

    public final void Ig(C1463530o4y c1463530o4y) {
        C1464280o6B c1464280o6BLIZ;
        C1464300o6D c1464300o6DLJIILIIL;
        XplayScene xplayScene;
        boolean z;
        String strLJJI;
        String str;
        long jLJIILL;
        String strLIZIZ;
        if (Intrinsics.areEqual(c1463530o4y.p, "invite")) {
            C1464280o6B c1464280o6BLIZ2 = c1463530o4y.LIZ();
            if (c1464280o6BLIZ2 == null || (strLJJI = c1464280o6BLIZ2.LJJI()) == null) {
                strLJJI = "";
            }
            if (c1463530o4y.c.isEmpty()) {
                str = "";
            } else {
                str = c1463530o4y.c.get(0);
            }
            InterfaceC1464760o6x interfaceC1464760o6x = this.a;
            if (interfaceC1464760o6x != null) {
                C1464280o6B c1464280o6BLIZ3 = c1463530o4y.LIZ();
                if (c1464280o6BLIZ3 != null) {
                    jLJIILL = c1464280o6BLIZ3.LJIILL();
                } else {
                    jLJIILL = 0;
                }
                C1464280o6B c1464280o6BLIZ4 = c1463530o4y.LIZ();
                if (c1464280o6BLIZ4 == null || (strLIZIZ = c1464280o6BLIZ4.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                Boolean bool = Boolean.FALSE;
                interfaceC1464760o6x.LJIIIZ(jLJIILL, strLIZIZ, strLJJI, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game", c1463530o4y), TuplesKt.to("OPEN_APP_ICON_URL", str), TuplesKt.to("is_support_single_game_cast", bool), TuplesKt.to("auto_cast_game", bool), TuplesKt.to("listener", c1463530o4y.o), TuplesKt.to("launch_from", c1463530o4y.p)), false, false);
                return;
            }
            return;
        }
        if (c1463530o4y.l && (c1464280o6BLIZ = c1463530o4y.LIZ()) != null && (c1464300o6DLJIILIIL = c1464280o6BLIZ.LJIILIIL()) != null && c1464300o6DLJIILIIL.LIZIZ() != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            long roomId = DataCenterExtensionsKt.room(dataCenter).getRoomId();
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            String anchorId = DataCenterExtensionsKt.room(dataCenter2).getAnchorId();
            Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
            boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.dataCenter, false);
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && iInteractService.isTalkRoomLoaded()) {
                xplayScene = XplayScene.TalkRoom;
            } else {
                xplayScene = XplayScene.Video;
            }
            C1464310o6E c1464310o6ELIZ = C1464290o6C.LIZ(c1463530o4y);
            DataCenter dataCenter3 = this.dataCenter;
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && iInteractService2.isTalkRoomLoaded()) {
                z = true;
            } else {
                z = false;
            }
            C1465660o8P.LIZIZ.LJFF(new C1464610o6i(context, roomId, anchorId, zIsAnchor, currentUserIdStr, xplayScene, null, c1464310o6ELIZ, dataCenter3, null, null, z, 1600));
            this.dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
            return;
        }
        InterfaceC1464760o6x interfaceC1464760o6x2 = this.a;
        if (interfaceC1464760o6x2 == null) {
            return;
        }
        interfaceC1464760o6x2.LJI(c1463530o4y);
    }
}
