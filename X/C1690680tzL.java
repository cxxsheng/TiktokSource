package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690680tzL {
    public ISimPlayer LIZ;

    public final void LIZ() {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("s_simplayer_id = ");
        sb.append(Integer.toHexString(this.LIZ.hashCode()));
        DPlayerLogger.LJIIIZ("DFeedSimPlayerManager", "pause", StringBuilderCache.release(sb), null, null, null);
        this.LIZ.pause();
    }

    public C1690680tzL(ISimPlayer simPlayer) {
        Intrinsics.checkNotNullParameter(simPlayer, "simPlayer");
        this.LIZ = simPlayer;
    }
}
