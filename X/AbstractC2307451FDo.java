package X;

import com.bytedance.ies.effecteditor.swig.UIAnnotationSliderUIMore;

/* renamed from: X.1FDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2307451FDo extends C1FDP<UIAnnotationSliderUIMore> {
    public final Double LIZ() {
        double currentValue;
        T t2 = this.LIZ;
        if (t2 != 0) {
            currentValue = ((UIAnnotationSliderUIMore) t2).getCurrentValue();
        } else {
            currentValue = 0.0d;
        }
        return Double.valueOf(currentValue);
    }

    public final Double LIZIZ() {
        double lastValue;
        T t2 = this.LIZ;
        if (t2 != 0) {
            lastValue = ((UIAnnotationSliderUIMore) t2).getLastValue();
        } else {
            lastValue = 0.0d;
        }
        return Double.valueOf(lastValue);
    }

    public AbstractC2307451FDo(UIAnnotationSliderUIMore uIAnnotationSliderUIMore) {
        super(uIAnnotationSliderUIMore);
    }
}
