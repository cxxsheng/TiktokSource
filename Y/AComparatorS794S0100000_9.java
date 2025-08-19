package Y;

import android.text.Editable;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.Comparator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public class AComparatorS794S0100000_9 implements Comparator {
    public final int $t;
    public Object l0;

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
            default:
                return 0;
        }
    }

    public AComparatorS794S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$5(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS794S0100000_9.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$6(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS794S0100000_9.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$7(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS794S0100000_9.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$8(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS794S0100000_9.l0).invoke(obj, obj2)).intValue();
    }

    public static final int compare$1(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Editable) aComparatorS794S0100000_9.l0).getSpanStart(obj)), Integer.valueOf(((Editable) aComparatorS794S0100000_9.l0).getSpanStart(obj2)));
    }

    public static final int compare$2(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Editable) aComparatorS794S0100000_9.l0).getSpanStart(obj)), Integer.valueOf(((Editable) aComparatorS794S0100000_9.l0).getSpanStart(obj2)));
    }

    public static final int compare$0(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((EffectCategoryModel) aComparatorS794S0100000_9.l0).getEffects().indexOf(((Effect) obj).getEffectId())), Integer.valueOf(((EffectCategoryModel) aComparatorS794S0100000_9.l0).getEffects().indexOf(((Effect) obj2).getEffectId())));
    }

    public static final int compare$3(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        Double dValueOf;
        Double dValueOf2 = null;
        if (((PublishTitleTemplateComponent.TplItem) obj2).getTagType() != null) {
            dValueOf = Double.valueOf(((Number) MapsKt__MapsKt.getValue((Map) aComparatorS794S0100000_9.l0, r1)).floatValue());
        } else {
            dValueOf = null;
        }
        if (((PublishTitleTemplateComponent.TplItem) obj).getTagType() != null) {
            dValueOf2 = Double.valueOf(((Number) MapsKt__MapsKt.getValue((Map) aComparatorS794S0100000_9.l0, r1)).floatValue());
        }
        return ComparisonsKt__ComparisonsKt.compareValues(dValueOf, dValueOf2);
    }

    public static final int compare$4(AComparatorS794S0100000_9 aComparatorS794S0100000_9, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS794S0100000_9.l0).compare(obj, obj2);
        if (iCompare == 0) {
            String[] strArr = PublishTitleTemplateComponent.n;
            return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(ArraysKt___ArraysKt.indexOf(strArr, ((PublishTitleTemplateComponent.TplItem) obj).getTagType())), Integer.valueOf(ArraysKt___ArraysKt.indexOf(strArr, ((PublishTitleTemplateComponent.TplItem) obj2).getTagType())));
        }
        return iCompare;
    }
}
