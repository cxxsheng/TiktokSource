package Y;

import X.C21505818zF;
import X.InterfaceC21506818zP;
import com.ss.android.mannor_data.model.ComponentData;
import java.util.Comparator;
import java.util.LinkedHashMap;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AComparatorS820S0100000_44 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS820S0100000_44.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS820S0100000_44.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS820S0100000_44.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS820S0100000_44.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$5(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS820S0100000_44.l0).invoke(obj, obj2)).intValue();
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
            default:
                return 0;
        }
    }

    public AComparatorS820S0100000_44(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS820S0100000_44(C21505818zF c21505818zF, int i) {
        this.$t = i;
        this.l0 = c21505818zF;
    }

    public static final int compare$1(AComparatorS820S0100000_44 aComparatorS820S0100000_44, Object obj, Object obj2) {
        int iIntValue;
        ComponentData.LayoutInformation layoutInformation;
        Integer zPosition;
        ComponentData.LayoutInformation layoutInformation2;
        Integer zPosition2;
        ComponentData componentData = (ComponentData) ((LinkedHashMap) ((C21505818zF) aComparatorS820S0100000_44.l0).LJI).get(((InterfaceC21506818zP) obj).getType());
        int iIntValue2 = 0;
        if (componentData != null && (layoutInformation2 = componentData.getLayoutInformation()) != null && (zPosition2 = layoutInformation2.getZPosition()) != null) {
            iIntValue = zPosition2.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        ComponentData componentData2 = (ComponentData) ((LinkedHashMap) ((C21505818zF) aComparatorS820S0100000_44.l0).LJI).get(((InterfaceC21506818zP) obj2).getType());
        if (componentData2 != null && (layoutInformation = componentData2.getLayoutInformation()) != null && (zPosition = layoutInformation.getZPosition()) != null) {
            iIntValue2 = zPosition.intValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }
}
