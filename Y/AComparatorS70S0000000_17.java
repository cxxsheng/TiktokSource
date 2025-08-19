package Y;

import X.C0SKR;
import X.C0SS9;
import X.C0SVZ;
import X.C733190Sig;
import X.C741130SvU;
import X.InterfaceC729590Scs;
import X.InterfaceC732090Sgu;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NodeChangeInfo;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.SimpleNLETrackSlotData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.gamora.editor.prompt.EditPromptConfigHelper;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes10.dex */
public class AComparatorS70S0000000_17 implements Comparator {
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
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return compare$33(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return compare$34(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return compare$35(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return compare$36(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return compare$37(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return compare$38(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return compare$39(this, t2, t3);
            case 40:
                return compare$40(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return compare$41(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return compare$42(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return compare$43(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return compare$44(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return compare$45(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return compare$46(this, t2, t3);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return compare$47(this, t2, t3);
            case 48:
                return compare$48(this, t2, t3);
            case 49:
                return compare$49(this, t2, t3);
            case 50:
                return compare$50(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS70S0000000_17(int i) {
        this.$t = i;
    }

    public static final int compare$11(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ((C0SVZ) obj).c.layerWeight - ((C0SVZ) obj2).c.layerWeight;
    }

    public static final int compare$27(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BaseSticker) obj).k, ((BaseSticker) obj2).k);
    }

    public static final int compare$28(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((BaseSticker) obj).k, ((BaseSticker) obj2).k);
    }

    public static final int compare$10(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$12(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((NLETimeSpaceNode) obj).LIZJ()), Integer.valueOf(((NLETimeSpaceNode) obj2).LIZJ()));
    }

    public static final int compare$13(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SKR) obj).LIZ), Integer.valueOf(((C0SKR) obj2).LIZ));
    }

    public static final int compare$16(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((NLETimeSpaceNode) obj).LIZJ()), Integer.valueOf(((NLETimeSpaceNode) obj2).LIZJ()));
    }

    public static final int compare$17(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SKR) obj).LIZ), Integer.valueOf(((C0SKR) obj2).LIZ));
    }

    public static final int compare$20(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BaseSticker) obj).LJJJ()), Integer.valueOf(((BaseSticker) obj2).LJJJ()));
    }

    public static final int compare$21(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C733190Sig) obj2).V), Integer.valueOf(((C733190Sig) obj).V));
    }

    public static final int compare$22(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((AudioParams) obj).LJI), Long.valueOf(((AudioParams) obj2).LJI));
    }

    public static final int compare$23(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C741130SvU) obj).LIZ), Long.valueOf(((C741130SvU) obj2).LIZ));
    }

    public static final int compare$24(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$26(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((NLETimeSpaceNode) obj).LIZJ()), Integer.valueOf(((NLETimeSpaceNode) obj2).LIZJ()));
    }

    public static final int compare$29(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ImageStickerItemModel) obj).getSubLayer()), Integer.valueOf(((ImageStickerItemModel) obj2).getSubLayer()));
    }

    public static final int compare$3(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$30(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ImageStickerItemModel) obj).getSubLayer()), Integer.valueOf(((ImageStickerItemModel) obj2).getSubLayer()));
    }

    public static final int compare$31(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ImageStickerItemModel) obj).getSubLayer()), Integer.valueOf(((ImageStickerItemModel) obj2).getSubLayer()));
    }

    public static final int compare$34(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$36(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((StickerItemModel) obj).layerWeight), Integer.valueOf(((StickerItemModel) obj2).layerWeight));
    }

    public static final int compare$37(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((StickerItemModel) obj).layerWeight), Integer.valueOf(((StickerItemModel) obj2).layerWeight));
    }

    public static final int compare$38(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((StickerItemModel) obj).layerWeight), Integer.valueOf(((StickerItemModel) obj2).layerWeight));
    }

    public static final int compare$39(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((BaseSticker) obj).p), Long.valueOf(((BaseSticker) obj2).p));
    }

    public static final int compare$4(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C733190Sig) obj2).V), Integer.valueOf(((C733190Sig) obj).V));
    }

    public static final int compare$42(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$43(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$44(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$45(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$46(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$47(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$48(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0SS9) obj).LIZ), Integer.valueOf(((C0SS9) obj2).LIZ));
    }

    public static final int compare$49(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C733190Sig) obj2).V), Integer.valueOf(((C733190Sig) obj).V));
    }

    public static final int compare$5(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Utterance) obj).getStartTime()), Integer.valueOf(((Utterance) obj2).getStartTime()));
    }

    public static final int compare$50(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((NLETimeSpaceNode) obj).LIZJ()), Integer.valueOf(((NLETimeSpaceNode) obj2).LIZJ()));
    }

    public static final int compare$6(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BaseSticker) obj).r), Integer.valueOf(((BaseSticker) obj2).r));
    }

    public static final int compare$7(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BaseSticker) obj).r), Integer.valueOf(((BaseSticker) obj2).r));
    }

    public static final int compare$8(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$9(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextContent) obj).getIndex()), Integer.valueOf(((TextContent) obj2).getIndex()));
    }

    public static final int compare$0(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(NLETrackSlot.LJJJJL(((NodeChangeInfo) obj).LIZIZ()).LJIIJJI()), Long.valueOf(NLETrackSlot.LJJJJL(((NodeChangeInfo) obj2).LIZIZ()).LJIIJJI()));
    }

    public static final int compare$1(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        int iLIZJ;
        NLETrack nLETrack = (NLETrack) obj2;
        int iLIZJ2 = Integer.MIN_VALUE;
        if (nLETrack.LJJLIIIJ()) {
            iLIZJ = Integer.MIN_VALUE;
        } else {
            iLIZJ = nLETrack.LIZJ();
        }
        Integer numValueOf = Integer.valueOf(iLIZJ);
        NLETrack nLETrack2 = (NLETrack) obj;
        if (!nLETrack2.LJJLIIIJ()) {
            iLIZJ2 = nLETrack2.LIZJ();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZJ2));
    }

    public static final int compare$14(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        long jLongValue;
        Long startTime = ((SimpleNLETrackSlotData) obj).getStartTime();
        long jLongValue2 = 0;
        if (startTime != null) {
            jLongValue = startTime.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        Long startTime2 = ((SimpleNLETrackSlotData) obj2).getStartTime();
        if (startTime2 != null) {
            jLongValue2 = startTime2.longValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(jLongValue2));
    }

    public static final int compare$15(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        long jLongValue;
        Long startTime = ((SimpleNLETrackSlotData) obj).getStartTime();
        long jLongValue2 = 0;
        if (startTime != null) {
            jLongValue = startTime.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        Long startTime2 = ((SimpleNLETrackSlotData) obj2).getStartTime();
        if (startTime2 != null) {
            jLongValue2 = startTime2.longValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(jLongValue2));
    }

    public static final int compare$18(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC732090Sgu) obj).LJJIJ().getStartTimeInTrack()), Long.valueOf(((InterfaceC732090Sgu) obj2).LJJIJ().getStartTimeInTrack()));
    }

    public static final int compare$19(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(Math.abs(((BaseSticker) obj).LJJJ())), Integer.valueOf(Math.abs(((BaseSticker) obj2).LJJJ())));
    }

    public static final int compare$2(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InteractTextStructWrap) obj).getRange().getStart()), Integer.valueOf(((InteractTextStructWrap) obj2).getRange().getStart()));
    }

    public static final int compare$25(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj).getConfig())), Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj2).getConfig())));
    }

    public static final int compare$32(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj).getConfig())), Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj2).getConfig())));
    }

    public static final int compare$33(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj).getConfig())), Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj2).getConfig())));
    }

    public static final int compare$35(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj).getConfig())), Integer.valueOf(EditPromptConfigHelper.LIZIZ(((InterfaceC729590Scs) obj2).getConfig())));
    }

    public static final int compare$40(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        int iLIZJ;
        NLETrack nLETrack = (NLETrack) obj2;
        int iLIZJ2 = Integer.MIN_VALUE;
        if (nLETrack.LJJLIIIJ()) {
            iLIZJ = Integer.MIN_VALUE;
        } else {
            iLIZJ = nLETrack.LIZJ();
        }
        Integer numValueOf = Integer.valueOf(iLIZJ);
        NLETrack nLETrack2 = (NLETrack) obj;
        if (!nLETrack2.LJJLIIIJ()) {
            iLIZJ2 = nLETrack2.LIZJ();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZJ2));
    }

    public static final int compare$41(AComparatorS70S0000000_17 aComparatorS70S0000000_17, Object obj, Object obj2) {
        int iLIZJ;
        NLETrack nLETrack = (NLETrack) obj2;
        int iLIZJ2 = Integer.MIN_VALUE;
        if (nLETrack.LJJLIIIJ()) {
            iLIZJ = Integer.MIN_VALUE;
        } else {
            iLIZJ = nLETrack.LIZJ();
        }
        Integer numValueOf = Integer.valueOf(iLIZJ);
        NLETrack nLETrack2 = (NLETrack) obj;
        if (!nLETrack2.LJJLIIIJ()) {
            iLIZJ2 = nLETrack2.LIZJ();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iLIZJ2));
    }
}
