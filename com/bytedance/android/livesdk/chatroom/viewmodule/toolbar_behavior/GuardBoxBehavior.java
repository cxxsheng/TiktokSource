package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C06QZ;
import X.C078W;
import X.C0XNL;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1713006gX;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C289910BHu;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.guardbox.api.GuardBoxApi;
import com.bytedance.android.livesdk.guardbox.api.MGetRedDotResponse;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GuardBoxBehavior implements C078W {
    public final Context a;
    public View b;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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

    public static boolean LIZ() {
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        boolean z = false;
        if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE) || C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE_MORE) || (value != null && value.isHasCommerceGoods())) {
            z = true;
        }
        return !z;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        if (!LIZ()) {
            return false;
        }
        if (!LivePluginProperties.LIVE_ANCHOR_GUARD_BOX_SHOW.LIZ().booleanValue()) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(0);
            }
            LIZJ("popular_chest_icon_show");
            return true;
        }
        Observable<MGetRedDotResponse> guardBoxRedDotState = ((GuardBoxApi) LiveClient.get().getService(GuardBoxApi.class)).getGuardBoxRedDotState("popular_box");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        guardBoxRedDotState.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 641), 399), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 642), 399));
        return false;
    }

    public GuardBoxBehavior(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, GuardBoxBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(String str) {
        Room value;
        String string;
        String str2;
        InterfaceC1162204Zt<Room> room;
        String anchorId = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            anchorId = value.getAnchorId();
        }
        linkedHashMap.put("anchor_id", String.valueOf(anchorId));
        if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("whether_mark", str2);
        C2359291HGy.LIZLLL().sendLog(str, linkedHashMap, Room.class);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
    }

    public static void LIZIZ(GuardBoxBehavior guardBoxBehavior, View view) {
        String simpleName;
        guardBoxBehavior.getClass();
        if (!LIZ()) {
            ToastUtil.centerToast("暂未开放");
        } else {
            guardBoxBehavior.LIZJ("popular_chest_icon_click");
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ANCHOR_GUARD_BOX_SHOW;
            if (!pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            }
            String value = C06QZ.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String str = value;
            if (!StringUtils.isEmpty(str)) {
                C1713006gX.LIZLLL().LIZ().handle(guardBoxBehavior.a, str);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(guardBoxBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.GuardBoxBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_GuardBoxBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
