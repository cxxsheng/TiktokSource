package com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji;

import X.C0C2D;
import X.C0C2E;
import X.C0CC3;
import X.C0CF1;
import X.C1295704vQ;
import X.C293030BTu;
import X.C310600Bzj;
import X.C310700Bzt;
import X.C313870CBy;
import X.InterfaceC314030CCo;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KTVSingModeSettingDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomDynamicEmojiDialog extends VoiceChatDynamicEmojiDialog {
    public static final C0C2D Companion = new Object() { // from class: X.0C2D
    };

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog, com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.C0CEO
    public /* bridge */ /* synthetic */ void setVideoOtherPanelTargetPosition(int i) {
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog, com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void leaveChannelAndShowLinkResult() {
        C293030BTu.LIZIZ(getRequestPage());
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog, com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public void realDisconnect() {
        DataCenter dataCenter = getDataCenter();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C293030BTu.LIZJ(context, dataCenter, getRequestPage());
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.VoiceChatDynamicEmojiDialog, com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog
    public boolean canSilence() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return false;
            }
            return c0cf1LIZ.canSilenceSelf();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return false;
        }
        return interfaceC314030CCoLIZ.canSilenceSelf();
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog, X.InterfaceC310990C0w
    public void openKtvSingModePanel() {
        C310700Bzt.LIZIZ(getMIsAnchor());
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ instanceof FragmentActivity) {
            C0C2E c0c2e = KTVSingModeSettingDialog.Companion;
            FragmentManager supportFragmentManager = ((FragmentActivity) activityLIZ).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            DataCenter dataCenter = getDataCenter();
            c0c2e.getClass();
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            KTVSingModeSettingDialog kTVSingModeSettingDialog = new KTVSingModeSettingDialog();
            kTVSingModeSettingDialog.dataCenter = dataCenter;
            kTVSingModeSettingDialog.show(supportFragmentManager, "KTVSingModeSettingDialog");
        }
        dismiss();
    }

    public KtvRoomDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z) {
        super(context, dataCenter, z, false);
    }
}
