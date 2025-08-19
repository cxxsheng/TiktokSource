package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0u7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695870u7i {
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("playlet");

    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null || aweme.seriesHighlight == null) {
            return false;
        }
        return true;
    }

    public static final long LIZIZ(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return seriesStatsStruct.currentEpisode;
        }
        return 1L;
    }

    public static final String LIZLLL(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        String str;
        if (aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || (str = seriesStructV2.seriesName) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0018 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x001f A[PHI: r3
      0x001f: PHI (r3v1 long) = (r3v0 long), (r3v3 long) binds: [B:18:0x001c, B:11:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            com.ss.ugc.aweme.SeriesStructV2 r1 = r6.seriesInfo
            if (r1 == 0) goto L19
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L1a
            long r3 = r0.updatedToEpisode
        Le:
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r1.stats
            if (r0 == 0) goto L1f
            long r1 = r0.totalEpisode
        L14:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L19
            r5 = 1
        L19:
            return r5
        L1a:
            r3 = 1
            if (r1 == 0) goto L1f
            goto Le
        L1f:
            r1 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1695870u7i.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
