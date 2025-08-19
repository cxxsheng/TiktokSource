package X;

import android.content.Context;
import android.media.AudioRecord;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wEW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776970wEW implements InterfaceC1777000wEZ {
    public static final TokenCert LIZ = TokenCert.with("bpea-live_audiorecordchecker_check_audio_record");

    public static boolean LIZIZ(TokenCert tokenCert) {
        AudioRecord audioRecord;
        int minBufferSize;
        try {
            minBufferSize = AudioRecord.getMinBufferSize(44100, 3, 2);
            audioRecord = new AudioRecord(1, 44100, 3, 2, minBufferSize);
        } catch (Exception e) {
            e = e;
            audioRecord = null;
        }
        try {
            C671470QFi.LIZIZ(audioRecord, tokenCert);
            if (minBufferSize <= 0) {
                return false;
            }
            int i = audioRecord.read(new byte[minBufferSize], 0, minBufferSize);
            try {
                C671470QFi.LIZ(audioRecord, tokenCert);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AudioRecorderChecker", e2);
            }
            if (i <= 0) {
                return false;
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AudioRecorderChecker", e);
            if (audioRecord != null) {
                try {
                    C671470QFi.LIZ(audioRecord, tokenCert);
                    return false;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.co.per.che.aud26", "chaurecpe", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("AudioRecorderChecker", e4);
                    return false;
                }
            }
            return false;
        }
    }

    @Override // X.InterfaceC1777000wEZ
    public final boolean LIZ(Context context, String str) {
        return LIZIZ(LIZ);
    }
}
