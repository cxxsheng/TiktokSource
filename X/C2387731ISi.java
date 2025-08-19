package X;

import com.ss.ugc.android.smartscan.jni.MapStringFloat;
import java.util.Map;

/* renamed from: X.1ISi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2387731ISi implements Map.Entry<String, Float> {
    public MapStringFloat.Iterator a;
    public final /* synthetic */ MapStringFloat b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Float getValue() {
        return Float.valueOf(this.a.getValue());
    }

    public C2387731ISi(MapStringFloat mapStringFloat) {
        this.b = mapStringFloat;
    }

    @Override // java.util.Map.Entry
    public final Float setValue(Float f) {
        Float fValueOf = Float.valueOf(this.a.getValue());
        this.a.setValue(f.floatValue());
        return fValueOf;
    }
}
