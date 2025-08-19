package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item;

import X.C0XNL;
import X.C1621400sBb;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1621200sBH;
import X.InterfaceC1621410sBc;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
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
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PermissionGrantedItem {
    public final InterfaceC1621200sBH LIZ;
    public boolean LIZIZ;
    public UserSettingRepo LIZJ;
    public final ReceiveGiftOpt LIZLLL;
    public final AnchorRelationShipOpt LJ;

    /* loaded from: classes23.dex */
    public final class AnchorRelationShipOpt {
        public View LIZ;

        public AnchorRelationShipOpt() {
        }

        public final void LIZIZ(long j) {
            final LiveSwitchButton liveSwitchButton;
            if (!PermissionGrantedItem.this.LIZIZ) {
                return;
            }
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aj5);
            }
            View view2 = this.LIZ;
            if (view2 != null) {
                liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.aj7);
            } else {
                liveSwitchButton = null;
            }
            boolean z = true;
            DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS527S0200000_2(this, liveSwitchButton, 24));
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_CAN_ANCHOR_SEE_MY_INFO_HISTORY;
            Long lValueOf = Long.valueOf(j);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
            if (j != 1) {
                z = false;
            }
            if (liveSwitchButton != null) {
                liveSwitchButton.setChecked(z);
            }
            LIZ(liveSwitchButton, z);
            if (liveSwitchButton != null) {
                final PermissionGrantedItem permissionGrantedItem = PermissionGrantedItem.this;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, PermissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(PermissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2 permissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2, View view3) {
                        boolean z2;
                        long j2;
                        String simpleName;
                        boolean z3;
                        LiveSwitchButton liveSwitchButton2 = liveSwitchButton;
                        boolean z4 = true;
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
                        UserSettingRepo userSettingRepo = permissionGrantedItem.LIZJ;
                        if (userSettingRepo != null) {
                            userSettingRepo.LIZJ(j2, new ALambdaS886S0100000_2(this, 96));
                        }
                        LiveSwitchButton liveSwitchButton3 = liveSwitchButton;
                        if (liveSwitchButton3 != null) {
                            if (j2 == 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            liveSwitchButton3.setChecked(z3);
                        }
                        PermissionGrantedItem.AnchorRelationShipOpt anchorRelationShipOpt = this;
                        LiveSwitchButton liveSwitchButton4 = liveSwitchButton;
                        if (j2 != 1) {
                            z4 = false;
                        }
                        anchorRelationShipOpt.LIZ(liveSwitchButton4, z4);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(permissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.settingpanel.it.PermissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_settingpanel_item_PermissionGrantedItem$AnchorRelationShipOpt$updateAnchorRelation$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }

        public final void LIZ(LiveSwitchButton liveSwitchButton, boolean z) {
            String strLJJIII;
            String str;
            TextView textView;
            CharSequence text;
            LiveAccessibilityHelper.LJIIJJI(liveSwitchButton);
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(liveSwitchButton, 649));
            }
            View view2 = this.LIZ;
            if (view2 != null) {
                view2.setImportantForAccessibility(1);
            }
            View view3 = this.LIZ;
            if (view3 == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.aj8)) == null || (text = textView.getText()) == null || (strLJJIII = text.toString()) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118f5f);
            }
            if (z) {
                str = "开启";
            } else {
                str = "关闭";
            }
            View view4 = this.LIZ;
            if (view4 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIII);
                sb.append(' ');
                sb.append(str);
                view4.setContentDescription(StringBuilderCache.release(sb));
            }
        }
    }

    /* loaded from: classes23.dex */
    public final class ReceiveGiftOpt {
        public View LIZ;

        public ReceiveGiftOpt() {
        }

        public final void LIZIZ(long j) {
            final LiveSwitchButton liveSwitchButton;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            TextView textView;
            boolean z;
            View view = this.LIZ;
            CharSequence text = null;
            if (view != null) {
                liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.akg);
            } else {
                liveSwitchButton = null;
            }
            View view2 = this.LIZ;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.akf);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view3 = this.LIZ;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.akj);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            View view4 = this.LIZ;
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3_9_res_0x7f0ac489);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            View view5 = this.LIZ;
            if (view5 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.aki);
            } else {
                textView = null;
            }
            Boolean boolLIZ = LivePluginProperties.LIVE_GIFT_AUDIENCE_RECEIVE_GIFT.LIZ();
            if (liveSwitchButton != null) {
                Intrinsics.checkNotNull(boolLIZ);
                liveSwitchButton.setChecked(boolLIZ.booleanValue());
            }
            if (liveSwitchButton != null && liveSwitchButton.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
            Intrinsics.checkNotNull(boolLIZ);
            LIZ(liveSwitchButton, boolLIZ.booleanValue());
            if (liveSwitchButton != null) {
                final PermissionGrantedItem permissionGrantedItem = PermissionGrantedItem.this;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view6) {
                        ViewEventTracker.onViewClick(view6);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view6);
                        } else {
                            OperateMonitor.onClick(view6, PermissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1.class.getName());
                            LIZ(this, view6);
                        }
                    }

                    public static void LIZ(PermissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1 permissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1, View view6) {
                        String simpleName;
                        boolean z2 = !liveSwitchButton.isChecked();
                        UserSettingRepo userSettingRepo = permissionGrantedItem.LIZJ;
                        if (userSettingRepo != null) {
                            userSettingRepo.LIZ(new ALambdaS886S0100000_2(this, 100), z2);
                        }
                        liveSwitchButton.setChecked(z2);
                        this.LIZ(liveSwitchButton, z2);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(permissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1.toString());
                                sb.append(',');
                                if (view6 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view6.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.settingpanel.it.PermissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_settingpanel_item_PermissionGrantedItem$ReceiveGiftOpt$updateUserGiftUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            if (j == 5) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118e67));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(PermissionGrantedItem.this, 651));
                }
            } else if (j == 7) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (textView != null) {
                    textView.setVisibility(0);
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118e68));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(PermissionGrantedItem.this, 652));
                }
            } else {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                if (textView != null) {
                    text = textView.getText();
                }
                sb.append((Object) text);
                sb.append("去认证");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(StringBuilderCache.release(sb));
            }
            DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(this, 101));
        }

        public final void LIZ(LiveSwitchButton liveSwitchButton, boolean z) {
            String strLJJIII;
            String str;
            TextView textView;
            CharSequence text;
            LiveAccessibilityHelper.LJIIJJI(liveSwitchButton);
            View view = this.LIZ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(liveSwitchButton, 650));
            }
            View view2 = this.LIZ;
            if (view2 != null) {
                view2.setImportantForAccessibility(1);
            }
            View view3 = this.LIZ;
            if (view3 == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.akh)) == null || (text = textView.getText()) == null || (strLJJIII = text.toString()) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e69);
            }
            if (z) {
                str = "开启";
            } else {
                str = "关闭";
            }
            View view4 = this.LIZ;
            if (view4 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIII);
                sb.append(' ');
                sb.append(str);
                view4.setContentDescription(StringBuilderCache.release(sb));
            }
        }
    }

    public PermissionGrantedItem(InterfaceC1621200sBH panelCtx) {
        Intrinsics.checkNotNullParameter(panelCtx, "panelCtx");
        this.LIZ = panelCtx;
        this.LIZIZ = true;
        this.LIZLLL = new ReceiveGiftOpt();
        this.LJ = new AnchorRelationShipOpt();
    }

    public final InterfaceC1621410sBc LIZ(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        if (!(!VrUtils.LJIJI(panelContext.getDataCenter()))) {
            return null;
        }
        C1621400sBb c1621400sBb = InterfaceC1621410sBc.LIZ;
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(panelContext, 112);
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 234);
        c1621400sBb.getClass();
        return C1621400sBb.LIZ(aLambdaS863S0100000_32, aLambdaS916S0100000_32);
    }
}
