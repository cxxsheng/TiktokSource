package X;

import com.bytedance.android.annie.param.ReadonlyJSONObjectMap;
import com.bytedance.android.annie.param.UtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1815, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1815 implements Map.Entry<String, Object>, KMappedMarker {
    public final /* synthetic */ String a;
    public final /* synthetic */ ReadonlyJSONObjectMap b;

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final String getKey() {
        String it = this.a;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return it;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object objOpt = this.b.a.opt(this.a);
        if (objOpt != null) {
            return UtilsKt.LJFF(objOpt);
        }
        return null;
    }

    public AnonymousClass1815(String str, ReadonlyJSONObjectMap readonlyJSONObjectMap) {
        this.a = str;
        this.b = readonlyJSONObjectMap;
    }
}
