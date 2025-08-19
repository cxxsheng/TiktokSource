package Y;

import X.C0G0D;
import X.C13NO;
import X.C13P1;
import X.C14ID;
import X.C14LD;
import X.C1D7I;
import X.C20030613Iv;
import X.C20036313La;
import X.InterfaceC20067413Wz;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.ttvideoengine.model.VideoInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes36.dex */
public class AComparatorS90S0000000_40 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            case 7:
                return compare$7(this, obj, obj2);
            case 8:
                return compare$8(this, obj, obj2);
            case 9:
                return compare$9(this, obj, obj2);
            case 10:
                return compare$10(this, obj, obj2);
            case 11:
                return compare$11(this, obj, obj2);
            case 12:
                return compare$12(this, obj, obj2);
            case 13:
                return compare$13(this, obj, obj2);
            case 14:
                return compare$14(this, obj, obj2);
            case 15:
                return compare$15(this, obj, obj2);
            case 16:
                return compare$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS90S0000000_40(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((C13P1) obj).LIZIZ.compareTo(((C13P1) obj2).LIZIZ);
    }

    public static final int compare$4(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((VideoInfo) obj).getValueInt(3) - ((VideoInfo) obj2).getValueInt(3);
    }

    public static final int compare$7(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((SimBitRate) obj2).getBitRate() - ((SimBitRate) obj).getBitRate();
    }

    public static final int compare$8(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((SimBitRate) obj2).getBitRate() - ((SimBitRate) obj).getBitRate();
    }

    public static final int compare$9(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((VideoInfo) obj).getValueInt(3) - ((VideoInfo) obj2).getValueInt(3);
    }

    public static final int compare$10(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C13NO) obj2).getBitRate()), Integer.valueOf(((C13NO) obj).getBitRate()));
    }

    public static final int compare$11(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C20030613Iv) obj).LIZIZ.getOrder()), Integer.valueOf(((C20030613Iv) obj2).LIZIZ.getOrder()));
    }

    public static final int compare$12(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C20030613Iv) obj).LIZIZ.getOrder()), Integer.valueOf(((C20030613Iv) obj2).LIZIZ.getOrder()));
    }

    public static final int compare$13(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        int i = ((SimBitRate) obj).bitRate;
        int i2 = ((SimBitRate) obj2).bitRate;
        if (i > i2) {
            return -1;
        }
        if (i < i2) {
            return 1;
        }
        return 0;
    }

    public static final int compare$16(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C13NO) obj).getBitRate()), Integer.valueOf(((C13NO) obj2).getBitRate()));
    }

    public static final int compare$17(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C13NO) obj2).getBitRate()), Integer.valueOf(((C13NO) obj).getBitRate()));
    }

    public static final int compare$3(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C14ID) obj).LIZ.getPriority()), Integer.valueOf(((C14ID) obj2).LIZ.getPriority()));
    }

    public static final int compare$5(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        InterfaceC20067413Wz interfaceC20067413Wz = (InterfaceC20067413Wz) obj;
        InterfaceC20067413Wz interfaceC20067413Wz2 = (InterfaceC20067413Wz) obj2;
        if (interfaceC20067413Wz.getOrder() == interfaceC20067413Wz2.getOrder()) {
            return 0;
        }
        if (interfaceC20067413Wz.getOrder() > interfaceC20067413Wz2.getOrder()) {
            return -1;
        }
        return 1;
    }

    public static final int compare$6(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        return ((C20036313La) obj).LIZ.intValue() - ((C20036313La) obj2).LIZ.intValue();
    }

    public static final int compare$14(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        C13NO c13no = (C13NO) obj;
        C13NO c13no2 = (C13NO) obj2;
        if (c13no != null && c13no2 != null && c13no.getSize() != c13no2.getSize()) {
            if (c13no.getSize() - c13no2.getSize() > 0) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public static final int compare$15(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        Integer numLIZ;
        C1D7I c1d7iLIZJ;
        C1D7I c1d7iLIZJ2;
        C14LD extra = ((NoticeCount) obj).getExtra();
        Integer numLIZ2 = null;
        if (extra != null && (c1d7iLIZJ2 = extra.LIZJ()) != null) {
            numLIZ = c1d7iLIZJ2.LIZ();
        } else {
            numLIZ = null;
        }
        Integer numValueOf = Integer.valueOf(C0G0D.LJI(numLIZ));
        C14LD extra2 = ((NoticeCount) obj2).getExtra();
        if (extra2 != null && (c1d7iLIZJ = extra2.LIZJ()) != null) {
            numLIZ2 = c1d7iLIZJ.LIZ();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(C0G0D.LJI(numLIZ2)));
    }

    public static final int compare$2(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        Integer numLIZ;
        C1D7I c1d7iLIZJ;
        C1D7I c1d7iLIZJ2;
        C14LD extra = ((NoticeCount) obj).getExtra();
        Integer numLIZ2 = null;
        if (extra != null && (c1d7iLIZJ2 = extra.LIZJ()) != null) {
            numLIZ = c1d7iLIZJ2.LIZ();
        } else {
            numLIZ = null;
        }
        Integer numValueOf = Integer.valueOf(C0G0D.LJI(numLIZ));
        C14LD extra2 = ((NoticeCount) obj2).getExtra();
        if (extra2 != null && (c1d7iLIZJ = extra2.LIZJ()) != null) {
            numLIZ2 = c1d7iLIZJ.LIZ();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(C0G0D.LJI(numLIZ2)));
    }

    public static final int compare$1(AComparatorS90S0000000_40 aComparatorS90S0000000_40, Object obj, Object obj2) {
        long diggCount;
        Aweme aweme;
        AwemeStatistics statistics;
        Aweme aweme2;
        AwemeStatistics statistics2;
        FollowFeed item = ((FollowColdStartOptManager.CacheItem) obj2).getItem();
        long diggCount2 = 0;
        if (item != null && (aweme2 = item.getAweme()) != null && (statistics2 = aweme2.getStatistics()) != null) {
            diggCount = statistics2.getDiggCount();
        } else {
            diggCount = 0;
        }
        Long lValueOf = Long.valueOf(diggCount);
        FollowFeed item2 = ((FollowColdStartOptManager.CacheItem) obj).getItem();
        if (item2 != null && (aweme = item2.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
            diggCount2 = statistics.getDiggCount();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(diggCount2));
    }
}
