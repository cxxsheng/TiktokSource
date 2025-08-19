package X;

import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMoreAlgorithmRequirement;

/* renamed from: X.1FDN, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FDN extends C1FDP<UIAnnotationAssetUIMore> {
    public final C1FDB LIZIZ;

    public final String[] LIZ() {
        T t2 = this.LIZ;
        if (t2 != 0) {
            EEStdStringVector currentValue = ((UIAnnotationAssetUIMore) t2).getCurrentValue();
            String[] strArr = new String[currentValue.size()];
            currentValue.toArray(strArr);
            return strArr;
        }
        return new String[0];
    }

    public final String[] LIZIZ() {
        T t2 = this.LIZ;
        if (t2 != 0) {
            EEStdStringVector lastValue = ((UIAnnotationAssetUIMore) t2).getLastValue();
            String[] strArr = new String[lastValue.size()];
            lastValue.toArray(strArr);
            return strArr;
        }
        return new String[0];
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FDB] */
    public C1FDN(UIAnnotationAssetUIMore uIAnnotationAssetUIMore) {
        super(uIAnnotationAssetUIMore);
        if (uIAnnotationAssetUIMore == null) {
            return;
        }
        final UIAnnotationAssetUIMoreAlgorithmRequirement algorithmRequirement = uIAnnotationAssetUIMore.getAlgorithmRequirement();
        this.LIZIZ = new C1FDE(algorithmRequirement) { // from class: X.1FDB
        };
    }
}
