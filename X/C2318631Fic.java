package X;

import com.ss.ugc.android.davinciresource.jni.MapStringInt64;
import java.util.Map;

/* renamed from: X.1Fic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2318631Fic implements Map.Entry<String, Long> {
    public MapStringInt64.Iterator a;
    public final /* synthetic */ MapStringInt64 b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Long getValue() {
        return Long.valueOf(this.a.getValue());
    }

    public C2318631Fic(MapStringInt64 mapStringInt64) {
        this.b = mapStringInt64;
    }

    @Override // java.util.Map.Entry
    public final Long setValue(Long l) {
        Long lValueOf = Long.valueOf(this.a.getValue());
        this.a.setValue(l.longValue());
        return lValueOf;
    }
}
