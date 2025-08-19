package X;

import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CL9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CL9 {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inReplyLink ");
        sb.append(this.LIZ);
        sb.append(" inApplyLink ");
        sb.append(this.LIZIZ);
        sb.append(" inJoinLink ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkMonitor.LIZ("LinkState", "resetLinkState", reason, null, null, false, 120);
        this.LIZ.set(false);
        this.LIZIZ.set(false);
        this.LIZJ.set(false);
        this.LJ.set(false);
        this.LJFF.set(false);
        this.LIZLLL.set(false);
        this.LJI.set(false);
        this.LJII.set(false);
        this.LJIIIIZZ.set(false);
        this.LJIIIZ.set(false);
    }

    public final void LIZIZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setInApplyLink", StringBuilderCache.release(sb), null, null, false, 120);
        this.LIZIZ.set(z);
    }

    public final void LIZJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setInReplyLink", StringBuilderCache.release(sb), null, null, false, 120);
        this.LIZ.set(z);
    }

    public final void LIZLLL(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsApplyAutoLinkEarlyInitRtc", StringBuilderCache.release(sb), null, null, false, 120);
        this.LJI.set(z);
    }

    public final void LJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsApplyNormalEarlyInitRtc", StringBuilderCache.release(sb), null, null, false, 120);
        this.LJIIIZ.set(z);
    }

    public final void LJFF(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsCloseLink", StringBuilderCache.release(sb), null, null, false, 120);
        this.LIZLLL.set(z);
    }

    public final void LJI(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsJoinChannelFinish", StringBuilderCache.release(sb), null, null, false, 120);
        this.LJ.set(z);
    }

    public final void LJII(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsJoiningChannel", StringBuilderCache.release(sb), null, null, false, 120);
        this.LJFF.set(z);
    }

    public final void LJIIIIZZ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z);
        sb.append(" : ");
        sb.append(reason);
        LinkMonitor.LIZ("LinkState", "setIsReplyMergeJoinChannel", StringBuilderCache.release(sb), null, null, false, 120);
        this.LJII.set(z);
    }
}
