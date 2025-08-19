package Y;

import X.AbstractC746830TBe;
import X.C752580TXh;
import X.C763430TqM;
import X.InterfaceC771450U7w;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes11.dex */
public class AComparatorS71S0000000_18 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS71S0000000_18(int i) {
        this.$t = i;
    }

    public static final int compare$6(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return Integer.compare(((C763430TqM) obj).LIZ, ((C763430TqM) obj2).LIZ);
    }

    public static final int compare$0(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SettingGroup) obj).getPriority()), Integer.valueOf(((SettingGroup) obj2).getPriority()));
    }

    public static final int compare$10(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C752580TXh) ((Pair) obj).getSecond()).LIZIZ(), ((C752580TXh) ((Pair) obj2).getSecond()).LIZIZ());
    }

    public static final int compare$4(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InteractStickerStruct) obj).getIndex()), Integer.valueOf(((InteractStickerStruct) obj2).getIndex()));
    }

    public static final int compare$7(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC771450U7w) obj).getScene().LIZIZ), Integer.valueOf(((InterfaceC771450U7w) obj2).getScene().LIZIZ));
    }

    public static final int compare$8(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC771450U7w) obj).getScene().LIZJ), Integer.valueOf(((InterfaceC771450U7w) obj2).getScene().LIZJ));
    }

    public static final int compare$1(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BasePublishSettingItem) obj).LJIJ().LIZIZ.LIZJ), Integer.valueOf(((BasePublishSettingItem) obj2).LJIJ().LIZIZ.LIZJ));
    }

    public static final int compare$2(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BasePublishSettingItem) obj).LJIJ().LIZIZ.LIZ), Integer.valueOf(((BasePublishSettingItem) obj2).LJIJ().LIZIZ.LIZ));
    }

    public static final int compare$3(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        int index;
        int index2;
        Integer num;
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
        InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) obj2;
        Integer num2 = interactStickerStruct.imageIndex;
        if (num2 != null && (num = interactStickerStruct2.imageIndex) != null && !num2.equals(num)) {
            index = interactStickerStruct.imageIndex.intValue();
            index2 = interactStickerStruct2.imageIndex.intValue();
        } else {
            index = interactStickerStruct.getIndex();
            index2 = interactStickerStruct2.getIndex();
        }
        return index - index2;
    }

    public static final int compare$5(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC746830TBe) obj).LIZJ().getPriority()), Integer.valueOf(((AbstractC746830TBe) obj2).LIZJ().getPriority()));
    }

    public static final int compare$9(AComparatorS71S0000000_18 aComparatorS71S0000000_18, Object obj, Object obj2) {
        Long lValueOf;
        ClipTrimDecoration clipTrimDecoration = (ClipTrimDecoration) ((CanvasClip) obj).getDecoration(ClipTrimDecoration.class);
        Long lValueOf2 = null;
        if (clipTrimDecoration != null) {
            lValueOf = Long.valueOf(clipTrimDecoration.getEndTimeInTrack());
        } else {
            lValueOf = null;
        }
        ClipTrimDecoration clipTrimDecoration2 = (ClipTrimDecoration) ((CanvasClip) obj2).getDecoration(ClipTrimDecoration.class);
        if (clipTrimDecoration2 != null) {
            lValueOf2 = Long.valueOf(clipTrimDecoration2.getEndTimeInTrack());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
    }
}
