package com.bytedance.android.live.liveinteract.digitavatar;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DigitAvatarBottomRecognitionModeDialog extends BaseLiveDialog implements Observer<KVData> {
    public final PopupMenu.OnMenuItemClickListener cancelAction;
    public final Lazy cancelView$delegate;
    public final DataCenter dataCenter;
    public final PopupMenu.OnMenuItemClickListener optionActionCamera;
    public final PopupMenu.OnMenuItemClickListener optionActionDefault;
    public final PopupMenu.OnMenuItemClickListener optionActionPhoto;
    public final PopupMenu.OnMenuItemClickListener optionActionRecognitionRule;
    public final Lazy recognitionRuleForCamera$delegate;
    public final Lazy recognitionRuleForPhoto$delegate;
    public final Lazy tvRecognitionCamera$delegate;
    public final Lazy tvRecognitionDefault$delegate;
    public final Lazy tvRecognitionPhoto$delegate;

    private final TextView getCancelView() {
        return (TextView) this.cancelView$delegate.getValue();
    }

    private final ImageView getRecognitionRuleForCamera() {
        return (ImageView) this.recognitionRuleForCamera$delegate.getValue();
    }

    private final ImageView getRecognitionRuleForPhoto() {
        return (ImageView) this.recognitionRuleForPhoto$delegate.getValue();
    }

    private final TextView getTvRecognitionCamera() {
        return (TextView) this.tvRecognitionCamera$delegate.getValue();
    }

    private final TextView getTvRecognitionDefault() {
        return (TextView) this.tvRecognitionDefault$delegate.getValue();
    }

    private final TextView getTvRecognitionPhoto() {
        return (TextView) this.tvRecognitionPhoto$delegate.getValue();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dataCenter.removeObserver(this);
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarBottomRecognitionModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
    }

    private final void initViews() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTvRecognitionPhoto(), new ACListenerS41S0100000_3(this, 50));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRecognitionRuleForPhoto(), new ACListenerS41S0100000_3(this, 51));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTvRecognitionCamera(), new ACListenerS41S0100000_3(this, 52));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getRecognitionRuleForCamera(), new ACListenerS41S0100000_3(this, 53));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTvRecognitionDefault(), new ACListenerS41S0100000_3(this, 54));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelView(), new ACListenerS41S0100000_3(this, 55));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarBottomRecognitionModeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals("cmd_dismiss_digit_avatar_recogntion_mode_dialog", kVData.getKey())) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3942, (ViewGroup) null));
        initViews();
        this.dataCenter.observe("cmd_dismiss_digit_avatar_recogntion_mode_dialog", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitAvatarBottomRecognitionModeDialog(Context context, PopupMenu.OnMenuItemClickListener optionActionPhoto, PopupMenu.OnMenuItemClickListener optionActionCamera, PopupMenu.OnMenuItemClickListener optionActionDefault, PopupMenu.OnMenuItemClickListener optionActionRecognitionRule, PopupMenu.OnMenuItemClickListener cancelAction, DataCenter dataCenter) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(optionActionPhoto, "optionActionPhoto");
        Intrinsics.checkNotNullParameter(optionActionCamera, "optionActionCamera");
        Intrinsics.checkNotNullParameter(optionActionDefault, "optionActionDefault");
        Intrinsics.checkNotNullParameter(optionActionRecognitionRule, "optionActionRecognitionRule");
        Intrinsics.checkNotNullParameter(cancelAction, "cancelAction");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.optionActionPhoto = optionActionPhoto;
        this.optionActionCamera = optionActionCamera;
        this.optionActionDefault = optionActionDefault;
        this.optionActionRecognitionRule = optionActionRecognitionRule;
        this.cancelAction = cancelAction;
        this.dataCenter = dataCenter;
        this.tvRecognitionPhoto$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 46));
        this.recognitionRuleForPhoto$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 43));
        this.tvRecognitionCamera$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 44));
        this.recognitionRuleForCamera$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 42));
        this.tvRecognitionDefault$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 45));
        this.cancelView$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 41));
    }
}
