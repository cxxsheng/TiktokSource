package com.bytedance.android.livesdk.chatroom.ui;

import X.C1448100ng5;
import X.C1448110ng6;
import X.InterfaceC1621510sBm;
import X.InterfaceC21230217vt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS67S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.ReplayDetailSettingDialog;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ReplayDetailSettingDialog extends CommonStandardBottomDialog {
    public static final C1448110ng6 Companion = new Object() { // from class: X.0ng6
    };
    public final boolean enableRealtimePlayback;
    public final Lazy forbidCloseRealTimePlaybackDialog$delegate;
    public boolean isFromRoom;
    public final Lazy mConfirmDialog$delegate;
    public Function2<? super LiveSwitchButton, ? super Context, Unit> playToggleAction;
    public Function3<? super Boolean, ? super Boolean, ? super Context, Unit> publishActionEC;
    public final Lazy publishSwitchItem$delegate;
    public Function3<? super Boolean, ? super Boolean, ? super Context, Unit> realTimePlaybackSwitch;
    public final Lazy realTimePlaybackSwitchItem$delegate;
    public final View.OnClickListener realtimePlayBackClickListener;
    public Function3<? super Boolean, ? super Boolean, ? super Context, Unit> replayActionEC;
    public Function1<? super Boolean, Unit> replayActionEvent;
    public final Lazy replaySwitchItem$delegate;
    public Function3<? super Boolean, ? super Boolean, ? super Context, Unit> supportActionEC;
    public final Lazy supportSwitchItem$delegate;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3918;
    }

    public final boolean getEnableRealtimePlayback() {
        return this.enableRealtimePlayback;
    }

    public final Function2<LiveSwitchButton, Context, Unit> getPlayToggleAction() {
        return this.playToggleAction;
    }

    public final Function3<Boolean, Boolean, Context, Unit> getPublishActionEC() {
        return this.publishActionEC;
    }

    public final Function3<Boolean, Boolean, Context, Unit> getRealTimePlaybackSwitch() {
        return this.realTimePlaybackSwitch;
    }

    public final View.OnClickListener getRealtimePlayBackClickListener() {
        return this.realtimePlayBackClickListener;
    }

    public final Function3<Boolean, Boolean, Context, Unit> getReplayActionEC() {
        return this.replayActionEC;
    }

    public final Function1<Boolean, Unit> getReplayActionEvent() {
        return this.replayActionEvent;
    }

    public final Function3<Boolean, Boolean, Context, Unit> getSupportActionEC() {
        return this.supportActionEC;
    }

    private final C1448100ng5 getPublishSwitchItem() {
        return (C1448100ng5) this.publishSwitchItem$delegate.getValue();
    }

    private final C1448100ng5 getRealTimePlaybackSwitchItem() {
        return (C1448100ng5) this.realTimePlaybackSwitchItem$delegate.getValue();
    }

    private final C1448100ng5 getSupportSwitchItem() {
        return (C1448100ng5) this.supportSwitchItem$delegate.getValue();
    }

    public final RoomCenterDialog getForbidCloseRealTimePlaybackDialog() {
        return (RoomCenterDialog) this.forbidCloseRealTimePlaybackDialog$delegate.getValue();
    }

    public final RoomCenterDialog getMConfirmDialog() {
        return (RoomCenterDialog) this.mConfirmDialog$delegate.getValue();
    }

    public final C1448100ng5 getReplaySwitchItem() {
        return (C1448100ng5) this.replaySwitchItem$delegate.getValue();
    }

    public final boolean getPublicSwitch() {
        LiveSwitchButton liveSwitchButton;
        C1448100ng5 publishSwitchItem = getPublishSwitchItem();
        if (publishSwitchItem == null || (liveSwitchButton = publishSwitchItem.LIZIZ) == null || !liveSwitchButton.isChecked()) {
            return false;
        }
        return true;
    }

    public final boolean getReplaySwitch() {
        LiveSwitchButton liveSwitchButton;
        C1448100ng5 replaySwitchItem = getReplaySwitchItem();
        if (replaySwitchItem == null || (liveSwitchButton = replaySwitchItem.LIZIZ) == null || !liveSwitchButton.isChecked()) {
            return false;
        }
        return true;
    }

    public final boolean getSupportSwitch() {
        LiveSwitchButton liveSwitchButton;
        C1448100ng5 supportSwitchItem = getSupportSwitchItem();
        if (supportSwitchItem == null || (liveSwitchButton = supportSwitchItem.LIZIZ) == null || !liveSwitchButton.isChecked()) {
            return false;
        }
        return true;
    }

    private final void initViews() {
        C1448100ng5 replaySwitchItem = getReplaySwitchItem();
        if (replaySwitchItem != null) {
            Boolean boolLIZ = LivePluginProperties.LJI.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            replaySwitchItem.LIZIZ(boolLIZ.booleanValue());
        }
        C1448100ng5 supportSwitchItem = getSupportSwitchItem();
        if (supportSwitchItem != null) {
            Boolean boolLIZ2 = LivePluginProperties.LJIIJJI.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
            supportSwitchItem.LIZIZ(boolLIZ2.booleanValue());
        }
        C1448100ng5 publishSwitchItem = getPublishSwitchItem();
        if (publishSwitchItem != null) {
            Boolean boolLIZ3 = LivePluginProperties.LJII.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
            publishSwitchItem.LIZIZ(boolLIZ3.booleanValue());
        }
        C1448100ng5 replaySwitchItem2 = getReplaySwitchItem();
        if (replaySwitchItem2 != null) {
            Boolean boolLIZ4 = LivePluginProperties.LJIIIIZZ.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ4, "getValue(...)");
            replaySwitchItem2.LIZ(boolLIZ4.booleanValue());
        }
        C1448100ng5 supportSwitchItem2 = getSupportSwitchItem();
        if (supportSwitchItem2 != null) {
            Boolean boolLIZ5 = LivePluginProperties.LJIIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ5, "getValue(...)");
            supportSwitchItem2.LIZ(boolLIZ5.booleanValue());
        }
        C1448100ng5 publishSwitchItem2 = getPublishSwitchItem();
        if (publishSwitchItem2 != null) {
            Boolean boolLIZ6 = LivePluginProperties.LJIIJ.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ6, "getValue(...)");
            publishSwitchItem2.LIZ(boolLIZ6.booleanValue());
        }
        if (this.enableRealtimePlayback) {
            C1448100ng5 realTimePlaybackSwitchItem = getRealTimePlaybackSwitchItem();
            if (realTimePlaybackSwitchItem != null) {
                realTimePlaybackSwitchItem.LIZIZ(true);
            }
            C1448100ng5 realTimePlaybackSwitchItem2 = getRealTimePlaybackSwitchItem();
            if (realTimePlaybackSwitchItem2 != null) {
                Boolean boolLIZ7 = LivePluginProperties.LJIIIZ.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ7, "getValue(...)");
                realTimePlaybackSwitchItem2.LIZ(boolLIZ7.booleanValue());
            }
        } else {
            C1448100ng5 realTimePlaybackSwitchItem3 = getRealTimePlaybackSwitchItem();
            if (realTimePlaybackSwitchItem3 != null) {
                realTimePlaybackSwitchItem3.LIZIZ(false);
            }
        }
        LiveAccessibilityHelper.LIZLLL(findViewById(R.id.voy), new AccessibilityDelegateCompat() { // from class: X.05j0
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                boolean zIsChecked;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                LiveSwitchButton liveSwitchButton = (LiveSwitchButton) this.a.findViewById(R.id.voz);
                if (liveSwitchButton != null) {
                    zIsChecked = liveSwitchButton.isChecked();
                } else {
                    zIsChecked = false;
                }
                info.setChecked(zIsChecked);
                info.setClassName(Switch.class.getName());
                info.setContentDescription(((TextView) this.a.findViewById(R.id.vo1)).getText());
            }
        });
        LiveAccessibilityHelper.LIZLLL(findViewById(R.id.zje), new AccessibilityDelegateCompat() { // from class: X.05j1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                boolean zIsChecked;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                LiveSwitchButton liveSwitchButton = (LiveSwitchButton) this.a.findViewById(R.id.zjf);
                if (liveSwitchButton != null) {
                    zIsChecked = liveSwitchButton.isChecked();
                } else {
                    zIsChecked = false;
                }
                info.setChecked(zIsChecked);
                info.setClassName(Switch.class.getName());
                info.setContentDescription(((TextView) this.a.findViewById(R.id.zjh)).getText());
            }
        });
        LiveAccessibilityHelper.LIZLLL(findViewById(R.id.v0__res_0x7f0a9019), new AccessibilityDelegateCompat() { // from class: X.05j2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                boolean zIsChecked;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                LiveSwitchButton liveSwitchButton = (LiveSwitchButton) this.a.findViewById(R.id.am_);
                if (liveSwitchButton != null) {
                    zIsChecked = liveSwitchButton.isChecked();
                } else {
                    zIsChecked = false;
                }
                info.setChecked(zIsChecked);
                info.setClassName(Switch.class.getName());
                info.setContentDescription(((TextView) this.a.findViewById(R.id.am__res_0x7f0a08aa)).getText());
            }
        });
    }

    public final void setPlayToggleAction(Function2<? super LiveSwitchButton, ? super Context, Unit> function2) {
        this.playToggleAction = function2;
    }

    public final void setReplayActionEvent(Function1<? super Boolean, Unit> function1) {
        this.replayActionEvent = function1;
    }

    public final void setPublishActionEC(Function3<? super Boolean, ? super Boolean, ? super Context, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.publishActionEC = function3;
    }

    public final void setRealTimePlaybackSwitch(Function3<? super Boolean, ? super Boolean, ? super Context, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.realTimePlaybackSwitch = function3;
    }

    public final void setReplayActionEC(Function3<? super Boolean, ? super Boolean, ? super Context, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.replayActionEC = function3;
    }

    public final void setSupportActionEC(Function3<? super Boolean, ? super Boolean, ? super Context, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.supportActionEC = function3;
    }

    public final void setPublicSwitch(boolean z) {
        C1448100ng5 publishSwitchItem = getPublishSwitchItem();
        if (publishSwitchItem != null) {
            publishSwitchItem.LIZ(z);
        }
    }

    public final void setRealTimePlaybackSwitch(boolean z) {
        C1448100ng5 realTimePlaybackSwitchItem = getRealTimePlaybackSwitchItem();
        if (realTimePlaybackSwitchItem != null) {
            realTimePlaybackSwitchItem.LIZ(z);
        }
    }

    public final void setReplaySwitch(boolean z) {
        C1448100ng5 replaySwitchItem = getReplaySwitchItem();
        if (replaySwitchItem != null) {
            replaySwitchItem.LIZ(z);
        }
    }

    public final void setSupportSwitch(boolean z) {
        C1448100ng5 supportSwitchItem = getSupportSwitchItem();
        if (supportSwitchItem != null) {
            supportSwitchItem.LIZ(z);
        }
    }

    public final void setPublishCheckedWithoutBroadcast(boolean z) {
        C1448100ng5 publishSwitchItem;
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        C1448100ng5 publishSwitchItem2 = getPublishSwitchItem();
        if ((publishSwitchItem2 != null && (liveSwitchButton2 = publishSwitchItem2.LIZIZ) != null && z == liveSwitchButton2.isChecked()) || (publishSwitchItem = getPublishSwitchItem()) == null || (liveSwitchButton = publishSwitchItem.LIZIZ) == null) {
            return;
        }
        liveSwitchButton.LJ(false, false);
    }

    public final void setReplayCheckedWithoutBroadcast(boolean z) {
        C1448100ng5 replaySwitchItem;
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        C1448100ng5 replaySwitchItem2 = getReplaySwitchItem();
        if ((replaySwitchItem2 != null && (liveSwitchButton2 = replaySwitchItem2.LIZIZ) != null && z == liveSwitchButton2.isChecked()) || (replaySwitchItem = getReplaySwitchItem()) == null || (liveSwitchButton = replaySwitchItem.LIZIZ) == null) {
            return;
        }
        liveSwitchButton.LJ(false, false);
    }

    public final void setSupportCheckedWithoutBroadcast(boolean z) {
        C1448100ng5 supportSwitchItem;
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        C1448100ng5 supportSwitchItem2 = getSupportSwitchItem();
        if ((supportSwitchItem2 != null && (liveSwitchButton2 = supportSwitchItem2.LIZIZ) != null && z == liveSwitchButton2.isChecked()) || (supportSwitchItem = getSupportSwitchItem()) == null || (liveSwitchButton = supportSwitchItem.LIZIZ) == null) {
            return;
        }
        liveSwitchButton.LJ(false, false);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        LiveSwitchButton liveSwitchButton3;
        LiveSwitchButton liveSwitchButton4;
        LiveSwitchButton liveSwitchButton5;
        LiveSwitchButton liveSwitchButton6;
        LiveSwitchButton liveSwitchButton7;
        LiveSwitchButton liveSwitchButton8;
        super.onCreate(bundle);
        initViews();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.o_7), new ACListenerS40S0100000_2(this, 611));
        if (this.isFromRoom) {
            C1448100ng5 replaySwitchItem = getReplaySwitchItem();
            if (replaySwitchItem != null && (liveSwitchButton8 = replaySwitchItem.LIZIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton8, new ACListenerS67S0100000_30(this, 51));
            }
        } else {
            C1448100ng5 replaySwitchItem2 = getReplaySwitchItem();
            if (replaySwitchItem2 != null && (liveSwitchButton = replaySwitchItem2.LIZIZ) != null) {
                liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0ng1
                    @Override // X.InterfaceC1621510sBm
                    public final void onCheckedChanged(LiveSwitchButton liveSwitchButton9, boolean z) {
                        Function3<Boolean, Boolean, Context, Unit> replayActionEC = this.a.getReplayActionEC();
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Boolean boolValueOf2 = Boolean.valueOf(this.a.isFromRoom);
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        replayActionEC.invoke(boolValueOf, boolValueOf2, context);
                    }
                });
            }
        }
        View viewFindViewById = findViewById(R.id.vhp);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.realtimePlayBackClickListener);
        }
        C1448100ng5 supportSwitchItem = getSupportSwitchItem();
        if (supportSwitchItem != null && (liveSwitchButton7 = supportSwitchItem.LIZIZ) != null) {
            liveSwitchButton7.setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.0nfz
                @Override // X.InterfaceC21230217vt
                public final Boolean LIZ(boolean z) {
                    if (z && !this.LIZ.getReplaySwitch()) {
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context = this.LIZ.getContext();
                        String string = this.LIZ.getContext().getString(R.string.__res_0x7f11b111);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        UIToastUtil.showTextToast$default(uIToastUtil, context, string, 0, false, false, 28, (Object) null);
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
            });
        }
        C1448100ng5 supportSwitchItem2 = getSupportSwitchItem();
        if (supportSwitchItem2 != null && (liveSwitchButton6 = supportSwitchItem2.LIZIZ) != null) {
            liveSwitchButton6.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0ng2
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton9, boolean z) {
                    Function3<Boolean, Boolean, Context, Unit> supportActionEC = this.a.getSupportActionEC();
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Boolean boolValueOf2 = Boolean.valueOf(this.a.isFromRoom);
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    supportActionEC.invoke(boolValueOf, boolValueOf2, context);
                }
            });
        }
        C1448100ng5 publishSwitchItem = getPublishSwitchItem();
        if (publishSwitchItem != null && (liveSwitchButton5 = publishSwitchItem.LIZIZ) != null) {
            liveSwitchButton5.setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.0ng0
                @Override // X.InterfaceC21230217vt
                public final Boolean LIZ(boolean z) {
                    if (z && !this.LIZ.getReplaySwitch()) {
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context = this.LIZ.getContext();
                        String string = this.LIZ.getContext().getString(R.string.__res_0x7f11b111);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        UIToastUtil.showTextToast$default(uIToastUtil, context, string, 0, false, false, 28, (Object) null);
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
            });
        }
        C1448100ng5 publishSwitchItem2 = getPublishSwitchItem();
        if (publishSwitchItem2 != null && (liveSwitchButton4 = publishSwitchItem2.LIZIZ) != null) {
            liveSwitchButton4.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0ng3
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton9, boolean z) {
                    Function3<Boolean, Boolean, Context, Unit> publishActionEC = this.a.getPublishActionEC();
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Boolean boolValueOf2 = Boolean.valueOf(this.a.isFromRoom);
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    publishActionEC.invoke(boolValueOf, boolValueOf2, context);
                }
            });
        }
        C1448100ng5 realTimePlaybackSwitchItem = getRealTimePlaybackSwitchItem();
        if (realTimePlaybackSwitchItem != null && (liveSwitchButton3 = realTimePlaybackSwitchItem.LIZIZ) != null) {
            liveSwitchButton3.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0ng4
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton9, boolean z) {
                    Function3<Boolean, Boolean, Context, Unit> realTimePlaybackSwitch = this.a.getRealTimePlaybackSwitch();
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Boolean boolValueOf2 = Boolean.valueOf(this.a.isFromRoom);
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    realTimePlaybackSwitch.invoke(boolValueOf, boolValueOf2, context);
                }
            });
        }
        C1448100ng5 realTimePlaybackSwitchItem2 = getRealTimePlaybackSwitchItem();
        if (realTimePlaybackSwitchItem2 != null && (liveSwitchButton2 = realTimePlaybackSwitchItem2.LIZIZ) != null) {
            liveSwitchButton2.setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.0nfy
                @Override // X.InterfaceC21230217vt
                public final Boolean LIZ(boolean z) {
                    ReplayDetailSettingDialog replayDetailSettingDialog = this.LIZ;
                    if (replayDetailSettingDialog.isFromRoom) {
                        if (!z) {
                            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                            Context context = replayDetailSettingDialog.getContext();
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118f82);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            UIToastUtil.showTextToast$default(uIToastUtil, context, strLJJIII, 0, false, false, 28, (Object) null);
                        } else {
                            UIToastUtil uIToastUtil2 = UIToastUtil.LIZ;
                            Context context2 = replayDetailSettingDialog.getContext();
                            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118f4f);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                            UIToastUtil.showTextToast$default(uIToastUtil2, context2, strLJJIII2, 0, false, false, 28, (Object) null);
                        }
                        return Boolean.TRUE;
                    }
                    if (z && !replayDetailSettingDialog.getReplaySwitch()) {
                        UIToastUtil uIToastUtil3 = UIToastUtil.LIZ;
                        Context context3 = this.LIZ.getContext();
                        String string = this.LIZ.getContext().getString(R.string.__res_0x7f11b111);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        UIToastUtil.showTextToast$default(uIToastUtil3, context3, string, 0, false, false, 28, (Object) null);
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
            });
        }
        TextView textView = (TextView) findViewById(R.id.zjg);
        if (textView != null) {
            textView.setSelected(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayDetailSettingDialog(Context context, boolean z, boolean z2, View.OnClickListener realtimePlayBackClickListener) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(realtimePlayBackClickListener, "realtimePlayBackClickListener");
        this.enableRealtimePlayback = z2;
        this.realtimePlayBackClickListener = realtimePlayBackClickListener;
        this.replayActionEC = AFLambdaS469S0000000_4.get$arr$(2);
        this.supportActionEC = AFLambdaS469S0000000_4.get$arr$(3);
        this.publishActionEC = AFLambdaS469S0000000_4.get$arr$(0);
        this.realTimePlaybackSwitch = AFLambdaS469S0000000_4.get$arr$(1);
        this.isFromRoom = z;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mConfirmDialog$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS555S0200000_30(context, this, 95));
        this.replaySwitchItem$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 667));
        this.supportSwitchItem$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 668));
        this.publishSwitchItem$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 665));
        this.realTimePlaybackSwitchItem$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(this, 666));
        this.forbidCloseRealTimePlaybackDialog$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS861S0100000_30(context, 664));
    }
}
