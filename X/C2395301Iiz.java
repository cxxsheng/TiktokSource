package X;

import com.bytedance.ies.mediaprocessors.extractor_jni.MPFeatureExtractorJNI;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringFloatMap;
import java.util.Map;

/* renamed from: X.1Iiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395301Iiz implements Map.Entry<String, Float> {
    public StringFloatMap.Iterator a;
    public final /* synthetic */ StringFloatMap b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        StringFloatMap.Iterator iterator = this.a;
        return MPFeatureExtractorJNI.StringFloatMap_Iterator_getKey(iterator.LIZ, iterator);
    }

    @Override // java.util.Map.Entry
    public final Float getValue() {
        StringFloatMap.Iterator iterator = this.a;
        return Float.valueOf(MPFeatureExtractorJNI.StringFloatMap_Iterator_getValue(iterator.LIZ, iterator));
    }

    public C2395301Iiz(StringFloatMap stringFloatMap) {
        this.b = stringFloatMap;
    }

    @Override // java.util.Map.Entry
    public final Float setValue(Float f) {
        StringFloatMap.Iterator iterator = this.a;
        Float fValueOf = Float.valueOf(MPFeatureExtractorJNI.StringFloatMap_Iterator_getValue(iterator.LIZ, iterator));
        StringFloatMap.Iterator iterator2 = this.a;
        MPFeatureExtractorJNI.StringFloatMap_Iterator_setValue(iterator2.LIZ, iterator2, f.floatValue());
        return fValueOf;
    }
}
