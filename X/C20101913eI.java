package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.video.simplayer.KeepState;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.13eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20101913eI extends C20073213Zf {
    public final Handler LIZJ;

    @Override // X.C20073213Zf, com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final void LJFF() {
        this.LIZJ.post(new Runnable() { // from class: X.13eK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                super/*X.13Zf*/.LJFF();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final void startSamplePlayProgress() {
        this.LIZJ.post(new Runnable() { // from class: X.13eL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider*/.startSamplePlayProgress();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final void stopSamplePlayProgress() {
        this.LIZJ.post(new Runnable() { // from class: X.13eN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider*/.stopSamplePlayProgress();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final void LIZIZ(final int i) {
        this.LIZJ.post(new Runnable() { // from class: X.13eM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider*/.LIZIZ(i);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20101913eI(ISimplifyPlayer player, TTAsyncSimPlayer simPlayer, KeepState keepState, TransmitHandler workHandler) {
        super(player, simPlayer, keepState);
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(simPlayer, "simPlayer");
        Intrinsics.checkNotNullParameter(keepState, "keepState");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        this.LIZJ = workHandler;
    }
}
