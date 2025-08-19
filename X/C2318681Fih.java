package X;

import com.ss.ugc.android.davinciresource.jni.MapStringString;
import java.util.Map;

/* renamed from: X.1Fih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2318681Fih implements Map.Entry<String, String> {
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

    public C2318681Fih(MapStringString mapStringString) {
        this.b = mapStringString;
    }

    @Override // java.util.Map.Entry
    public final String setValue(String str) {
        String value = this.a.getValue();
        this.a.setValue(str);
        return value;
    }
}
