package X;

import com.ss.avframework.player.IAVPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P8U, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P8U implements InterfaceC2350791GtO {
    public final IAVPlayer LIZ;

    @Override // X.InterfaceC2350791GtO
    public final void prepareAsync() {
        this.LIZ.prepareAsync();
    }

    @Override // X.InterfaceC2350791GtO
    public final void release() {
        this.LIZ.release();
    }

    @Override // X.InterfaceC2350791GtO
    public final void start() {
        this.LIZ.start();
    }

    @Override // X.InterfaceC2350791GtO
    public final void stop() {
        this.LIZ.stop();
    }

    @Override // X.InterfaceC2350791GtO
    public final void setDataSource(String str) {
        this.LIZ.setDataSource(null, str);
    }

    public C0P8U(IAVPlayer avPlayer) {
        Intrinsics.checkNotNullParameter(avPlayer, "avPlayer");
        this.LIZ = avPlayer;
    }

    @Override // X.InterfaceC2350791GtO
    public final void LIZ(final C2350771GtM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.setEventListener(new IAVPlayer.EventListener() { // from class: X.0P8W
            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onPause(IAVPlayer iAVPlayer, int i) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onProgress(IAVPlayer iAVPlayer, long j) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onSeeked(IAVPlayer iAVPlayer, long j, boolean z) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onStarted(IAVPlayer iAVPlayer, int i) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onStop(IAVPlayer iAVPlayer, int i) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onCompletion(IAVPlayer iAVPlayer) {
                listener.onCompletion();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onPrepared(IAVPlayer iAVPlayer, int i) {
                listener.onPrepared();
            }
        });
        this.LIZ.setErrorListener(new IAVPlayer.ErrorListener() { // from class: X.0P8V
            @Override // com.ss.avframework.player.IAVPlayer.ErrorListener
            public final void onError(IAVPlayer iAVPlayer, int i, Exception exc) {
                C0P8X c0p8x = listener;
                Intrinsics.checkNotNull(exc);
                c0p8x.onError(exc);
            }
        });
    }
}
