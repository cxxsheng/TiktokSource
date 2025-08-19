package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YSU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YSU {
    public final HashMap<String, Pair<Aweme, InterfaceC1684230tow>> LIZ = new HashMap<>();
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public String LIZLLL = "";
    public final C0YST LJ = new InterfaceC1689750txq() { // from class: X.0YST
        @Override // X.InterfaceC1689750txq
        public final void LJIILL() {
        }

        @Override // X.InterfaceC1689750txq
        public final void LJIJ() {
        }

        @Override // X.InterfaceC1689750txq
        public final void LJJZZIII(boolean z) {
        }

        @Override // X.InterfaceC1689750txq
        public final void LJLLJ(float f) {
        }

        @Override // X.InterfaceC1689750txq
        public final void LJLLLLLL(float f, int i) {
        }

        @Override // X.InterfaceC1689750txq
        public final void LLILZ(long j, long j2) {
        }

        @Override // X.InterfaceC1689750txq
        public final void O0(BarrageMaskData barrageMaskData) {
        }

        @Override // X.InterfaceC1689750txq
        public final void X0() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // X.InterfaceC1689750txq
        public final void j1() {
        }

        @Override // X.InterfaceC1689750txq
        public final void jr(int i, long j) {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPause() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPlayCompleted() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPlayStop() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPreRenderReady(String str) {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        }

        @Override // X.InterfaceC1689750txq
        public final void onPrepared() {
        }

        @Override // X.InterfaceC1689750txq
        public final void onPreparing() {
        }

        @Override // X.InterfaceC1689750txq
        public final void onRenderFirstFrame() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // X.InterfaceC1689750txq
        public final void onReplay() {
        }

        @Override // X.InterfaceC1689750txq
        public final void onResume() {
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        @Override // X.InterfaceC1689750txq
        public final void Ya(DPlayerState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
        
            if (r6 <= r16) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
        
            if (r16 < r7.LIZIZ) goto L46;
         */
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPlayProgressChange(java.lang.String r15, long r16, long r18) {
            /*
                r14 = this;
                X.0YSU r0 = r14.a
                java.util.HashMap<java.lang.String, kotlin.Pair<com.ss.android.ugc.aweme.feed.model.Aweme, X.0tow>> r1 = r0.LIZ
                java.lang.String r0 = r0.LIZLLL
                java.lang.Object r0 = r1.get(r0)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 == 0) goto L62
                java.lang.Object r0 = r0.getFirst()
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                if (r0 == 0) goto L62
                java.lang.Integer r0 = r0.duration
                if (r0 == 0) goto L62
                int r4 = r0.intValue()
                X.0YSU r7 = r14.a
                r7.getClass()
                int r5 = r7.LIZJ
                long r0 = (long) r5
                long r12 = r0 - r16
                r10 = 0
                int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r2 > 0) goto Lc0
                r8 = 301(0x12d, double:1.487E-321)
                int r2 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
                if (r2 >= 0) goto Lc0
                r2 = 1
            L35:
                r3 = 100
                r8 = 1120403456(0x42c80000, float:100.0)
                if (r2 == 0) goto L63
                java.util.HashMap<java.lang.String, kotlin.Pair<com.ss.android.ugc.aweme.feed.model.Aweme, X.0tow>> r1 = r7.LIZ
                java.lang.String r0 = r7.LIZLLL
                java.lang.Object r0 = r1.get(r0)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 == 0) goto L62
                java.lang.Object r0 = r0.getSecond()
                X.0tow r0 = (X.InterfaceC1684230tow) r0
                if (r0 == 0) goto L62
                X.09DR r2 = r0.getPlayer()
                if (r2 == 0) goto L62
                X.0YSU r0 = r14.a
                int r0 = r0.LIZIZ
                float r1 = (float) r0
                float r1 = r1 + r8
                float r0 = (float) r4
                float r1 = r1 / r0
                float r0 = (float) r3
                float r1 = r1 * r0
                r2.seek(r1)
            L62:
                return
            L63:
                if (r5 <= 0) goto Lab
                int r6 = r7.LIZIZ
                int r2 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
                if (r2 > 0) goto Lb4
                long r0 = (long) r6
                int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
                if (r2 > 0) goto Lb4
            L70:
                int r0 = r7.LIZIZ
                if (r0 <= 0) goto L62
                if (r5 >= 0) goto L62
                long r1 = (long) r4
                long r1 = r1 - r16
                int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                if (r0 > 0) goto L62
                r5 = 901(0x385, double:4.45E-321)
                int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r0 >= 0) goto L62
                java.util.HashMap<java.lang.String, kotlin.Pair<com.ss.android.ugc.aweme.feed.model.Aweme, X.0tow>> r1 = r7.LIZ
                java.lang.String r0 = r7.LIZLLL
                java.lang.Object r0 = r1.get(r0)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 == 0) goto L62
                java.lang.Object r0 = r0.getSecond()
                X.0tow r0 = (X.InterfaceC1684230tow) r0
                if (r0 == 0) goto L62
                X.09DR r2 = r0.getPlayer()
                if (r2 == 0) goto L62
                X.0YSU r0 = r14.a
                int r0 = r0.LIZIZ
                float r1 = (float) r0
                float r1 = r1 + r8
                float r0 = (float) r4
                float r1 = r1 / r0
                float r0 = (float) r3
                float r1 = r1 * r0
                r2.seek(r1)
                return
            Lab:
                if (r5 >= 0) goto L70
                int r0 = r7.LIZIZ
                long r1 = (long) r0
                int r0 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
                if (r0 >= 0) goto L70
            Lb4:
                com.ss.android.ugc.aweme.ml.video.chapter.ChapterService$Companion r0 = com.ss.android.ugc.aweme.ml.video.chapter.ChapterService.Companion
                com.ss.android.ugc.aweme.ml.video.chapter.ChapterService r1 = r0.get()
                java.lang.String r0 = "other"
                r1.LIZJ(r0)
                return
            Lc0:
                r2 = 0
                goto L35
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0YST.onPlayProgressChange(java.lang.String, long, long):void");
        }
    };

    public final void LIZ() {
        InterfaceC1684230tow second;
        C09DR player;
        Pair<Aweme, InterfaceC1684230tow> pair = this.LIZ.get(this.LIZLLL);
        if (pair != null && (second = pair.getSecond()) != null && (player = second.getPlayer()) != null) {
            player.LLJIJIL(this.LJ);
        }
        this.LIZIZ = -1;
        this.LIZJ = -1;
        this.LIZLLL = "";
    }

    public final Triple<Aweme, Integer, Integer> LIZIZ() {
        Pair<Aweme, InterfaceC1684230tow> pair;
        String str = this.LIZLLL;
        if (str == null || (pair = this.LIZ.get(str)) == null) {
            return null;
        }
        return new Triple<>(pair.getFirst(), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ));
    }

    public final void LIZJ(int i, int i2, String str) {
        InterfaceC1684230tow second;
        C09DR player;
        if (str == null || !this.LIZ.containsKey(str)) {
            return;
        }
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        Pair<Aweme, InterfaceC1684230tow> pair = this.LIZ.get(str);
        if (pair != null && (second = pair.getSecond()) != null && (player = second.getPlayer()) != null) {
            player.LJLZ(this.LJ);
        }
    }
}
