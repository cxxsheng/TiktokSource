package X;

import com.bytedance.ies.mediaprocessors.extractor_jni.MPFeatureExtractorJNI;
import com.bytedance.ies.mediaprocessors.extractor_jni.StringStringMap;
import java.util.Map;

/* renamed from: X.1Ij1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395321Ij1 implements Map.Entry<String, String> {
    public StringStringMap.Iterator a;
    public final /* synthetic */ StringStringMap b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        StringStringMap.Iterator iterator = this.a;
        return MPFeatureExtractorJNI.StringStringMap_Iterator_getKey(iterator.LIZ, iterator);
    }

    @Override // java.util.Map.Entry
    public final String getValue() {
        StringStringMap.Iterator iterator = this.a;
        return MPFeatureExtractorJNI.StringStringMap_Iterator_getValue(iterator.LIZ, iterator);
    }

    public C2395321Ij1(StringStringMap stringStringMap) {
        this.b = stringStringMap;
    }

    @Override // java.util.Map.Entry
    public final String setValue(String str) {
        StringStringMap.Iterator iterator = this.a;
        String strStringStringMap_Iterator_getValue = MPFeatureExtractorJNI.StringStringMap_Iterator_getValue(iterator.LIZ, iterator);
        StringStringMap.Iterator iterator2 = this.a;
        MPFeatureExtractorJNI.StringStringMap_Iterator_setValue(iterator2.LIZ, iterator2, str);
        return strStringStringMap_Iterator_getValue;
    }
}
