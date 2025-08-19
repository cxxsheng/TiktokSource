package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674910tZu {
    public final InterfaceC1674860tZp LIZ;

    public final void LIZ() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.LIZJ();
        }
    }

    public final void LIZIZ() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.pause();
        }
    }

    public final void LIZJ() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.play();
        }
    }

    public final void LIZLLL() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.release();
        }
    }

    public final void LJIIIZ() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.stop();
        }
    }

    public C1674910tZu(InterfaceC1674860tZp interfaceC1674860tZp) {
        this.LIZ = interfaceC1674860tZp;
    }

    public final void LJ(float f) {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.seek(f);
        }
    }

    public final void LJFF(boolean z) {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.setLoop(z);
        }
    }

    public final void LJI(boolean z) {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.setMute(z);
        }
    }

    public final void LJIIIIZZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.LIZ(type);
        }
    }

    public final void LJII(final C1682900tmn listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1674860tZp interfaceC1674860tZp = this.LIZ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.LIZIZ(new InterfaceC1678060tez() { // from class: X.0tmp
                @Override // X.InterfaceC1678060tez
                public final void onItemSelected(int i) {
                    listener.LIZ();
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayPause(String str) {
                    listener.onPlayPause(str);
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayPrepare(String str) {
                    listener.LJIJJ();
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayStop(String str) {
                    listener.onPlayStop(str);
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlaying(String str) {
                    listener.onPlaying(str);
                }

                @Override // X.InterfaceC1678060tez
                public final void onBuffering(String str, boolean z) {
                    listener.onBuffering();
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayCompleted(String str, int i) {
                    listener.onPlayCompleted(str);
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayProgressChange(String str, long j, long j2) {
                    listener.onPlayProgressChange(str, j, j2);
                }
            });
        }
    }
}
