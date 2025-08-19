package X;

import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleSettingDialog;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312400C6h {
    public static LinkmicSubtitleSettingDialog LIZ(IAudioSubtitleContent audioSubtitleContent, String requestPage) {
        Intrinsics.checkNotNullParameter(audioSubtitleContent, "audioSubtitleContent");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkmicSubtitleSettingDialog linkmicSubtitleSettingDialog = new LinkmicSubtitleSettingDialog();
        linkmicSubtitleSettingDialog.audioSubtitleContent = audioSubtitleContent;
        linkmicSubtitleSettingDialog.requestPage = requestPage;
        if (requestPage.equals("click_menu")) {
            requestPage = "caption";
        }
        linkmicSubtitleSettingDialog.showMenuRequestPage = requestPage;
        return linkmicSubtitleSettingDialog;
    }
}
