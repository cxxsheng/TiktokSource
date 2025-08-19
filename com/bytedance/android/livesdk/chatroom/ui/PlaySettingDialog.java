package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C0XNL;
import X.C1295704vQ;
import X.C1416405Zn;
import X.C1416905Zs;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PlaySettingDialog extends CommonStandardBottomDialog {
    public boolean enableAnchorRelation;
    public String requestPage;
    public UserSettingRepo userSettingRepo;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a67;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        UserSettingRepo userSettingRepo = this.userSettingRepo;
        if (userSettingRepo != null) {
            userSettingRepo.LIZ.clear();
        }
    }

    private final void initAccessibility() {
        View viewFindViewById = findViewById(R.id.rjr);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: X.04em
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1192504em.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1192504em viewOnClickListenerC1192504em, View view) {
                    String simpleName;
                    viewOnClickListenerC1192504em.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1192504em.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.PlaySettingDialog$initAccessibility$1", "com_bytedance_android_livesdk_chatroom_ui_PlaySettingDialog$initAccessibility$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        addContentDescription(R.id.ake);
    }

    private final void initAnchorRelationShipSetting() {
        if (!this.enableAnchorRelation) {
            return;
        }
        Long lLIZ = LivePluginProperties.LIVE_CAN_ANCHOR_SEE_MY_INFO_HISTORY.LIZ();
        Intrinsics.checkNotNull(lLIZ);
        updateAnchorRelation(lLIZ.longValue());
    }

    private final String getAllowReceiveGiftText() {
        View viewFindViewById = findViewById(R.id.akf);
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            return getText(R.string.__res_0x7f118e6a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getText(R.string.__res_0x7f118e67));
        sb.append(getText(R.string.__res_0x7f118e6b));
        return StringBuilderCache.release(sb);
    }

    private final void handleRealNameVerify() {
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "safety");
        ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).handleRealNameConflictWithoutDialog(activityLIZ, 111, null, bundle);
    }

    private final void initReceiveGiftSwitchSetting() {
        UserSettingRepo userSettingRepo;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomAuthStatus roomAuthStatus;
        View viewFindViewById = findViewById(R.id.ake);
        if (!C1416905Zs.LIZ.getValue().booleanValue() || ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && !roomAuthStatus.enableGift)) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (this.enableAnchorRelation && (userSettingRepo = this.userSettingRepo) != null) {
                userSettingRepo.LIZIZ(new ALambdaS886S0100000_2(this, 85), AFLambdaS354S0000000_2.get$arr$(49));
                return;
            }
            return;
        }
        if (!this.enableAnchorRelation) {
            this.userSettingRepo = new UserSettingRepo();
        }
        updateUserGiftUI(0L);
        UserSettingRepo userSettingRepo2 = this.userSettingRepo;
        if (userSettingRepo2 != null) {
            userSettingRepo2.LIZIZ(new ALambdaS886S0100000_2(this, 86), new ALambdaS886S0100000_2(this, 87));
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaySettingDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.requestPage = "room";
        this.enableAnchorRelation = true;
    }

    private final void addContentDescription(final int i) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: X.04el
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1192404el.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1192404el viewOnClickListenerC1192404el, View view) {
                    String simpleName;
                    viewOnClickListenerC1192404el.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1192404el.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.PlaySettingDialog$addContentDescription$1$1", "com_bytedance_android_livesdk_chatroom_ui_PlaySettingDialog$addContentDescription$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            LiveAccessibilityHelper.LIZLLL(viewFindViewById, new AccessibilityDelegateCompat() { // from class: X.05Zm
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setContentDescription(this.a.getDes(i));
                }
            });
        }
    }

    private final String getCheckedString(LiveSwitchButton liveSwitchButton) {
        if (liveSwitchButton != null) {
            if (liveSwitchButton.isChecked()) {
                return "已开启";
            }
            return "已关闭";
        }
        return "";
    }

    private final String getText(int i) throws Resources.NotFoundException {
        String string = getContext().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getDes(int i) {
        if (i == R.id.ake) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getText(R.string.__res_0x7f118e69));
            sb.append(' ');
            sb.append(getAllowReceiveGiftText());
            sb.append(" 开关 ");
            sb.append(getCheckedString((LiveSwitchButton) findViewById(R.id.akg)));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Boolean value = C1416405Zn.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        this.enableAnchorRelation = zBooleanValue;
        if (zBooleanValue) {
            this.userSettingRepo = new UserSettingRepo();
        }
        initAnchorRelationShipSetting();
        initReceiveGiftSwitchSetting();
        initAccessibility();
    }

    public final void updateAnchorRelation(long j) {
        boolean z;
        if (!this.enableAnchorRelation) {
            return;
        }
        findViewById(R.id.aj5);
        final LiveSwitchButton liveSwitchButton = (LiveSwitchButton) findViewById(R.id.aj7);
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_CAN_ANCHOR_SEE_MY_INFO_HISTORY;
        Long lValueOf = Long.valueOf(j);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        if (liveSwitchButton != null) {
            if (j == 1) {
                z = true;
            } else {
                z = false;
            }
            liveSwitchButton.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog.updateAnchorRelation.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    boolean z2;
                    long j2;
                    String simpleName;
                    LiveSwitchButton liveSwitchButton2 = liveSwitchButton;
                    boolean z3 = true;
                    if (liveSwitchButton2 != null && liveSwitchButton2.isChecked()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        j2 = 2;
                    } else {
                        j2 = 1;
                    }
                    PlaySettingDialog playSettingDialog = this;
                    UserSettingRepo userSettingRepo = playSettingDialog.userSettingRepo;
                    if (userSettingRepo != null) {
                        userSettingRepo.LIZJ(j2, new ALambdaS886S0100000_2(playSettingDialog, 88));
                    }
                    LiveSwitchButton liveSwitchButton3 = liveSwitchButton;
                    if (liveSwitchButton3 != null) {
                        if (j2 != 1) {
                            z3 = false;
                        }
                        liveSwitchButton3.setChecked(z3);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.PlaySettingDialog$updateAnchorRelation$1", "com_bytedance_android_livesdk_chatroom_ui_PlaySettingDialog$updateAnchorRelation$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateUserGiftUI(long r10) {
        /*
            r9 = this;
            r0 = 2131363896(0x7f0a0838, float:1.8347614E38)
            android.view.View r2 = r9.findViewById(r0)
            com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton r2 = (com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton) r2
            r0 = 2131363895(0x7f0a0837, float:1.8347612E38)
            android.view.View r8 = r9.findViewById(r0)
            r0 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.View r7 = r9.findViewById(r0)
            r0 = 2131412105(0x7f0ac489, float:1.8445393E38)
            android.view.View r3 = r9.findViewById(r0)
            r0 = 2131363898(0x7f0a083a, float:1.8347618E38)
            android.view.View r4 = r9.findViewById(r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r2 == 0) goto L3d
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_GIFT_AUDIENCE_RECEIVE_GIFT
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r2.setChecked(r0)
        L3d:
            r6 = 0
            if (r2 == 0) goto Lc7
            boolean r1 = r2.isChecked()
            r0 = 1
            if (r1 != r0) goto Lc7
        L47:
            r5 = 8
            if (r0 == 0) goto L55
            if (r7 == 0) goto L50
            r7.setVisibility(r5)
        L50:
            if (r8 == 0) goto L55
            r8.setVisibility(r6)
        L55:
            if (r2 == 0) goto L5f
            com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog$updateUserGiftUI$1 r0 = new com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog$updateUserGiftUI$1
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r0)
        L5f:
            r1 = 5
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            if (r7 == 0) goto L6a
            r7.setVisibility(r6)
        L6a:
            if (r8 == 0) goto L6f
            r8.setVisibility(r5)
        L6f:
            if (r4 == 0) goto L7e
            r4.setVisibility(r6)
            r0 = 2131856999(0x7f118e67, float:1.9347745E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r4.setText(r0)
        L7e:
            if (r3 == 0) goto L8a
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 609(0x261, float:8.53E-43)
            r1.<init>(r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
        L8a:
            return
        L8b:
            r1 = 7
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 != 0) goto Lb7
            if (r7 == 0) goto L96
            r7.setVisibility(r6)
        L96:
            if (r8 == 0) goto L9b
            r8.setVisibility(r5)
        L9b:
            if (r4 == 0) goto Laa
            r4.setVisibility(r6)
            r0 = 2131857000(0x7f118e68, float:1.9347747E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r4.setText(r0)
        Laa:
            if (r3 == 0) goto L8a
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 610(0x262, float:8.55E-43)
            r1.<init>(r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
            return
        Lb7:
            if (r7 == 0) goto Lbc
            r7.setVisibility(r5)
        Lbc:
            if (r8 == 0) goto Lc1
            r8.setVisibility(r6)
        Lc1:
            if (r4 == 0) goto L8a
            r4.setVisibility(r5)
            return
        Lc7:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.PlaySettingDialog.updateUserGiftUI(long):void");
    }
}
