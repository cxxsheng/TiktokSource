package Y;

import X.C0G7Y;
import X.C0GNZ;
import X.C0GRV;
import X.C0GYV;
import X.C411780FyX;
import X.C419060GOn;
import X.C421110GWk;
import X.C429090GlM;
import X.InterfaceC429660GmH;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes2.dex */
public class AComparatorS63S0000000_9 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            case 8:
                return compare$8(this, t2, t3);
            case 9:
                return compare$9(this, t2, t3);
            case 10:
                return compare$10(this, t2, t3);
            case 11:
                return compare$11(this, t2, t3);
            case 12:
                return compare$12(this, t2, t3);
            case 13:
                return compare$13(this, t2, t3);
            case 14:
                return compare$14(this, t2, t3);
            case 15:
                return compare$15(this, t2, t3);
            case 16:
                return compare$16(this, t2, t3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, t2, t3);
            case 18:
                return compare$18(this, t2, t3);
            case 19:
                return compare$19(this, t2, t3);
            case 20:
                return compare$20(this, t2, t3);
            case 21:
                return compare$21(this, t2, t3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return compare$22(this, t2, t3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return compare$23(this, t2, t3);
            case 24:
                return compare$24(this, t2, t3);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return compare$25(this, t2, t3);
            case 26:
                return compare$26(this, t2, t3);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return compare$27(this, t2, t3);
            case 28:
                return compare$28(this, t2, t3);
            case 29:
                return compare$29(this, t2, t3);
            case 30:
                return compare$30(this, t2, t3);
            case 31:
                return compare$31(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS63S0000000_9(int i) {
        this.$t = i;
    }

    public static final int compare$4(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C421110GWk) obj).LIZIZ, ((C421110GWk) obj2).LIZIZ);
    }

    public static final int compare$5(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C421110GWk) obj).LIZIZ, ((C421110GWk) obj2).LIZIZ);
    }

    public static final int compare$0(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((LocalAigcResource) obj).getIndex(), ((LocalAigcResource) obj2).getIndex());
    }

    public static final int compare$1(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct = ((Aweme) obj2).chanFeedVideo;
        String str2 = null;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        ChanFeedVideoStruct chanFeedVideoStruct2 = ((Aweme) obj).chanFeedVideo;
        if (chanFeedVideoStruct2 != null) {
            str2 = chanFeedVideoStruct2.type;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(str, str2);
    }

    public static final int compare$10(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((AigcGenerationStruct) obj2).getCreateTimeImpl(), ((AigcGenerationStruct) obj).getCreateTimeImpl());
    }

    public static final int compare$11(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0GNZ) obj).LIZIZ), Long.valueOf(((C0GNZ) obj2).LIZIZ));
    }

    public static final int compare$12(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0GNZ) obj).LIZIZ), Long.valueOf(((C0GNZ) obj2).LIZIZ));
    }

    public static final int compare$13(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((ChapterDetail) obj).getTimestamp()), Long.valueOf(((ChapterDetail) obj2).getTimestamp()));
    }

    public static final int compare$14(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$15(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0G7Y) obj2).LIZJ), Integer.valueOf(((C0G7Y) obj).LIZJ));
    }

    public static final int compare$16(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0G7Y) obj2).LIZJ), Integer.valueOf(((C0G7Y) obj).LIZJ));
    }

    public static final int compare$17(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C429090GlM) obj).LIZJ), Integer.valueOf(((C429090GlM) obj2).LIZJ));
    }

    public static final int compare$18(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BriefAwemeDraft) obj2).LIZLLL()), Long.valueOf(((BriefAwemeDraft) obj).LIZLLL()));
    }

    public static final int compare$19(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C411780FyX) obj).LIZLLL()), Integer.valueOf(((C411780FyX) obj2).LIZLLL()));
    }

    public static final int compare$20(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ((Integer) ((Map.Entry) obj).getValue()).intValue() - ((Integer) ((Map.Entry) obj2).getValue()).intValue();
    }

    public static final int compare$21(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return (int) (((Long) ((Map.Entry) obj2).getValue()).longValue() - ((Long) ((Map.Entry) obj).getValue()).longValue());
    }

    public static final int compare$22(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$23(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$24(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$25(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$26(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$27(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$28(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$29(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$3(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0GYV) obj).LIZIZ()), Integer.valueOf(((C0GYV) obj2).LIZIZ()));
    }

    public static final int compare$30(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC429660GmH) obj2).getPriority().LIZ), Integer.valueOf(((InterfaceC429660GmH) obj).getPriority().LIZ));
    }

    public static final int compare$6(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0GRV) obj).LIZLLL), Long.valueOf(((C0GRV) obj2).LIZLLL));
    }

    public static final int compare$7(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C419060GOn) obj2).LIZ.getCreateTimeImpl(), ((C419060GOn) obj).LIZ.getCreateTimeImpl());
    }

    public static final int compare$8(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C419060GOn) obj2).LIZ.getCreateTimeImpl(), ((C419060GOn) obj).LIZ.getCreateTimeImpl());
    }

    public static final int compare$9(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C419060GOn) obj2).LIZ.getCreateTimeImpl(), ((C419060GOn) obj).LIZ.getCreateTimeImpl());
    }

    public static final int compare$31(AComparatorS63S0000000_9 aComparatorS63S0000000_9, Object obj, Object obj2) {
        long j;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        Aweme aweme = (Aweme) obj;
        SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
        long j2 = 0;
        if (seriesPlayDetailInfo != null) {
            j = seriesPlayDetailInfo.seriesAwemeIndex;
        } else {
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                j = seriesStatsStruct.currentEpisode;
            } else {
                j = 0;
            }
        }
        Long lValueOf = Long.valueOf(j);
        Aweme aweme2 = (Aweme) obj2;
        SeriesPlayDetailInfo seriesPlayDetailInfo2 = aweme2.seriesPlayInfo;
        if (seriesPlayDetailInfo2 != null) {
            j2 = seriesPlayDetailInfo2.seriesAwemeIndex;
        } else {
            SeriesStructV2 seriesStructV22 = aweme2.seriesInfo;
            if (seriesStructV22 != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
                j2 = seriesStatsStruct2.currentEpisode;
            }
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int compare$2(Y.AComparatorS63S0000000_9 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            r0 = 0
            if (r4 == 0) goto L7
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r4.seriesPlayInfo
        L7:
            r1 = 0
            if (r0 == 0) goto L3d
            if (r4 == 0) goto L4a
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r4.seriesPlayInfo
            if (r0 == 0) goto L4a
            long r3 = r0.seriesAwemeIndex
        L13:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            if (r5 == 0) goto L27
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r5.seriesPlayInfo
            if (r0 == 0) goto L30
            if (r5 == 0) goto L27
            com.ss.ugc.aweme.SeriesPlayDetailInfo r0 = r5.seriesPlayInfo
            if (r0 == 0) goto L27
            long r1 = r0.seriesAwemeIndex
        L27:
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            int r0 = kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareValues(r3, r0)
            return r0
        L30:
            if (r5 == 0) goto L27
            com.ss.ugc.aweme.SeriesStructV2 r0 = r5.seriesInfo
            if (r0 == 0) goto L27
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L27
            long r1 = r0.currentEpisode
            goto L27
        L3d:
            if (r4 == 0) goto L4a
            com.ss.ugc.aweme.SeriesStructV2 r0 = r4.seriesInfo
            if (r0 == 0) goto L4a
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L4a
            long r3 = r0.currentEpisode
            goto L13
        L4a:
            r3 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AComparatorS63S0000000_9.compare$2(Y.AComparatorS63S0000000_9, java.lang.Object, java.lang.Object):int");
    }
}
