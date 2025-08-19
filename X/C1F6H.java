package X;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: Add missing generic type declarations: [CLS] */
/* renamed from: X.1F6H, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6H<CLS> implements Map.Entry<Class<CLS>, String>, KMappedMarker {
    public final /* synthetic */ Class<CLS> a;
    public final /* synthetic */ String b;

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ String setValue(String str) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final String getValue() {
        return this.b;
    }

    public C1F6H(Class<CLS> cls, String str) {
        this.a = cls;
        this.b = str;
    }
}
