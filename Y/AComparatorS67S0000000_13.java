package Y;

import X.C0LVT;
import X.C1021060cZJ;
import X.C20030613Iv;
import X.C547450LSi;
import X.C548240LVj;
import X.C567780M8n;
import X.InterfaceC568000M9j;
import android.util.Size;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotFlowCardItem;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.Comparator;
import kotlin.Triple;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes6.dex */
public class AComparatorS67S0000000_13 implements Comparator {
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
            case 32:
                return compare$32(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS67S0000000_13(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C567780M8n) obj2).LIZIZ, ((C567780M8n) obj).LIZIZ);
    }

    public static final int compare$10(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ((Integer) obj).intValue() - ((Integer) obj2).intValue();
    }

    public static final int compare$11(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ((Integer) obj).intValue() - ((Integer) obj2).intValue();
    }

    public static final int compare$32(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return (int) (((Aweme) obj2).getCreateTime() - ((Aweme) obj).getCreateTime());
    }

    public static final int compare$1(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC568000M9j) obj2).getDuration()), Long.valueOf(((InterfaceC568000M9j) obj).getDuration()));
    }

    public static final int compare$14(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$15(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$16(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$19(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJ()), Long.valueOf(((NLETimeSpaceNode) obj2).LJ()));
    }

    public static final int compare$2(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((UploadMsgData) obj).getTs(), ((UploadMsgData) obj2).getTs());
    }

    public static final int compare$20(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$21(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C20030613Iv) obj).LJFF), Integer.valueOf(((C20030613Iv) obj2).LJFF));
    }

    public static final int compare$22(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C20030613Iv) obj).LJFF), Integer.valueOf(((C20030613Iv) obj2).LJFF));
    }

    public static final int compare$23(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJ()), Long.valueOf(((NLETimeSpaceNode) obj2).LJ()));
    }

    public static final int compare$24(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0LVT) obj2).LIZJ), Integer.valueOf(((C0LVT) obj).LIZJ));
    }

    public static final int compare$25(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        long j = 1000;
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI() / j), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI() / j));
    }

    public static final int compare$26(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$27(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJ()), Long.valueOf(((NLETimeSpaceNode) obj2).LJ()));
    }

    public static final int compare$3(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(C547450LSi.LIZ((NearbyC2CardData) obj), C547450LSi.LIZ((NearbyC2CardData) obj2));
    }

    public static final int compare$31(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) obj).LJIIJJI()), Long.valueOf(((NLETimeSpaceNode) obj2).LJIIJJI()));
    }

    public static final int compare$4(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(C547450LSi.LIZ((NearbyC2CardData) obj), C547450LSi.LIZ((NearbyC2CardData) obj2));
    }

    public static final int compare$5(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C548240LVj) obj2).LIZJ), Integer.valueOf(((C548240LVj) obj).LIZJ));
    }

    public static final int compare$6(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaModel) obj2).getModify()), Long.valueOf(((MediaModel) obj).getModify()));
    }

    public static final int compare$7(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1021060cZJ) obj).LIZIZ), Integer.valueOf(((C1021060cZJ) obj2).LIZIZ));
    }

    public static final int compare$9(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((com.ss.android.ugc.aweme.im.service.model.MediaModel) obj2).getDateModify()), Long.valueOf(((com.ss.android.ugc.aweme.im.service.model.MediaModel) obj).getDateModify()));
    }

    public static final int compare$12(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Size size = (Size) obj;
        Size size2 = (Size) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(size.getHeight() * size.getWidth()), Integer.valueOf(size2.getHeight() * size2.getWidth()));
    }

    public static final int compare$13(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Size size = (Size) obj;
        Size size2 = (Size) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(size.getHeight() * size.getWidth()), Integer.valueOf(size2.getHeight() * size2.getWidth()));
    }

    public static final int compare$17(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) ((Triple) obj).getFirst()).LJ()), Long.valueOf(((NLETimeSpaceNode) ((Triple) obj2).getFirst()).LJ()));
    }

    public static final int compare$18(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((NLETimeSpaceNode) ((Triple) obj).getFirst()).LJ()), Long.valueOf(((NLETimeSpaceNode) ((Triple) obj2).getFirst()).LJ()));
    }

    public static final int compare$28(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Integer numValueOf;
        Comment comment;
        Comment comment2;
        HotFlowCardInfoStruct data = ((HotFlowCardItem) obj).getData();
        Integer numValueOf2 = null;
        if (data != null && (comment2 = data.getComment()) != null) {
            numValueOf = Integer.valueOf(comment2.getDiggCount());
        } else {
            numValueOf = null;
        }
        HotFlowCardInfoStruct data2 = ((HotFlowCardItem) obj2).getData();
        if (data2 != null && (comment = data2.getComment()) != null) {
            numValueOf2 = Integer.valueOf(comment.getDiggCount());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, numValueOf2);
    }

    public static final int compare$29(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Integer numValueOf;
        Comment comment;
        Comment comment2;
        HotFlowCardInfoStruct data = ((HotFlowCardItem) obj).getData();
        Integer numValueOf2 = null;
        if (data != null && (comment2 = data.getComment()) != null) {
            numValueOf = Integer.valueOf(comment2.getDiggCount());
        } else {
            numValueOf = null;
        }
        HotFlowCardInfoStruct data2 = ((HotFlowCardItem) obj2).getData();
        if (data2 != null && (comment = data2.getComment()) != null) {
            numValueOf2 = Integer.valueOf(comment.getDiggCount());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, numValueOf2);
    }

    public static final int compare$30(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Integer numValueOf;
        Comment comment;
        Comment comment2;
        HotFlowCardInfoStruct data = ((HotFlowCardItem) obj).getData();
        Integer numValueOf2 = null;
        if (data != null && (comment2 = data.getComment()) != null) {
            numValueOf = Integer.valueOf(comment2.getDiggCount());
        } else {
            numValueOf = null;
        }
        HotFlowCardInfoStruct data2 = ((HotFlowCardItem) obj2).getData();
        if (data2 != null && (comment = data2.getComment()) != null) {
            numValueOf2 = Integer.valueOf(comment.getDiggCount());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, numValueOf2);
    }

    public static final int compare$8(AComparatorS67S0000000_13 aComparatorS67S0000000_13, Object obj, Object obj2) {
        Long lValueOf;
        Comment comment;
        Comment comment2;
        HotFlowCardInfoStruct data = ((HotFlowCardItem) obj).getData();
        Long lValueOf2 = null;
        if (data != null && (comment2 = data.getComment()) != null) {
            lValueOf = Long.valueOf(comment2.getCreateTime());
        } else {
            lValueOf = null;
        }
        HotFlowCardInfoStruct data2 = ((HotFlowCardItem) obj2).getData();
        if (data2 != null && (comment = data2.getComment()) != null) {
            lValueOf2 = Long.valueOf(comment.getCreateTime());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }
}
