package com.bytedance.android.live.room.discovery;

import X.C1621630sBy;
import com.bytedance.android.live.room.api.ISoundCardService;
import com.bytedance.android.live.room.discovery.presenter.SoundCardModeManager;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class SoundCardService implements ISoundCardService {
    @Override // com.bytedance.android.live.room.api.ISoundCardService
    public void closeSoundCardMode() throws JSONException {
        if (LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE.INSTANCE.getValue().LIZ()) {
            SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
            if (SoundCardModeManager.LIZJ()) {
                SoundCardModeManager.LJ(C1621630sBy.LJJIII(R.string.__res_0x7f1151b5), false);
            }
        }
    }
}
