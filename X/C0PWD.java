package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWD {
    public final long LIZ;
    public final MusicPanel LIZIZ;
    public final List<C652880PcR> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PWD) {
            return CheckNpe.checkEqual(((C0PWD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvRoomLyricsStateMachineConfig$SingStateSnapshot:%s,%s,%s", LIZIZ());
    }

    public C0PWD(long j, MusicPanel currentMusic, List<C652880PcR> currentLyricsLines) {
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        Intrinsics.checkNotNullParameter(currentLyricsLines, "currentLyricsLines");
        this.LIZ = j;
        this.LIZIZ = currentMusic;
        this.LIZJ = currentLyricsLines;
    }

    public static C0PWD LIZ(C0PWD c0pwd, long j, MusicPanel currentMusic, int i) {
        List<C652880PcR> currentLyricsLines;
        if ((i & 1) != 0) {
            j = c0pwd.LIZ;
        }
        if ((i & 2) != 0) {
            currentMusic = c0pwd.LIZIZ;
        }
        if ((i & 4) != 0) {
            currentLyricsLines = c0pwd.LIZJ;
        } else {
            currentLyricsLines = null;
        }
        c0pwd.getClass();
        Intrinsics.checkNotNullParameter(currentMusic, "currentMusic");
        Intrinsics.checkNotNullParameter(currentLyricsLines, "currentLyricsLines");
        return new C0PWD(j, currentMusic, currentLyricsLines);
    }
}
