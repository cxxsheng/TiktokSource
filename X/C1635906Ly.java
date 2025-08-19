package X;

import android.view.View;
import android.widget.Button;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.AnchorStatusNotifyMessage;
import com.bytedance.android.livesdk.message.model.BarStyle;
import com.bytedance.android.livesdk.message.model.RealtimeSuggest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.06Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1635906Ly extends LiveRecyclableWidget {
    public Button a;
    public Button b;
    public Button c;
    public Button d;
    public Button e;
    public Button f;
    public Button g;
    public Button h;
    public Button i;
    public Button j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37b5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (Button) findViewById(R.id.cpd);
        this.b = (Button) findViewById(R.id.cpe);
        this.c = (Button) findViewById(R.id.cpf);
        this.d = (Button) findViewById(R.id.cku);
        this.e = (Button) findViewById(R.id.ckv);
        this.f = (Button) findViewById(R.id.ckw);
        this.g = (Button) findViewById(R.id.cje);
        this.h = (Button) findViewById(R.id.cjh);
        this.i = (Button) findViewById(R.id.cji);
        this.j = (Button) findViewById(R.id.duv);
        Button button = this.a;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: X.06Lv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1635606Lv.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1635606Lv viewOnClickListenerC1635606Lv, View view) {
                    viewOnClickListenerC1635606Lv.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.yQ0(3);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1635606Lv.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$1", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button2 = this.b;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new View.OnClickListener() { // from class: X.06Lw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1635706Lw.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1635706Lw viewOnClickListenerC1635706Lw, View view) {
                    viewOnClickListenerC1635706Lw.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.yQ0(2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1635706Lw.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$2", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button3 = this.c;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new View.OnClickListener() { // from class: X.06Lx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1635806Lx.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1635806Lx viewOnClickListenerC1635806Lx, View view) {
                    viewOnClickListenerC1635806Lx.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.yQ0(1);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1635806Lx.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$3", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button4 = this.d;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new View.OnClickListener() { // from class: X.06Lz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1636006Lz.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1636006Lz viewOnClickListenerC1636006Lz, View view) {
                    viewOnClickListenerC1636006Lz.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.J81(7);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1636006Lz.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$4", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button5 = this.e;
        if (button5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button5, new View.OnClickListener() { // from class: X.06M0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C06M0.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C06M0 c06m0, View view) {
                    c06m0.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.J81(5);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c06m0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$5", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button6 = this.f;
        if (button6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button6, new View.OnClickListener() { // from class: X.06M1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C06M1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C06M1 c06m1, View view) {
                    c06m1.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.J81(0);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c06m1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$6", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button7 = this.g;
        if (button7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button7, new View.OnClickListener() { // from class: X.07Xi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1920307Xi.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1920307Xi viewOnClickListenerC1920307Xi, View view) {
                    InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1;
                    InterfaceC1456140nt3 value;
                    viewOnClickListenerC1920307Xi.getClass();
                    String simpleName = null;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epXn1 = roomContextLIZLLL.Xn1()) != null && (value = interfaceC1702406epXn1.getValue()) != null) {
                        AnchorStatusNotifyMessage anchorStatusNotifyMessage = new AnchorStatusNotifyMessage();
                        anchorStatusNotifyMessage.setShowType(2);
                        C2422809Up c2422809Up = new C2422809Up();
                        c2422809Up.b = "info消息1sasasasadsadadadasdasdassasasasasasasasasasasasasasasasas";
                        c2422809Up.c = 5;
                        anchorStatusNotifyMessage.setBarMessage(c2422809Up);
                        BarStyle barStyle = new BarStyle();
                        barStyle.e = "#00E5EE";
                        anchorStatusNotifyMessage.setBarStyle(barStyle);
                        anchorStatusNotifyMessage.setSchemaUrl("sslocal://webcast_dispatch/AnchorStatusCenter/open?tab_key=anchor_script&source=advice_remind");
                        value.e60(anchorStatusNotifyMessage);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1920307Xi.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$7", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button8 = this.h;
        if (button8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button8, new View.OnClickListener() { // from class: X.07Xj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1920407Xj.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1920407Xj viewOnClickListenerC1920407Xj, View view) {
                    InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1;
                    InterfaceC1456140nt3 value;
                    viewOnClickListenerC1920407Xj.getClass();
                    String simpleName = null;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epXn1 = roomContextLIZLLL.Xn1()) != null && (value = interfaceC1702406epXn1.getValue()) != null) {
                        AnchorStatusNotifyMessage anchorStatusNotifyMessage = new AnchorStatusNotifyMessage();
                        anchorStatusNotifyMessage.setShowType(2);
                        C2422809Up c2422809Up = new C2422809Up();
                        c2422809Up.b = "哒哒哒哒哒哒打算2";
                        c2422809Up.c = 5;
                        anchorStatusNotifyMessage.setBarMessage(c2422809Up);
                        anchorStatusNotifyMessage.setSchemaUrl("sslocal://webcast_dispatch/AnchorStatusCenter/open?tab_key=anchor_script&source=advice_remind");
                        value.e60(anchorStatusNotifyMessage);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1920407Xj.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$8", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button9 = this.i;
        if (button9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button9, new View.OnClickListener() { // from class: X.07Xh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1920207Xh.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1920207Xh viewOnClickListenerC1920207Xh, View view) {
                    InterfaceC1702406ep<InterfaceC1456140nt3> interfaceC1702406epXn1;
                    InterfaceC1456140nt3 value;
                    viewOnClickListenerC1920207Xh.getClass();
                    String simpleName = null;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1702406epXn1 = roomContextLIZLLL.Xn1()) != null && (value = interfaceC1702406epXn1.getValue()) != null) {
                        AnchorStatusNotifyMessage anchorStatusNotifyMessage = new AnchorStatusNotifyMessage();
                        anchorStatusNotifyMessage.setShowType(1);
                        RealtimeSuggest realtimeSuggest = new RealtimeSuggest();
                        realtimeSuggest.c = "建议消息";
                        realtimeSuggest.e = 5;
                        realtimeSuggest.h = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("log_id", "1233444"), TuplesKt.to("test_params", "ttttttttt"));
                        anchorStatusNotifyMessage.setSuggest(realtimeSuggest);
                        anchorStatusNotifyMessage.setSchemaUrl("sslocal://webcast_dispatch/AnchorStatusCenter/open?tab_key=anchor_script&source=advice_remind");
                        value.e60(anchorStatusNotifyMessage);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1920207Xh.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$9", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        Button button10 = this.j;
        if (button10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button10, new View.OnClickListener() { // from class: X.06M2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C06M2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C06M2 c06m2, View view) {
                    c06m2.getClass();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.n = false;
                        anchorStatusViewModelLIZ.o = false;
                        anchorStatusViewModelLIZ.p = false;
                        anchorStatusViewModelLIZ.q = false;
                        anchorStatusViewModelLIZ.r = false;
                        anchorStatusViewModelLIZ.s = false;
                        anchorStatusViewModelLIZ.f5654t = false;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c06m2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.moc.MockPanelEntranceWidget$onInit$10", "com_bytedance_android_live_broadcast_mock_MockPanelEntranceWidget$onInit$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
