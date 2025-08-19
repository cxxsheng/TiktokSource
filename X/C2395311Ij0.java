package X;

import com.bytedance.ies.mediaprocessors.extractor_jni.MPFeatureExtractorJNI;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringLongMap;
import java.util.Map;

/* renamed from: X.1Ij0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395311Ij0 implements Map.Entry<String, Long> {
    public StringLongMap.Iterator a;
    public final /* synthetic */ StringLongMap b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        StringLongMap.Iterator iterator = this.a;
        return MPFeatureExtractorJNI.StringLongMap_Iterator_getKey(iterator.LIZ, iterator);
    }

    @Override // java.util.Map.Entry
    public final Long getValue() {
        StringLongMap.Iterator iterator = this.a;
        return Long.valueOf(MPFeatureExtractorJNI.StringLongMap_Iterator_getValue(iterator.LIZ, iterator));
    }

    public C2395311Ij0(StringLongMap stringLongMap) {
        this.b = stringLongMap;
    }

    @Override // java.util.Map.Entry
    public final Long setValue(Long l) {
        StringLongMap.Iterator iterator = this.a;
        Long lValueOf = Long.valueOf(MPFeatureExtractorJNI.StringLongMap_Iterator_getValue(iterator.LIZ, iterator));
        StringLongMap.Iterator iterator2 = this.a;
        MPFeatureExtractorJNI.StringLongMap_Iterator_setValue(iterator2.LIZ, iterator2, l.longValue());
        return lValueOf;
    }
}
