package X;

import com.google.gson.JsonElement;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C650202Yv implements Map.Entry<String, Object>, KMappedMarker {
    public final /* synthetic */ Map.Entry<String, JsonElement> a;

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final String getKey() {
        String key = this.a.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
        return key;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        JsonElement value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        return C650302Yw.LIZ(value);
    }

    public C650202Yv(Map.Entry<String, JsonElement> entry) {
        this.a = entry;
    }
}
