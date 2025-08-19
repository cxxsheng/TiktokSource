package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304920BqZ implements C078W, Observer<KVData> {
    public final Context a;
    public View b;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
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

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public C304920BqZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C304920BqZ.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(C304930Bqa c304930Bqa) {
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        LiveBubbleView.Builder builder = new LiveBubbleView.Builder((Activity) context);
        String str = c304930Bqa.LIZ;
        Intrinsics.checkNotNullParameter(str, "str");
        builder.LJIIJ = str;
        builder.LJFF = c304930Bqa.LIZIZ;
        LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
        liveBubbleView.setPriorityLevel(c304930Bqa.LIZJ);
        liveBubbleView.LJIIJJI(this.b, 48, true);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C304930Bqa c304930Bqa;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 651156927 && key.equals("open_platform_toolbar_show_tips") && (c304930Bqa = (C304930Bqa) kVData.getData()) != null) {
            LIZIZ(c304930Bqa);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        String string;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        View view = this.b;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Bqc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).recordSnowFlakeShown();
                }
            });
        }
        if (C1654106Sy.LIZ.getValue().booleanValue()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MIGRATE_TIP_SHOW;
            if (pluginProperty.LIZ().booleanValue()) {
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || interfaceC1162704ZyZk1.getValue() == null) {
                    C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                    View view2 = this.b;
                    if (view2 != null) {
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Bqb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str;
                                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
                                ShelfInfo value2;
                                ShelfMicroAppInfo shelfMicroAppInfo;
                                C304920BqZ c304920BqZ = this.a;
                                String string2 = c304920BqZ.a.getString(R.string.__res_0x7f11a675);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                c304920BqZ.LIZIZ(new C304930Bqa(string2, 0L, 0, 6));
                                IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
                                C1462200o2p.o.getClass();
                                C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                                if (c1462200o2pLIZ2 == null || (interfaceC1162704ZyZk12 = c1462200o2pLIZ2.Zk1()) == null || (value2 = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo = value2.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                    str = "";
                                }
                                iOpenPlatformAnchorService.reportBubbleShow(str, "entrance_change");
                            }
                        });
                    }
                }
            }
        }
        HashMap map = new HashMap();
        map.put("_param_for_special", "micro_app");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_tool_bar_mp_icon_show", map, new Object[0]);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        dataCenter.removeObserver(this);
        this.b = null;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = view;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk8);
        if (simpleDraweeView != null) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f086a73);
        }
        dataCenter.observe("open_platform_toolbar_show_tips", this);
    }

    public static void LIZ(C304920BqZ c304920BqZ, View view) {
        String string;
        InterfaceC1162204Zt<Room> room;
        Room value;
        c304920BqZ.getClass();
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).clickAnchorToolbarMiniApp();
        HashMap map = new HashMap();
        map.put("_param_for_special", "micro_app");
        String simpleName = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_tool_bar_mp_icon_click", map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c304920BqZ.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorMiniAppBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorMiniAppBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
