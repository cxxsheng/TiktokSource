package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194621Ao5 {
    public static final TrackPlayable LIZIZ(C2194581Ao1 c2194581Ao1) {
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(c2194581Ao1, "<this>");
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (!(lunaOriginData instanceof TrackPlayable)) {
            return null;
        }
        return (TrackPlayable) lunaOriginData;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C2195451ApQ LIZ(com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.miniluna.idl.media.Track r5 = r8.getTrack()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = X.C2194571Ao0.LJII(r5)
            r7 = 0
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackPreview r0 = r5.getPreview()
            java.util.List r0 = r0.getBitRates()
            if (r0 == 0) goto L51
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo r0 = (com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo) r0
            X.1AvA r1 = com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality.Companion
            java.lang.String r0 = r0.getQuality()
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r0 = X.C2199011AvA.LIZ(r1, r0)
            if (r0 == 0) goto L26
            r3.add(r0)
            goto L26
        L42:
            java.util.Iterator r6 = r3.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L7a
            r4 = r7
        L4d:
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r4 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r4
            if (r4 != 0) goto Ld0
        L51:
            java.util.List r0 = r5.getBitRates()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L5e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo r0 = (com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo) r0
            X.1AvA r1 = com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality.Companion
            java.lang.String r0 = r0.getQuality()
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r0 = X.C2199011AvA.LIZ(r1, r0)
            if (r0 == 0) goto L5e
            r3.add(r0)
            goto L5e
        L7a:
            java.lang.Object r4 = r6.next()
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4d
            r3 = r4
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r3 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r3
        L87:
            java.lang.Object r2 = r6.next()
            r1 = r2
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r1 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r1
            int r0 = r3.compareTo(r1)
            if (r0 <= 0) goto L96
            r4 = r2
            r3 = r1
        L96:
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto L87
            goto L4d
        L9d:
            java.util.Iterator r4 = r3.iterator()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r7 = r4.next()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc9
            r3 = r7
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r3 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r3
        Lb4:
            java.lang.Object r2 = r4.next()
            r1 = r2
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r1 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r1
            int r0 = r3.compareTo(r1)
            if (r0 <= 0) goto Lc3
            r7 = r2
            r3 = r1
        Lc3:
            boolean r0 = r4.hasNext()
            if (r0 != 0) goto Lb4
        Lc9:
            r4 = r7
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r4 = (com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality) r4
            if (r4 != 0) goto Ld0
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r4 = com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality.UNKNOWN
        Ld0:
            boolean r0 = X.C2194571Ao0.LJII(r5)
            if (r0 == 0) goto Lf6
            com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackPreview r0 = r5.getPreview()
            java.util.List r0 = r0.getBitRates()
            if (r0 != 0) goto Le4
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Le4:
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r2 = X.C2194631Ao6.LIZ(r4, r0, r5)
        Le8:
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r1 = r8.getPreloadQuality()
            if (r1 != 0) goto Lff
            X.1ApQ r0 = new X.1ApQ
            X.101A r1 = com.ss.android.ugc.aweme.miniluna.idl.media.PreloadQualityDisableType.Companion
            r0.<init>(r2)
            return r0
        Lf6:
            java.util.List r0 = r5.getBitRates()
            com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality r2 = X.C2194631Ao6.LIZ(r4, r0, r5)
            goto Le8
        Lff:
            X.1ApQ r0 = new X.1ApQ
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194621Ao5.LIZ(com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable):X.1ApQ");
    }
}
