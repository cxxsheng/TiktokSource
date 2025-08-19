package Y;

import X.C0FGB;
import X.C1760190vnS;
import X.C379070Ems;
import X.C380470Ep8;
import X.C391860FHx;
import X.C398860Fdh;
import X.C399210FeG;
import X.InterfaceC370470EXq;
import androidx.compose.ui.node.LayoutNode;
import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardControl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AComparatorS62S0000000_8 implements Comparator {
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
            case 18:
                return compare$18(this, obj, obj2);
            case 19:
                return compare$19(this, obj, obj2);
            case 20:
                return compare$20(this, obj, obj2);
            case 21:
                return compare$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return compare$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return compare$23(this, obj, obj2);
            case 24:
                return compare$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return compare$25(this, obj, obj2);
            case 26:
                return compare$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return compare$27(this, obj, obj2);
            case 28:
                return compare$28(this, obj, obj2);
            case 29:
                return compare$29(this, obj, obj2);
            case 30:
                return compare$30(this, obj, obj2);
            case 31:
                return compare$31(this, obj, obj2);
            case 32:
                return compare$32(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS62S0000000_8(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        LayoutNode layoutNode = (LayoutNode) obj;
        LayoutNode layoutNode2 = (LayoutNode) obj2;
        int iCompare = Intrinsics.compare(layoutNode.j, layoutNode2.j);
        if (iCompare == 0) {
            return Intrinsics.compare(layoutNode.hashCode(), layoutNode2.hashCode());
        }
        return iCompare;
    }

    public static final int compare$10(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getOrderIndex()), Long.valueOf(((Message) obj).getOrderIndex()));
    }

    public static final int compare$11(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        IMContact iMContact = (IMContact) obj;
        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
        String sortWeight = ((IMUser) iMContact).getSortWeight();
        IMContact iMContact2 = (IMContact) obj2;
        Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
        return ComparisonsKt__ComparisonsKt.compareValues(sortWeight, ((IMUser) iMContact2).getSortWeight());
    }

    public static final int compare$12(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getOrderIndex()), Long.valueOf(((Message) obj).getOrderIndex()));
    }

    public static final int compare$13(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getOrderIndex()), Long.valueOf(((Message) obj).getOrderIndex()));
    }

    public static final int compare$14(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj).getOrderIndex()), Long.valueOf(((Message) obj2).getOrderIndex()));
    }

    public static final int compare$15(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        IMUser iMUser = (IMUser) obj;
        IMUser iMUser2 = (IMUser) obj2;
        if (iMUser == null) {
            if (iMUser2 == null) {
                return 0;
            }
            return -1;
        }
        if (iMUser2 == null) {
            return 1;
        }
        return Integer.compare(iMUser2.getSearchType(), iMUser.getSearchType());
    }

    public static final int compare$17(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        Long inactiveTime;
        GroupMemberActiveTagModel activeInfo = ((IMMember) obj2).getActiveInfo();
        Long inactiveTime2 = null;
        if (activeInfo != null) {
            inactiveTime = activeInfo.getInactiveTime();
        } else {
            inactiveTime = null;
        }
        GroupMemberActiveTagModel activeInfo2 = ((IMMember) obj).getActiveInfo();
        if (activeInfo2 != null) {
            inactiveTime2 = activeInfo2.getInactiveTime();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(inactiveTime, inactiveTime2);
    }

    public static final int compare$19(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$2(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C391860FHx) obj).LIZIZ), Integer.valueOf(((C391860FHx) obj2).LIZIZ));
    }

    public static final int compare$20(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$21(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$22(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$23(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        String sortWeight = ((IMMember) obj).getSortWeight();
        String str = "0";
        if (sortWeight == null) {
            sortWeight = "0";
        }
        String sortWeight2 = ((IMMember) obj2).getSortWeight();
        if (sortWeight2 != null) {
            str = sortWeight2;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(sortWeight, str);
    }

    public static final int compare$24(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$25(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        IMContact iMContact = (IMContact) obj;
        Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        String sortWeight = ((IMMember) iMContact).getSortWeight();
        IMContact iMContact2 = (IMContact) obj2;
        Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
        return ComparisonsKt__ComparisonsKt.compareValues(sortWeight, ((IMMember) iMContact2).getSortWeight());
    }

    public static final int compare$26(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IMMember) obj).getSortWeight(), ((IMMember) obj2).getSortWeight());
    }

    public static final int compare$27(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C399210FeG) obj).LIZ.getOrderIndex()), Long.valueOf(((C399210FeG) obj2).LIZ.getOrderIndex()));
    }

    public static final int compare$28(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C380470Ep8) obj).LJFF), Integer.valueOf(((C380470Ep8) obj2).LJFF));
    }

    public static final int compare$29(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((EntityColumn) obj2).index()), Integer.valueOf(((EntityColumn) obj).index()));
    }

    public static final int compare$3(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        Long l;
        CardControl cardControl = ((C0FGB) obj2).LIZLLL;
        Long l2 = null;
        if (cardControl != null) {
            l = cardControl.LIZ;
        } else {
            l = null;
        }
        CardControl cardControl2 = ((C0FGB) obj).LIZLLL;
        if (cardControl2 != null) {
            l2 = cardControl2.LIZ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(l, l2);
    }

    public static final int compare$30(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((InterfaceC370470EXq) obj).getTime()), Float.valueOf(((InterfaceC370470EXq) obj2).getTime()));
    }

    public static final int compare$31(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C379070Ems) obj).LIZIZ), Long.valueOf(((C379070Ems) obj2).LIZIZ));
    }

    public static final int compare$32(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C398860Fdh) obj2).LIZ(), ((C398860Fdh) obj).LIZ());
    }

    public static final int compare$4(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1760190vnS) obj2).LIZJ()), Long.valueOf(((C1760190vnS) obj).LIZJ()));
    }

    public static final int compare$5(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1760190vnS) obj2).LIZJ()), Long.valueOf(((C1760190vnS) obj).LIZJ()));
    }

    public static final int compare$6(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj).getOrderIndex()), Long.valueOf(((Message) obj2).getOrderIndex()));
    }

    public static final int compare$7(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj).getOrderIndex()), Long.valueOf(((Message) obj2).getOrderIndex()));
    }

    public static final int compare$8(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getOrderIndex()), Long.valueOf(((Message) obj).getOrderIndex()));
    }

    public static final int compare$9(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) obj2).getOrderIndex()), Long.valueOf(((Message) obj).getOrderIndex()));
    }

    public static final int compare$1(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        LayoutNode layoutNode = (LayoutNode) obj;
        LayoutNode layoutNode2 = (LayoutNode) obj2;
        float f = layoutNode.y.LJIILJJIL.x;
        float f2 = layoutNode2.y.LJIILJJIL.x;
        if (f == f2) {
            return Intrinsics.compare(layoutNode.LJJIFFI(), layoutNode2.LJJIFFI());
        }
        return Float.compare(f, f2);
    }

    public static final int compare$16(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(GroupMemberManager.LJJIIZ(((IMMember) obj).getMember())), Long.valueOf(GroupMemberManager.LJJIIZ(((IMMember) obj2).getMember())));
    }

    public static final int compare$18(AComparatorS62S0000000_8 aComparatorS62S0000000_8, Object obj, Object obj2) {
        long sortOrder;
        Member member = ((IMMember) obj2).getMember();
        long sortOrder2 = 0;
        if (member != null) {
            sortOrder = member.getSortOrder();
        } else {
            sortOrder = 0;
        }
        Long lValueOf = Long.valueOf(sortOrder);
        Member member2 = ((IMMember) obj).getMember();
        if (member2 != null) {
            sortOrder2 = member2.getSortOrder();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(sortOrder2));
    }
}
