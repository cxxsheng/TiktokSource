package X;

import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.google.gson.JsonElement;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.02Z1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Z1 implements Map.Entry<String, Object>, KMappedMarker {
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
        return UtilsKt.LIZLLL(value);
    }

    public C02Z1(Map.Entry<String, JsonElement> entry) {
        this.a = entry;
    }
}
