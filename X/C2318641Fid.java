package X;

import com.ss.ugc.android.davinciresource.jni.MapStringBool;
import java.util.Map;

/* renamed from: X.1Fid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2318641Fid implements Map.Entry<String, Boolean> {
    public MapStringBool.Iterator a;
    public final /* synthetic */ MapStringBool b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Boolean getValue() {
        return Boolean.valueOf(this.a.getValue());
    }

    public C2318641Fid(MapStringBool mapStringBool) {
        this.b = mapStringBool;
    }

    @Override // java.util.Map.Entry
    public final Boolean setValue(Boolean bool) {
        Boolean boolValueOf = Boolean.valueOf(this.a.getValue());
        this.a.setValue(bool.booleanValue());
        return boolValueOf;
    }
}
