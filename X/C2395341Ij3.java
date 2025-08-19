package X;

import com.ss.ugc.android.smartscan.jni.MapStringString;
import java.util.Map;

/* renamed from: X.1Ij3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2395341Ij3 implements Map.Entry<String, String> {
    public MapStringString.Iterator a;
    public final /* synthetic */ MapStringString b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final String getValue() {
        return this.a.getValue();
    }

    public C2395341Ij3(MapStringString mapStringString) {
        this.b = mapStringString;
    }

    @Override // java.util.Map.Entry
    public final String setValue(String str) {
        String value = this.a.getValue();
        this.a.setValue(str);
        return value;
    }
}
