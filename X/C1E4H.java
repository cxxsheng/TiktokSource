package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1E4H, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4H implements InterfaceC1423270n22 {
    public volatile SpeechEngine LIZ;

    @Override // X.InterfaceC1423270n22
    public final int stop() {
        SpeechEngine speechEngine = this.LIZ;
        if (speechEngine != null) {
            return speechEngine.sendDirective(1100, "");
        }
        return 3;
    }

    @Override // X.InterfaceC1423270n22
    public final int LLIILII(Application application, C1E4I settings, final C1E4K listener) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
        if (speechEngineGenerator != null) {
            speechEngineGenerator.createEngine();
            speechEngineGenerator.setOptionString("asr_address", settings.LIZ);
            speechEngineGenerator.setOptionString("asr_uri", settings.LIZIZ);
            speechEngineGenerator.setOptionString("appid", settings.LIZJ);
            speechEngineGenerator.setOptionString("token", settings.LIZLLL);
            speechEngineGenerator.setOptionString("resource_id", settings.LJ);
            speechEngineGenerator.setOptionString("engine_name", "asr");
            speechEngineGenerator.setOptionInt("protocol_type", 1);
            speechEngineGenerator.setOptionString("recorder_data_source_type", "Recorder");
            String str = settings.LJFF;
            if (str != null && str.length() != 0) {
                speechEngineGenerator.setOptionString("asr_rec_path", settings.LJFF);
            }
            String str2 = settings.LJI;
            if (str2 != null && str2.length() != 0) {
                speechEngineGenerator.setOptionString("asr_req_params", settings.LJI);
            }
            int iInitEngine = speechEngineGenerator.initEngine();
            if (iInitEngine != 0) {
                return iInitEngine;
            }
            this.LIZ = speechEngineGenerator;
            speechEngineGenerator.setContext(application);
            speechEngineGenerator.setListener(new SpeechEngine.SpeechListener() { // from class: X.1E4J
                @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
                public final void onSpeechMessage(int i, byte[] bArr, int i2) {
                    String str3;
                    if (bArr != null) {
                        str3 = new String(bArr, Charsets.UTF_8);
                    } else {
                        str3 = "";
                    }
                    if (i != 1201) {
                        if (i != 1204) {
                            switch (i) {
                                case 1001:
                                    listener.onStart(str3);
                                    break;
                                case 1002:
                                    listener.onStop(str3);
                                    final SpeechEngine speechEngine = this.LIZ;
                                    this.LIZ = null;
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "AnnieBridgeAsrWithLLMServiceImpl$initAndStart$1$1_onSpeechMessage");
                                    transmitHandler.post(new Runnable() { // from class: X.1E4M
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SpeechEngine speechEngine2 = speechEngine;
                                            if (speechEngine2 != null) {
                                                speechEngine2.destroyEngine();
                                            }
                                        }
                                    });
                                    break;
                                case 1003:
                                    listener.onError(str3);
                                    break;
                            }
                            return;
                        }
                        listener.LIZIZ(str3);
                        return;
                    }
                    listener.LIZ(str3);
                }
            });
            return speechEngineGenerator.sendDirective(1000, "");
        }
        return 3;
    }
}
