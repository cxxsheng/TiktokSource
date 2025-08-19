package X;

import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import kotlin.Pair;

/* renamed from: X.0txY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1689570txY extends InterfaceC1685740trN {
    void LIZIZ(int i);

    void LJIIJ(Surface surface);

    void LJIIJJI(float f, float f2);

    void LJIIZILJ(ManualResolution manualResolution);

    void LJIJJLI(boolean z);

    void LJIL(IResolution iResolution);

    void LJJ();

    void LJJI();

    void LJJJJZI(InterfaceC1685040tqF interfaceC1685040tqF);

    void LJJLIL(boolean z, Pair<Long, Long> pair);

    void LJJLJ(InterfaceC1685040tqF interfaceC1685040tqF);

    void LJJZ(PlayRequest playRequest);

    void LJLL();

    void LJLLL(Bundle bundle);

    void LLF();

    void LLIZ();

    <T> T execCommand(PlayerCommand<T> playerCommand);

    void mute();

    void pause();

    void releaseCurrentPlayerManually();

    void resume();

    void resume(String str);

    void seek(float f);

    void setLoop(boolean z);

    void setRadioModeEnable(boolean z);

    void setSpeed(float f);

    void setSurface(Surface surface);

    void stop();

    void stopSamplePlayProgress();

    void unMute();
}
