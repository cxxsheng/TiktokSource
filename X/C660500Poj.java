package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.ss.bytedance.ies.audiorecord.api.IAudioEffectService;
import com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioProcessorNode;
import com.ss.bytedance.ies.videoclip.api.decoder.AudioInfo;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Poj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660500Poj implements IESVideoClipAudioProcessorNode.IESVideoClipAudioProcessorEffect {
    public final IAudioEffectService LIZ;

    @Override // com.ss.bytedance.ies.videoclip.api.configuration.AudioTapProcessor
    public final void release() {
        IAudioEffectService iAudioEffectService = this.LIZ;
        if (iAudioEffectService != null) {
            iAudioEffectService.release();
        }
    }

    public C660500Poj() {
        IAudioEffectService iAudioEffectService;
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin != null) {
            iAudioEffectService = (IAudioEffectService) iHostPlugin.getOrNull(IAudioEffectService.class);
        } else {
            iAudioEffectService = null;
        }
        this.LIZ = iAudioEffectService;
    }

    @Override // com.ss.bytedance.ies.videoclip.api.configuration.AudioTapProcessor
    public final ByteBuffer processAudioPCM(CMTime cMTime, ByteBuffer byteBuffer, AudioInfo audioInfo) {
        Intrinsics.checkNotNullParameter(audioInfo, "audioInfo");
        if (byteBuffer == null) {
            return null;
        }
        int iRemaining = byteBuffer.remaining();
        int i = audioInfo.channelCount;
        int i2 = iRemaining / (i * 2);
        IAudioEffectService iAudioEffectService = this.LIZ;
        if (iAudioEffectService == null) {
            return null;
        }
        return iAudioEffectService.processAudioPCM(byteBuffer, i2, audioInfo.sampleRate, i);
    }
}
