package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerStopInterceptorExperiments;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689620txd implements InterfaceC1689690txk {
    public DClientConfig a;
    public final InterfaceC1689630txe b;
    public final InterfaceC1689570txY c;
    public final InterfaceC1689640txf d;
    public final InterfaceC1689670txi e;

    @Override // X.InterfaceC1685720trL
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1689690txk
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJIJIL(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJIJL() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJIL() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJ() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJJ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final void LJJJJLI() {
    }

    @Override // X.InterfaceC1685720trL
    public final void LJJLIIJ() {
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJLJL() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJLJLLL(float f, int i) {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final void LJLLILLLL() {
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJZ() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLFFF() {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLIIII(int i, long j) {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final void LLIL() {
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLILII(Surface surface) {
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final void LLJ() {
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJJJL() {
        if (this.b.isPlaying()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptOnPause", "!isPlaying", null, 48);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLIIIILZ() {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptMute", "released", null, 48);
            return true;
        }
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLJILJIL() {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptUnMute", "released", null, 48);
            return true;
        }
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJIIL() {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptResume", "released", null, 48);
            return true;
        }
        if (this.b.isPlaying()) {
            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptResume", "isPlaying", null, 48);
            return true;
        }
        if (this.b.getPlayerState() == DPlayerState.STATE_IDLE) {
            DPlayerLogger dPlayerLogger3 = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptResume", "STATE_IDLE", null, 48);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJIILLIIL() {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptPause", "released", null, 48);
            return true;
        }
        if (!this.b.isPlaying() && !this.b.LJLJI()) {
            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not playing, state = ");
            sb.append(this.b.getPlayerState());
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DSimPlayerInterceptorInner", "interceptPause", StringBuilderCache.release(sb), null, 48);
            return true;
        }
        this.b.LLIIL(DPlayerState.STATE_PAUSED);
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJZZI() {
        boolean z;
        if (!this.b.isPlaying()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptOnResume", "!isPlaying", null, 48);
            return true;
        }
        InterfaceC1685040tqF interfaceC1685040tqFLLI = this.d.LLI();
        if (interfaceC1685040tqFLLI == null || !interfaceC1685040tqFLLI.LJJJJI()) {
            return false;
        }
        InterfaceC1685040tqF interfaceC1685040tqFLLI2 = this.d.LLI();
        if (interfaceC1685040tqFLLI2 != null) {
            interfaceC1685040tqFLLI2.LJJIIZ(false);
        }
        DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePauseWhenPlay, curSurface null = ");
        if (this.d.LJLILLLLZI() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DSimPlayerInterceptorInner", "interceptOnResume", StringBuilderCache.release(sb), null, 48);
        if (this.d.LJLILLLLZI() != null) {
            this.d.LLIILII(false);
            this.c.LLIZ();
            return true;
        }
        this.d.LLIILII(true);
        return true;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLILZIL() {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptStop", "released", null, 48);
            return true;
        }
        if (((Boolean) DPlayerStopInterceptorExperiments.LIZ.getValue()).booleanValue()) {
            if (!this.b.isPlaying()) {
                DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptStop", "!isPlaying", null, 48);
                return true;
            }
        } else if (!this.b.isPlaying() && !this.b.isPaused()) {
            DPlayerLogger dPlayerLogger3 = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptStop", "!isPlaying and !paused", null, 48);
            return true;
        }
        this.b.LLIIL(DPlayerState.STATE_STOPPED);
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLIIIJ() {
        boolean z;
        InterfaceC1685040tqF interfaceC1685040tqFLLI;
        IResolution resolution;
        if (!this.b.isPlaying()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptOnRenderFirstFrame", "!isPlaying", null, 48);
            this.c.LLIZ();
            return true;
        }
        InterfaceC1685040tqF interfaceC1685040tqFLLI2 = this.d.LLI();
        if (interfaceC1685040tqFLLI2 != null && interfaceC1685040tqFLLI2.getResolution() != null && (interfaceC1685040tqFLLI = this.d.LLI()) != null && (resolution = interfaceC1685040tqFLLI.getResolution()) != null) {
            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setResolution = ");
            sb.append(resolution);
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DSimPlayerInterceptorInner", "interceptOnRenderFirstFrame", StringBuilderCache.release(sb), null, 48);
            this.c.LJIL(resolution);
        }
        InterfaceC1685040tqF interfaceC1685040tqFLLI3 = this.d.LLI();
        if (interfaceC1685040tqFLLI3 == null || !interfaceC1685040tqFLLI3.LJJJJI()) {
            return false;
        }
        InterfaceC1685040tqF interfaceC1685040tqFLLI4 = this.d.LLI();
        if (interfaceC1685040tqFLLI4 != null) {
            interfaceC1685040tqFLLI4.LJJIIZ(false);
        }
        DPlayerLogger dPlayerLogger3 = DPlayerLogger.LIZ;
        DClientConfig dClientConfig2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enablePauseWhenPlay, curSurface null = ");
        if (this.d.LJLILLLLZI() == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig2, "DSimPlayerInterceptorInner", "interceptOnRenderFirstFrame", StringBuilderCache.release(sb2), null, 48);
        if (this.d.LJLILLLLZI() != null) {
            this.d.LLIILII(false);
            this.c.LLIZ();
            return true;
        }
        this.d.LLIILII(true);
        return true;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJIL(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        return false;
    }

    @Override // X.InterfaceC1685720trL
    public final void LJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJJZ(boolean z) {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptSetLoop", "released", null, 48);
            return true;
        }
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLIIIZ(InterfaceC1685040tqF playData) {
        Intrinsics.checkNotNullParameter(playData, "playData");
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIJ(this.a, "DSimPlayerInterceptorInner", "interceptPlay", "released", null, 48);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLILLL(float f) {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptSetSpeed", "released", null, 48);
            return true;
        }
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LLILZLL(float f) {
        if (this.b.isReleased()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DSimPlayerInterceptorInner", "interceptSeek", "released", null, 48);
            return true;
        }
        return !this.e.LJJLIIIIJ();
    }

    @Override // X.InterfaceC1689690txk
    public final boolean LJJJJL(long j, long j2) {
        if (!this.b.isPlaying()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJII(this.a, "DSimPlayerInterceptorInner", "interceptUnMute", "!isPlaying", null, 48);
            return true;
        }
        if (this.d.LLFZ()) {
            DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
            DPlayerLogger.LJII(this.a, "DSimPlayerInterceptorInner", "interceptUnMute", "isSeeking", null, 48);
            return true;
        }
        return false;
    }

    public C1689620txd(DClientConfig clientConfig, C1685050tqG stateHolder, InterfaceC1689570txY playerOperator, C1689600txb tempVarHolder, C1689490txQ playInfo) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(playerOperator, "playerOperator");
        Intrinsics.checkNotNullParameter(tempVarHolder, "tempVarHolder");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        this.a = clientConfig;
        this.b = stateHolder;
        this.c = playerOperator;
        this.d = tempVarHolder;
        this.e = playInfo;
    }
}
