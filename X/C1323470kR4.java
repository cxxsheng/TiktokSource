package X;

import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323470kR4 implements IPlayListener {
    public final String a;
    public final ArrayList<IECPlayListener> b;
    public final ArrayList<OnUIPlayListener> c;

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final /* synthetic */ void onPreRenderReady(String str) {
        OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    public C1323470kR4() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECComposePlayListener");
        sb.append(hashCode());
        this.a = StringBuilderCache.release(sb);
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
    }

    public final void LIZ(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.b.contains(listener)) {
            ECALogService.INSTANCE.logWARN(this.a, "Add listener which has already existed in list.");
        } else {
            this.b.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayProgressChange(float f) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        Iterator<OnUIPlayListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onRetryOnError(mediaError);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetryOnError, ");
        sb.append(mediaError);
        eCALogService.logERROR(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBuffering(boolean z) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(z);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onBuffering(z);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering, ");
        sb.append(z);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onDecoderBuffering(boolean z) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(z);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onDecoderBuffering(z);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDecoderBuffering, ");
        sb.append(z);
        eCALogService.logINFO(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPausePlay(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPausePlay(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompleted(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayCompleted(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayCompletedFirstTime(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompletedFirstTime, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r1
      0x0025: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:10:0x001a, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayFailed(com.ss.android.ugc.playerkit.model.MediaError r6) {
        /*
            r5 = this;
            java.util.ArrayList<com.bytedance.android.shopping.api.video.IECPlayListener> r0 = r5.b
            java.util.Iterator r3 = r0.iterator()
        L6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L28
            java.lang.Object r2 = r3.next()
            com.bytedance.android.shopping.api.video.IECPlayListener r2 = (com.bytedance.android.shopping.api.video.IECPlayListener) r2
            if (r6 == 0) goto L18
            java.lang.String r1 = r6.sourceId
            if (r1 != 0) goto L25
        L18:
            java.lang.String r1 = ""
            if (r6 != 0) goto L25
            r0 = -1
        L1d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.onPlayFailed(r1, r0)
            goto L6
        L25:
            int r0 = r6.errorCode
            goto L1d
        L28:
            java.util.ArrayList<com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener> r0 = r5.c
            java.util.Iterator r1 = r0.iterator()
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r0 = (com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener) r0
            r0.onPlayFailed(r6)
            goto L2e
        L3e:
            com.bytedance.android.ec.sdk.helper.ECALogService r4 = com.bytedance.android.ec.sdk.helper.ECALogService.INSTANCE
            java.lang.String r3 = r5.a
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onPlayFailed, "
            r2.append(r0)
            r1 = 0
            if (r6 == 0) goto L6b
            java.lang.String r0 = r6.sourceId
        L50:
            r2.append(r0)
            java.lang.String r0 = ", "
            r2.append(r0)
            if (r6 == 0) goto L60
            int r0 = r6.errorCode
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L60:
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.logERROR(r3, r0)
            return
        L6b:
            r0 = r1
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1323470kR4.onPlayFailed(com.ss.android.ugc.playerkit.model.MediaError):void");
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayPause(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayPause(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayPause(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPause, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayPrepare(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepare(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayPrepare(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPrepare, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayRelease(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayRelease(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayRelease(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayRelease, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayStop(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayStop(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlaying(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlaying(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlaying(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPreparePlay(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPreparePlay(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreparePlay, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onResumePlay(String str) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onResumePlay(str);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay, ");
        sb.append(str);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onCompleteLoaded(str, z);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onCompleteLoaded(str, z);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompleteLoaded, ");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(str);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            OnUIPlayListener next = it2.next();
            next.onRenderFirstFrame(str, playerFirstFrameEvent);
            next.onRenderFirstFrame(playerFirstFrameEvent);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame, ");
        sb.append(str);
        sb.append(", ");
        sb.append(playerFirstFrameEvent);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onSeekEnd(str, z);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekStart, ");
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBuffering(String str, boolean z) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(str, z);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onBuffering(str, z);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering, ");
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(str, jSONObject);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayStop(str, jSONObject);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop, ");
        sb.append(str);
        sb.append(", ");
        sb.append(jSONObject);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekStart(String str, int i, float f) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onSeekStart(str, i, f);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onSeekStart(str, i, f);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekStart, ");
        sb.append(str);
        sb.append(", ");
        sb.append(f);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        Iterator<IECPlayListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(str, i, i2);
        }
        Iterator<OnUIPlayListener> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().onVideoSizeChanged(str, i, i2);
        }
        ECALogService eCALogService = ECALogService.INSTANCE;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged, ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        eCALogService.logINFO(str2, StringBuilderCache.release(sb));
    }
}
