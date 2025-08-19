package X;

import com.bytedance.android.live.browser.ReadonlyJSONObjectMap;
import com.bytedance.android.live.browser.UtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1816, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1816 implements Map.Entry<String, Object>, KMappedMarker {
    public final /* synthetic */ String a;
    public final /* synthetic */ ReadonlyJSONObjectMap b;

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final String getKey() {
        String str = this.a;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object objOpt = this.b.a.opt(this.a);
        if (objOpt != null) {
            return UtilsKt.LIZ(objOpt);
        }
        return null;
    }

    public AnonymousClass1816(String str, ReadonlyJSONObjectMap readonlyJSONObjectMap) {
        this.a = str;
        this.b = readonlyJSONObjectMap;
    }
}
