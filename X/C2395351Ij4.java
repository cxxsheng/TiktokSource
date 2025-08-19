package X;

import com.bytedance.ies.mediaprocessors.delegates_jni.MapStrStr;
import com.bytedance.ies.mediaprocessors.delegates_jni.MediaDelegatesJNI;
import java.util.Map;

/* renamed from: X.1Ij4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395351Ij4 implements Map.Entry<String, String> {
    public MapStrStr.Iterator a;
    public final /* synthetic */ MapStrStr b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        MapStrStr.Iterator iterator = this.a;
        return MediaDelegatesJNI.MapStrStr_Iterator_getKey(iterator.LIZ, iterator);
    }

    @Override // java.util.Map.Entry
    public final String getValue() {
        MapStrStr.Iterator iterator = this.a;
        return MediaDelegatesJNI.MapStrStr_Iterator_getValue(iterator.LIZ, iterator);
    }

    public C2395351Ij4(MapStrStr mapStrStr) {
        this.b = mapStrStr;
    }

    @Override // java.util.Map.Entry
    public final String setValue(String str) {
        MapStrStr.Iterator iterator = this.a;
        String strMapStrStr_Iterator_getValue = MediaDelegatesJNI.MapStrStr_Iterator_getValue(iterator.LIZ, iterator);
        MapStrStr.Iterator iterator2 = this.a;
        MediaDelegatesJNI.MapStrStr_Iterator_setValue(iterator2.LIZ, iterator2, str);
        return strMapStrStr_Iterator_getValue;
    }
}
