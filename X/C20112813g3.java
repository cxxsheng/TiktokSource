package X;

import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;

/* renamed from: X.13g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20112813g3 implements ISimPlayer.IConfigSetter {
    public final ISimplifyPlayer LIZ;
    public InterfaceC1689710txm LIZIZ;
    public C13Z9 LIZJ;

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void mute() {
        this.LIZ.setVolume(0.0f, 0.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void unmute() {
        this.LIZ.setVolume(1.0f, 1.0f);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void setSdkReporterInfoFetcher(C13Z9 c13z9) {
        this.LIZJ = c13z9;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void setSdkReporterListener(InterfaceC1689710txm interfaceC1689710txm) {
        this.LIZIZ = interfaceC1689710txm;
    }

    public C20112813g3(ISimplifyPlayer iSimplifyPlayer) {
        this.LIZ = iSimplifyPlayer;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void clearSdkReporterListener(InterfaceC1689710txm interfaceC1689710txm) {
        if (interfaceC1689710txm == this.LIZIZ) {
            this.LIZIZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void configManualResolution(ManualResolution manualResolution) {
        this.LIZ.configManualResolution(manualResolution);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void configResolution(IResolution iResolution) {
        this.LIZ.configResolution(iResolution);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void setExternalLog(String str) {
        this.LIZ.setExternalLog(str);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public void setVolume(float f, float f2) {
        this.LIZ.setVolume(f, f2);
    }
}
