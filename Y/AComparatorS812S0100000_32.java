package Y;

import X.C1600850reS;
import X.C1888507Lc;
import android.text.Editable;
import android.text.Spanned;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool.BottomToolbarContainerDataManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.PSHighLightContainer;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AComparatorS812S0100000_32 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$10(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$12(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$13(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$14(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$5(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$7(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$8(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$9(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS812S0100000_32.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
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

    public AComparatorS812S0100000_32(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS812S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$16(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        Editable editable = (Editable) aComparatorS812S0100000_32.l0;
        return editable.getSpanStart(obj) - editable.getSpanStart(obj2);
    }

    public static final int compare$17(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        Editable editable = (Editable) aComparatorS812S0100000_32.l0;
        return editable.getSpanStart(obj) - editable.getSpanStart(obj2);
    }

    public static final int compare$6(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            return ((Spanned) aComparatorS812S0100000_32.l0).getSpanStart(obj) - ((Spanned) aComparatorS812S0100000_32.l0).getSpanStart(obj2);
        }
        return -1;
    }

    public static final int compare$15(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int i = ((C1600850reS) aComparatorS812S0100000_32.l0).LIZ.LJI / 2;
        if (Math.abs(iIntValue - i) > Math.abs(iIntValue2 - i)) {
            return 1;
        }
        return -1;
    }

    public static final int compare$2(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BottomToolbarContainerDataManager) aComparatorS812S0100000_32.l0).LJIIZILJ(((C1888507Lc) obj2).LJFF)), Integer.valueOf(((BottomToolbarContainerDataManager) aComparatorS812S0100000_32.l0).LJIIZILJ(((C1888507Lc) obj).LJFF)));
    }

    public static final int compare$11(AComparatorS812S0100000_32 aComparatorS812S0100000_32, Object obj, Object obj2) {
        long jLongValue;
        AbsPSHighlightComp absPSHighlightComp = (AbsPSHighlightComp) obj;
        AbsPSHighlightComp absPSHighlightComp2 = (AbsPSHighlightComp) obj2;
        long jLIZIZ = absPSHighlightComp2.LJI().LIZIZ() - absPSHighlightComp.LJI().LIZIZ();
        if (jLIZIZ == 0) {
            int iLIZJ = (int) (absPSHighlightComp2.LJI().LIZJ() - absPSHighlightComp.LJI().LIZJ());
            if (iLIZJ == 0) {
                PSHighLightContainer pSHighLightContainer = (PSHighLightContainer) aComparatorS812S0100000_32.l0;
                Intrinsics.checkNotNull(absPSHighlightComp2);
                pSHighLightContainer.getClass();
                Long l = (Long) absPSHighlightComp2.LIZJ("comp_load_time");
                long jLongValue2 = -1;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                PSHighLightContainer pSHighLightContainer2 = (PSHighLightContainer) aComparatorS812S0100000_32.l0;
                Intrinsics.checkNotNull(absPSHighlightComp);
                pSHighLightContainer2.getClass();
                Long l2 = (Long) absPSHighlightComp.LIZJ("comp_load_time");
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                jLIZIZ = jLongValue - jLongValue2;
            } else {
                return iLIZJ;
            }
        }
        return (int) jLIZIZ;
    }
}
