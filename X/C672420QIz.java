package X;

import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.avframework.livestreamv2.ILiveStream;
import java.nio.ByteBuffer;

/* renamed from: X.0QIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672420QIz implements ILiveStream.IAudioDecodedDataListener {
    public static final C672420QIz LIZ = new C672420QIz();

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioDecodedDataListener
    public final void onAudioDecodedDataAvailable(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        IAudioCallback iAudioCallbackAudioCallback;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null && (iAudioCallbackAudioCallback = iAiService.audioCallback()) != null) {
            iAudioCallbackAudioCallback.onAudioReceived(byteBuffer, i, i2, i3, j);
        }
    }
}
