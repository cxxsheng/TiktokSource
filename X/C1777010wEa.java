package X;

import android.content.Context;
import android.media.AudioRecord;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777010wEa implements InterfaceC1777050wEe {
    public static final TokenCert LIZ = TokenCert.with("bpea-live_audiorecordchecker_check_audio_record");

    public static boolean LIZIZ(Cert cert) {
        AudioRecord audioRecord;
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(44100, 3, 2);
            audioRecord = new AudioRecord(1, 44100, 3, 2, minBufferSize);
            try {
                AudioRecordEntry.Companion companion = AudioRecordEntry.Companion;
                companion.startRecording(audioRecord, cert);
                if (minBufferSize <= 0) {
                    return false;
                }
                int i = audioRecord.read(new byte[minBufferSize], 0, minBufferSize);
                try {
                    companion.release(audioRecord, cert);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWE.LIZLLL("AudioRecorderChecker", null, e);
                }
                if (i <= 0) {
                    return false;
                }
                return true;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
                C1EWE.LIZLLL("AudioRecorderChecker", null, e);
                if (audioRecord != null) {
                    try {
                        AudioRecordEntry.Companion.release(audioRecord, cert);
                        return false;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.g.com.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
                        C1EWE.LIZLLL("AudioRecorderChecker", null, e3);
                        return false;
                    }
                }
                return false;
            }
        } catch (Exception e4) {
            e = e4;
            audioRecord = null;
        }
    }

    @Override // X.InterfaceC1777050wEe
    public final boolean LIZ(Context context, String str) {
        return LIZIZ(LIZ);
    }
}
