package X;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.0tzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690700tzN implements InterfaceC1664750tJW {
    public final ISimPlayer.IConfigSetter LIZ;

    @Override // X.InterfaceC1664750tJW
    public final void mute() {
        ISimPlayer.IConfigSetter iConfigSetter = this.LIZ;
        if (iConfigSetter != null) {
            iConfigSetter.mute();
        }
    }

    @Override // X.InterfaceC1664750tJW
    public final void unmute() {
        ISimPlayer.IConfigSetter iConfigSetter = this.LIZ;
        if (iConfigSetter != null) {
            iConfigSetter.unmute();
        }
    }

    public C1690700tzN(ISimPlayer.IConfigSetter iConfigSetter) {
        this.LIZ = iConfigSetter;
    }

    @Override // X.InterfaceC1664750tJW
    public final void configResolution(IResolution iResolution) {
        ISimPlayer.IConfigSetter iConfigSetter = this.LIZ;
        if (iConfigSetter != null) {
            iConfigSetter.configResolution(iResolution);
        }
    }

    @Override // X.InterfaceC1664750tJW
    public final void setVolume(float f, float f2) {
        ISimPlayer.IConfigSetter iConfigSetter = this.LIZ;
        if (iConfigSetter != null) {
            iConfigSetter.setVolume(f, f2);
        }
    }
}
