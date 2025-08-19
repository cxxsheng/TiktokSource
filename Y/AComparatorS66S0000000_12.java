package Y;

import X.AbstractC1859050yMu;
import X.C0LF9;
import X.C0LIA;
import X.C502480JgR;
import X.C526070KdO;
import X.C527590Kfq;
import X.C527780Kg9;
import X.C543670LDu;
import X.InterfaceC568000M9j;
import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.profile.model.UrlModelWrap;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AComparatorS66S0000000_12 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS66S0000000_12(int i) {
        this.$t = i;
    }

    public static final int compare$13(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ((UrlModelWrap) obj).getPosition() - ((UrlModelWrap) obj2).getPosition();
    }

    public static final int compare$0(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC568000M9j) obj2).LIZJ()), Long.valueOf(((InterfaceC568000M9j) obj).LIZJ()));
    }

    public static final int compare$1(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((AlbumInfoSet$MediaInfo) obj2).getDateModify()), Long.valueOf(((AlbumInfoSet$MediaInfo) obj).getDateModify()));
    }

    public static final int compare$10(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((LocalData) obj).getTaken()), Long.valueOf(((LocalData) obj2).getTaken()));
    }

    public static final int compare$11(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0LF9) obj).LIZLLL), Integer.valueOf(((C0LF9) obj2).LIZLLL));
    }

    public static final int compare$12(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C543670LDu) obj2).LIZ), Integer.valueOf(((C543670LDu) obj).LIZ));
    }

    public static final int compare$14(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$15(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$16(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$17(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$18(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$19(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$20(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$21(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$22(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$23(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$24(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$25(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$26(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((UtteranceWithWords) obj).getStartTime()), Integer.valueOf(((UtteranceWithWords) obj2).getStartTime()));
    }

    public static final int compare$29(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        C0LIA o1 = (C0LIA) obj;
        C0LIA o2 = (C0LIA) obj2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return (int) (o1.LIZIZ() - o2.LIZIZ());
    }

    public static final int compare$4(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj).getCreatedAt()), Long.valueOf(((Message) obj2).getCreatedAt()));
    }

    public static final int compare$6(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(-((AbstractC1859050yMu) obj).LJIL()), Long.valueOf(-((AbstractC1859050yMu) obj2).LJIL()));
    }

    public static final int compare$7(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getCreatedAt()), Long.valueOf(((Message) obj).getCreatedAt()));
    }

    public static final int compare$9(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Conversation) obj).isStickTop() ? 1 : 0), Integer.valueOf(((Conversation) obj2).isStickTop() ? 1 : 0));
    }

    public static final int compare$2(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        long createdAt;
        Message lastMessage = ((Conversation) obj2).getLastMessage();
        long createdAt2 = 0;
        if (lastMessage != null) {
            createdAt = lastMessage.getCreatedAt();
        } else {
            createdAt = 0;
        }
        Long lValueOf = Long.valueOf(createdAt);
        Message lastMessage2 = ((Conversation) obj).getLastMessage();
        if (lastMessage2 != null) {
            createdAt2 = lastMessage2.getCreatedAt();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(createdAt2));
    }

    public static final int compare$27(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        Integer numValueOf;
        C502480JgR c502480JgR;
        C502480JgR c502480JgR2;
        Integer numValueOf2 = null;
        if ((obj instanceof C502480JgR) && (c502480JgR2 = (C502480JgR) obj) != null) {
            numValueOf = Integer.valueOf(c502480JgR2.LIZ);
        } else {
            numValueOf = null;
        }
        if ((obj2 instanceof C502480JgR) && (c502480JgR = (C502480JgR) obj2) != null) {
            numValueOf2 = Integer.valueOf(c502480JgR.LIZ);
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, numValueOf2);
    }

    public static final int compare$28(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        Integer numValueOf;
        C502480JgR c502480JgR;
        C502480JgR c502480JgR2;
        Integer numValueOf2 = null;
        if ((obj instanceof C502480JgR) && (c502480JgR2 = (C502480JgR) obj) != null) {
            numValueOf = Integer.valueOf(c502480JgR2.LIZ);
        } else {
            numValueOf = null;
        }
        if ((obj2 instanceof C502480JgR) && (c502480JgR = (C502480JgR) obj2) != null) {
            numValueOf2 = Integer.valueOf(c502480JgR.LIZ);
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, numValueOf2);
    }

    public static final int compare$3(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        Long lValueOf;
        C526070KdO c526070KdO = (C526070KdO) ((Pair) obj2).getSecond();
        Long lValueOf2 = null;
        if (c526070KdO != null) {
            lValueOf = Long.valueOf(c526070KdO.LIZIZ);
        } else {
            lValueOf = null;
        }
        C526070KdO c526070KdO2 = (C526070KdO) ((Pair) obj).getSecond();
        if (c526070KdO2 != null) {
            lValueOf2 = Long.valueOf(c526070KdO2.LIZIZ);
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }

    public static final int compare$5(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        long j;
        C527780Kg9 c527780Kg9 = ((C527590Kfq) obj).LIZIZ;
        long j2 = 0;
        if (c527780Kg9 != null) {
            j = c527780Kg9.LJIIIIZZ;
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(-j);
        C527780Kg9 c527780Kg92 = ((C527590Kfq) obj2).LIZIZ;
        if (c527780Kg92 != null) {
            j2 = c527780Kg92.LJIIIIZZ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(-j2));
    }

    public static final int compare$8(AComparatorS66S0000000_12 aComparatorS66S0000000_12, Object obj, Object obj2) {
        Long lValueOf;
        Message lastMessage = ((Conversation) obj).getLastMessage();
        Long lValueOf2 = null;
        if (lastMessage != null) {
            lValueOf = Long.valueOf(lastMessage.getCreatedAt());
        } else {
            lValueOf = null;
        }
        Message lastMessage2 = ((Conversation) obj2).getLastMessage();
        if (lastMessage2 != null) {
            lValueOf2 = Long.valueOf(lastMessage2.getCreatedAt());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }
}
