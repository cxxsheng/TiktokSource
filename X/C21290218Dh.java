package X;

import java.util.Map;

/* renamed from: X.18Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21290218Dh implements Map.Entry<String, Long> {
    public Map.Entry<String, ?> a;

    @Override // java.util.Map.Entry
    public final String getKey() {
        Map.Entry<String, ?> entry = this.a;
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    @Override // java.util.Map.Entry
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Long getValue() {
        Map.Entry<String, ?> entry = this.a;
        if (entry != null && (entry.getValue() instanceof Long)) {
            return (Long) this.a.getValue();
        }
        return -1L;
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Long setValue(Long l) {
        return null;
    }
}
