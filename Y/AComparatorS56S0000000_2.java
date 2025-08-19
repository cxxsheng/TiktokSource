package Y;

import X.C1433305cW;
import X.C1694890u68;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.dataplatform.ExperimentEntity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.property.vesdkpanel.PanelEntity;
import com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes23.dex */
public class AComparatorS56S0000000_2 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS56S0000000_2(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((RecyclerView.ViewHolder) obj).getAdapterPosition()), Integer.valueOf(((RecyclerView.ViewHolder) obj2).getAdapterPosition()));
    }

    public static final int compare$1(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((RecyclerView.ViewHolder) obj).getAdapterPosition()), Integer.valueOf(((RecyclerView.ViewHolder) obj2).getAdapterPosition()));
    }

    public static final int compare$10(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((AIDoubleTopic) obj).isSelected()), Boolean.valueOf(!((AIDoubleTopic) obj2).isSelected()));
    }

    public static final int compare$11(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1694890u68.LJFF((Aweme) obj)), Long.valueOf(C1694890u68.LJFF((Aweme) obj2)));
    }

    public static final int compare$12(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((PanelEntity) obj).getKey(), ((PanelEntity) obj2).getKey());
    }

    public static final int compare$14(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BasePushDynamicData) obj).getPriority(), ((BasePushDynamicData) obj2).getPriority());
    }

    public static final int compare$15(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ((ExperimentEntity) obj).getKey().compareTo(((ExperimentEntity) obj2).getKey());
    }

    public static final int compare$2(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((RecyclerView.ViewHolder) obj).getAdapterPosition()), Integer.valueOf(((RecyclerView.ViewHolder) obj2).getAdapterPosition()));
    }

    public static final int compare$3(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LiveCoreSDKData.Quality) obj2).level), Integer.valueOf(((LiveCoreSDKData.Quality) obj).level));
    }

    public static final int compare$4(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((LiveCoreSDKData.Quality) obj).level), Integer.valueOf(((LiveCoreSDKData.Quality) obj2).level));
    }

    public static final int compare$5(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1694890u68.LJFF((Aweme) obj)), Long.valueOf(C1694890u68.LJFF((Aweme) obj2)));
    }

    public static final int compare$6(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(C1694890u68.LJFF((Aweme) obj)), Long.valueOf(C1694890u68.LJFF((Aweme) obj2)));
    }

    public static final int compare$7(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PoiTagRateGradeStruct) obj2).type), Integer.valueOf(((PoiTagRateGradeStruct) obj).type));
    }

    public static final int compare$8(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        AttachmentType attachmentType = AttachmentType.ALL;
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1433305cW) obj2).LIZ(attachmentType, true)), Long.valueOf(((C1433305cW) obj).LIZ(attachmentType, true)));
    }

    public static final int compare$9(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        AttachmentType attachmentType = AttachmentType.ALL;
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1433305cW) obj2).LIZ(attachmentType, true)), Long.valueOf(((C1433305cW) obj).LIZ(attachmentType, true)));
    }

    public static final int compare$13(AComparatorS56S0000000_2 aComparatorS56S0000000_2, Object obj, Object obj2) {
        Long lValueOf;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        Aweme aweme = (Aweme) obj2;
        Long lValueOf2 = null;
        if (aweme != null && (statistics2 = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics2.getDiggCount());
        } else {
            lValueOf = null;
        }
        Aweme aweme2 = (Aweme) obj;
        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
            lValueOf2 = Long.valueOf(statistics.getDiggCount());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }
}
