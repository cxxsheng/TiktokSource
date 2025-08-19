package Y;

import X.C06OH;
import X.C06OM;
import X.C2429909Xi;
import X.InterfaceC1633206Kx;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.widget.Priority;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import java.lang.ref.Reference;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes34.dex */
public class AComparatorS57S0000000_3 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS57S0000000_3(int i) {
        this.$t = i;
    }

    public static final int compare$13(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) obj;
        ExtendedToolbarButton extendedToolbarButton2 = (ExtendedToolbarButton) obj2;
        int i = 0;
        if (extendedToolbarButton == null) {
            return 0;
        }
        int i2 = extendedToolbarButton.d;
        if (extendedToolbarButton2 != null) {
            i = extendedToolbarButton2.d;
        }
        return i2 - i;
    }

    public static final int compare$0(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CommonBubble) obj).getPriority()), Long.valueOf(((CommonBubble) obj2).getPriority()));
    }

    public static final int compare$1(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CommonBubble) obj).getPriority()), Long.valueOf(((CommonBubble) obj2).getPriority()));
    }

    public static final int compare$10(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$11(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$12(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$14(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MultiTab.Bubble) obj).getDelay()), Long.valueOf(((MultiTab.Bubble) obj2).getDelay()));
    }

    public static final int compare$16(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((InterfaceC1633206Kx) obj).getLayerIndex(), ((InterfaceC1633206Kx) obj2).getLayerIndex());
    }

    public static final int compare$17(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((InterfaceC1633206Kx) obj).getLayerIndex(), ((InterfaceC1633206Kx) obj2).getLayerIndex());
    }

    public static final int compare$18(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        C2429909Xi c2429909Xi = (C2429909Xi) obj;
        C2429909Xi c2429909Xi2 = (C2429909Xi) obj2;
        return Long.compare(c2429909Xi.LIZJ + c2429909Xi.LIZLLL, c2429909Xi2.LIZJ + c2429909Xi2.LIZLLL);
    }

    public static final int compare$2(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CommonBubble) obj).getPriority()), Long.valueOf(((CommonBubble) obj2).getPriority()));
    }

    public static final int compare$3(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((CommonBubble) obj).getPriority()), Long.valueOf(((CommonBubble) obj2).getPriority()));
    }

    public static final int compare$5(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$6(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$7(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$8(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$9(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILinkPlayerInfoBridge) obj).getUserPosition()), Integer.valueOf(((ILinkPlayerInfoBridge) obj2).getUserPosition()));
    }

    public static final int compare$4(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        InterfaceC1633206Kx interfaceC1633206Kx = (InterfaceC1633206Kx) obj;
        InterfaceC1633206Kx interfaceC1633206Kx2 = (InterfaceC1633206Kx) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf((interfaceC1633206Kx.getLayerTypeV2().LIZIZ * 1000) + interfaceC1633206Kx.getLayerIndex().getIndex()), Integer.valueOf((interfaceC1633206Kx2.getLayerTypeV2().LIZIZ * 1000) + interfaceC1633206Kx2.getLayerIndex().getIndex()));
    }

    public static final int compare$15(AComparatorS57S0000000_3 aComparatorS57S0000000_3, Object obj, Object obj2) {
        Priority priority;
        Priority priority2;
        C06OM config;
        C06OM config2;
        C06OH c06oh = (C06OH) ((Reference) obj).get();
        if (c06oh == null || (config2 = c06oh.getConfig()) == null || (priority = config2.getPriority()) == null) {
            priority = Priority.Unknown;
        }
        Integer numValueOf = Integer.valueOf(priority.ordinal());
        C06OH c06oh2 = (C06OH) ((Reference) obj2).get();
        if (c06oh2 == null || (config = c06oh2.getConfig()) == null || (priority2 = config.getPriority()) == null) {
            priority2 = Priority.Unknown;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(priority2.ordinal()));
    }
}
