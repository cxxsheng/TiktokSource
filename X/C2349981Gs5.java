package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.player.MusicPlayerImpl;

/* renamed from: X.1Gs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349981Gs5 implements InterfaceC2350051GsC {
    public final /* synthetic */ InterfaceC2350051GsC LIZ;
    public final /* synthetic */ MusicPlayerImpl LIZIZ;

    public C2349981Gs5(InterfaceC2350051GsC interfaceC2350051GsC, MusicPlayerImpl musicPlayerImpl) {
        this.LIZ = interfaceC2350051GsC;
        this.LIZIZ = musicPlayerImpl;
    }

    @Override // X.InterfaceC2350051GsC
    public final void LIZ(long j, boolean z) {
        SeekState seekState;
        InterfaceC2350051GsC interfaceC2350051GsC = this.LIZ;
        if (interfaceC2350051GsC != null) {
            interfaceC2350051GsC.LIZ(j, z);
        }
        InterfaceC2349921Grz interfaceC2349921Grz = this.LIZIZ.LIZIZ;
        if (z) {
            seekState = SeekState.SEEK_SUCCESS;
        } else {
            seekState = SeekState.SEEK_FAILED;
        }
        interfaceC2349921Grz.LJIIL(seekState);
    }
}
