package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363620lTp {
    public long LIZ;
    public PlayMode LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C1363620lTp(long j, PlayMode playMode) {
        this(j, playMode, R.color.TextPrimary);
    }

    public C1363620lTp(long j, PlayMode playMode, int i) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZ = j;
        this.LIZIZ = playMode;
        this.LIZJ = i;
    }
}
