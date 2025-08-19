package X;

import android.media.AudioRecord;
import com.bytedance.bdp.service.plug.bpea.service.BdpBpeaServiceImpl;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777060wEf extends BdpBpeaServiceImpl implements BdpBpeaAudioService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService
    public final void releaseRecorder(AudioRecord audioRecord, String str) {
        TokenCert tokenCertWith;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (audioRecord != null) {
            try {
                AudioRecordEntry.Companion.release(audioRecord, tokenCertWith);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAudioServiceImpl", "releaseRecorder", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaAudioServiceImpl_releaseRecorder", tokenCertWith, e);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService
    public final void startRecording(AudioRecord audioRecord, String str) {
        TokenCert tokenCertWith;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (audioRecord != null) {
            try {
                AudioRecordEntry.Companion.startRecording(audioRecord, tokenCertWith);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAudioServiceImpl", "strec17", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaAudioServiceImpl_startRecording", tokenCertWith, e);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAudioService
    public final void stopRecording(AudioRecord audioRecord, String str) {
        TokenCert tokenCertWith;
        if (str != null) {
            tokenCertWith = TokenCert.Companion.with(str);
        } else {
            tokenCertWith = null;
        }
        if (audioRecord != null) {
            try {
                AudioRecordEntry.Companion.stop(audioRecord, tokenCertWith);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.bp.se.BdpBpeaAudioServiceImpl", "stopRecording", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                C1804870wxW.LIZ.onEvent("BdpBpeaAudioServiceImpl_stop", tokenCertWith, e);
            }
        }
    }
}
