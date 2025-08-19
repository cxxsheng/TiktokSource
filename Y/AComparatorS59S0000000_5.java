package Y;

import X.C268590AXu;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.depend.model.live.StreamRecognitionCandidate;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.gamecp.cloudgame_impl.api.AnnouncementPopup;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes51.dex */
public class AComparatorS59S0000000_5 implements Comparator {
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

    public AComparatorS59S0000000_5(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BackupSeiModel) obj).getPts()), Long.valueOf(((BackupSeiModel) obj2).getPts()));
    }

    public static final int compare$1(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((AnchorLinkUser) obj).getLinkMicId()), Long.valueOf(((AnchorLinkUser) obj2).getLinkMicId()));
    }

    public static final int compare$10(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C268590AXu) obj).d), Long.valueOf(((C268590AXu) obj2).d));
    }

    public static final int compare$11(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ECPromotionInterationData) obj).getPriority()), Integer.valueOf(((ECPromotionInterationData) obj2).getPriority()));
    }

    public static final int compare$12(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AnnouncementPopup) obj).f7527m), Integer.valueOf(((AnnouncementPopup) obj2).f7527m));
    }

    public static final int compare$13(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BusinessConfigure) obj).delayMills), Long.valueOf(((BusinessConfigure) obj2).delayMills));
    }

    public static final int compare$14(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((RoomIntroLabel) obj).showOrder), Long.valueOf(((RoomIntroLabel) obj2).showOrder));
    }

    public static final int compare$15(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((RoomIntroLabel) obj).showOrder), Long.valueOf(((RoomIntroLabel) obj2).showOrder));
    }

    public static final int compare$2(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((AnchorLinkUser) obj).getLinkMicId()), Long.valueOf(((AnchorLinkUser) obj2).getLinkMicId()));
    }

    public static final int compare$3(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BackupSeiModel) obj).getSeiIndex()), Long.valueOf(((BackupSeiModel) obj2).getSeiIndex()));
    }

    public static final int compare$4(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BackupSeiModel) obj).getPts()), Long.valueOf(((BackupSeiModel) obj2).getPts()));
    }

    public static final int compare$5(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BackupSeiModel) obj).getPts()), Long.valueOf(((BackupSeiModel) obj2).getPts()));
    }

    public static final int compare$6(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BackupSeiModel) obj).getPts()), Long.valueOf(((BackupSeiModel) obj2).getPts()));
    }

    public static final int compare$7(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPositionFlex()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPositionFlex()));
    }

    public static final int compare$8(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPositionFlex()), Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPositionFlex()));
    }

    public static final int compare$9(AComparatorS59S0000000_5 aComparatorS59S0000000_5, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((StreamRecognitionCandidate) obj2).priority), Integer.valueOf(((StreamRecognitionCandidate) obj).priority));
    }
}
