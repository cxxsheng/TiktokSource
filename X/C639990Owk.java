package X;

import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0Owk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639990Owk {
    public IRecorderManager LIZ;
    public IInputAudioStream LIZIZ;
    public IAudioDeviceControl.IAudioTrack LIZJ;

    public C639990Owk(C639920Owd c639920Owd, String str, int i, int i2) {
        if (!c639920Owd.LJII) {
            AVLog.iow("InteractAudioSink", "Using livecore audio capture, should use livecore audio play too.");
            IInputAudioStream iInputAudioStreamCreateInputAudioStream = c639920Owd.LIZ().createInputAudioStream();
            this.LIZIZ = iInputAudioStreamCreateInputAudioStream;
            if (iInputAudioStreamCreateInputAudioStream == null) {
                AVLog.iow("InteractAudioSink", "mOutAudioStream is null, maybe LiveStream is being released.");
                return;
            }
            iInputAudioStreamCreateInputAudioStream.start();
            IRecorderManager recorderMgr = c639920Owd.LIZ().getRecorderMgr();
            this.LIZ = recorderMgr;
            recorderMgr.addAudioTrack(this.LIZIZ.getAudioTrack());
            IAudioDeviceControl audioDeviceControl = c639920Owd.LIZ().getAudioDeviceControl();
            if (audioDeviceControl != null) {
                IAudioDeviceControl.IAudioTrack iAudioTrackCreateTrack = audioDeviceControl.createTrack(str, i, i2, 16);
                this.LIZJ = iAudioTrackCreateTrack;
                if (iAudioTrackCreateTrack != null) {
                    iAudioTrackCreateTrack.setVolume(1.0f);
                    this.LIZJ.setAudioTrack(this.LIZIZ.getAudioTrack());
                    this.LIZJ.setQuirks(2L);
                }
                c639920Owd.LIZ().startAudioPlayer();
            }
        }
    }
}
