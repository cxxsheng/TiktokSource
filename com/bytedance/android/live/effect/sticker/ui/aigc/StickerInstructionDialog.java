package com.bytedance.android.live.effect.sticker.ui.aigc;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StickerInstructionDialog extends Dialog {
    public void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerInstructionDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(StickerInstructionDialog stickerInstructionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stickerInstructionDialog, false);
        }
        stickerInstructionDialog.com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(StickerInstructionDialog stickerInstructionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stickerInstructionDialog, true);
        }
        stickerInstructionDialog.com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(StickerInstructionDialog stickerInstructionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(stickerInstructionDialog, false);
        }
        stickerInstructionDialog.com_bytedance_android_live_effect_sticker_ui_aigc_StickerInstructionDialog__onStop$___twin___();
    }
}
