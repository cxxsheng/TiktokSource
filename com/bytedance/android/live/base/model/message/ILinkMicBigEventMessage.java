package com.bytedance.android.live.base.model.message;

import X.C2593809zJ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Pair;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkMicBigEventMessage extends FlexModel<ILinkMicBigEventMessage> {

    public static class MsgType {
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IInitLinkmicContent getInit_linkmic_content();

    long getMessageId();

    int getMsgType();

    IPrepareDownloadSongMaterialsContent getPrepareDownloadSongMaterialsContent();

    C2593809zJ getSendSignalContent();

    ISwitchConcertVolumeContent getSwitchConcertVolumeContent();

    ISwitchAvatarActionContent getSwitch_avatar_action_content();

    ISwitchAvatarContent getSwitch_avatar_content();

    ISwitchAvatarVADModeContent getSwitch_avatar_vad_mode_content();

    ISwitchEarphoneMonitorContent getSwitch_earphone_monitor_content();

    ISwitchFullSongStatusContent getSwitch_full_song_status_content();

    ISwitchKtvModeContent getSwitch_ktv_mode_content();

    ISwitchLyricStatusContent getSwitch_lyric_status_content();

    ISwitchSceneContent getSwitch_scene_content();

    ISwitchTuningEffectContent getSwitch_tuning_effect_content();

    ISwitchUserStatusContent getSwitch_user_status_content();

    /* renamed from: com.bytedance.android.live.base.model.message.ILinkMicBigEventMessage$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int targetModeTransScene(int i) {
            switch (i) {
            }
            return 8;
        }

        public static Pair<Integer, Integer> targetModeTransParam(int i) {
            int i2;
            int iTargetModeTransScene = targetModeTransScene(i);
            if (i != 3) {
                if (i != 16) {
                    if (i != 17) {
                        i2 = 0;
                    } else {
                        i2 = 61;
                    }
                } else {
                    i2 = 7;
                }
            } else {
                i2 = 2;
            }
            return new Pair<>(Integer.valueOf(iTargetModeTransScene), Integer.valueOf(i2));
        }
    }
}
