package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.capture.audio.AudioFocusChangedCallBackInfo;
import com.ss.avframework.engine.AudioDeviceModule;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0nkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451080nkt implements AudioDeviceModule.AudioFocusChangedCallBack {
    public static final C1451080nkt LIZ = new C1451080nkt();

    @Override // com.ss.avframework.engine.AudioDeviceModule.AudioFocusChangedCallBack
    public final void onRecordingConfigChanged(List<AudioFocusChangedCallBackInfo.RecordCallbackInfo> list) {
        boolean z;
        if (list != null) {
            for (AudioFocusChangedCallBackInfo.RecordCallbackInfo recordCallbackInfo : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("audioSessionId = ");
                sb.append(recordCallbackInfo.audioSessionId);
                sb.append("  clientAudioSource = ");
                sb.append(recordCallbackInfo.clientAudioSource);
                sb.append("  audioSource = ");
                sb.append(recordCallbackInfo.audioSource);
                sb.append("  isClientSilenced = ");
                sb.append(recordCallbackInfo.isClientSilenced);
                sb.append("  isBySelf = ");
                sb.append(recordCallbackInfo.isBySelf);
                sb.append(' ');
                ALogger.i("AudioRecordFocusManager", StringBuilderCache.release(sb));
                if (recordCallbackInfo.isBySelf == 1) {
                    if (recordCallbackInfo.isClientSilenced == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("audio record isClientSilenced = ");
                    sb2.append(recordCallbackInfo.isClientSilenced);
                    ALogger.i("AudioRecordFocusManager", StringBuilderCache.release(sb2));
                    if (C1451070nks.LIZIZ && z != C1451070nks.LIZJ) {
                        if (z) {
                            Iterator<InterfaceC1451230nl8> it = C1451070nks.LJI.iterator();
                            while (it.hasNext()) {
                                it.next().LIZIZ();
                            }
                        } else {
                            Iterator<InterfaceC1451230nl8> it2 = C1451070nks.LJI.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZ();
                            }
                        }
                    }
                    C1451070nks.LIZJ = z;
                }
            }
        }
    }
}
