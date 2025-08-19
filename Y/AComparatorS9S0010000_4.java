package Y;

import X.C2215108fK;
import android.view.View;
import android.view.ViewGroup;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AComparatorS9S0010000_4 implements Comparator {
    public final int $t;
    public boolean z0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS9S0010000_4(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final int compare$0(AComparatorS9S0010000_4 aComparatorS9S0010000_4, Object obj, Object obj2) {
        int i;
        int i2;
        View view = (View) obj2;
        ViewGroup.LayoutParams layoutParams = ((View) obj).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout.LayoutParams");
        C2215108fK c2215108fK = (C2215108fK) layoutParams;
        if (aComparatorS9S0010000_4.z0) {
            i = c2215108fK.LIZIZ;
        } else {
            i = c2215108fK.LIZ;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout.LayoutParams");
        C2215108fK c2215108fK2 = (C2215108fK) layoutParams2;
        if (aComparatorS9S0010000_4.z0) {
            i2 = c2215108fK2.LIZIZ;
        } else {
            i2 = c2215108fK2.LIZ;
        }
        return i - i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int compare$1(Y.AComparatorS9S0010000_4 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r4 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r4
            boolean r0 = r3.z0
            r2 = 0
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L5c
            int r0 = r0.seriesRank
        L17:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r5 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r5
            boolean r0 = r3.z0
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L31
            int r2 = r0.seriesRank
        L31:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            int r0 = kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareValues(r1, r0)
            return r0
        L3a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L31
            int r2 = r0.rank
            goto L31
        L4b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r0.lvideoBrief
            if (r0 == 0) goto L5c
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L5c
            int r0 = r0.rank
            goto L17
        L5c:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AComparatorS9S0010000_4.compare$1(Y.AComparatorS9S0010000_4, java.lang.Object, java.lang.Object):int");
    }
}
