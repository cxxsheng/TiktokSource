package X;

import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.UIAnnotationOptionListUIMore;

/* renamed from: X.1FDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2307441FDn extends C1FDP<UIAnnotationOptionListUIMore> {
    public final String[] LIZ() {
        T t2 = this.LIZ;
        if (t2 != 0) {
            EEStdStringVector currentValue = ((UIAnnotationOptionListUIMore) t2).getCurrentValue();
            String[] strArr = new String[currentValue.size()];
            currentValue.toArray(strArr);
            return strArr;
        }
        return new String[0];
    }

    public final String[] LIZIZ() {
        T t2 = this.LIZ;
        if (t2 != 0) {
            EEStdStringVector lastValue = ((UIAnnotationOptionListUIMore) t2).getLastValue();
            String[] strArr = new String[lastValue.size()];
            lastValue.toArray(strArr);
            return strArr;
        }
        return new String[0];
    }

    public AbstractC2307441FDn(UIAnnotationOptionListUIMore uIAnnotationOptionListUIMore) {
        super(uIAnnotationOptionListUIMore);
    }
}
