package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942180aW5 implements InterfaceC942190aW6 {
    public final DClientConfig a;
    public final CopyOnWriteArraySet<InterfaceC942190aW6> b;

    @Override // X.InterfaceC942190aW6
    public final void LJJIJL() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onPlayResume", "live onPlayResume", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJIJL();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onLiveEnd() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onLiveEnd", "live onLiveEnd", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onLiveEnd();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlay() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onPlay", "live onPlay", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlay();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlayCompleted() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onPlayCompleted", "live onPlayCompleted", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onRenderFirstFrame() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onRenderFirstFrame", "live onRenderFirstFrame", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayEnd() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onReplayFreePlayEnd", "live onReplayFreePlayEnd", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onReplayFreePlayEnd();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayStart() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onReplayFreePlayStart", "live onReplayFreePlayStart", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onReplayFreePlayStart();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayHasFullRight() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onReplayHasFullRight", "live onReplayHasFullRight", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onReplayHasFullRight();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onStallStart() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onStallStart", "onStallStart", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onStallStart();
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onStopped() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DPlayerLogger.LJIIIIZZ(this.a, "OLiveListenerDispatcher", "onStopped", "live onStopped", null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onStopped();
        }
    }

    public C942180aW5(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC942190aW6
    public final void LIZIZ(Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(size, "size");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live onVideoSizeChange, size = ");
        sb.append(size);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OLiveListenerDispatcher", "onVideoSizeChange", StringBuilderCache.release(sb), null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(size);
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onPlayFailed(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live onPlayFailed, msg = ");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OLiveListenerDispatcher", "onPlayFailed", StringBuilderCache.release(sb), null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(str);
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onReplayFreePlayCountDown(long j) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live onReplayFreePlayCountDown ");
        sb.append(j);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OLiveListenerDispatcher", "onReplayFreePlayCountDown", StringBuilderCache.release(sb), null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onReplayFreePlayCountDown(j);
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void onSeiUpdate(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live onSeiUpdate ");
        sb.append(sei);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OLiveListenerDispatcher", "onSeiUpdate", StringBuilderCache.release(sb), null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onSeiUpdate(sei);
        }
    }

    @Override // X.InterfaceC942190aW6
    public final void LIZ(int i, int i2) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live onReplayProgress, current = ");
        sb.append(i);
        sb.append(", duration = ");
        sb.append(i2);
        DPlayerLogger.LJII(dClientConfig, "OLiveListenerDispatcher", "onReplayProgress", StringBuilderCache.release(sb), null, 48);
        Iterator<InterfaceC942190aW6> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, i2);
        }
    }
}
