package X;

import com.google.common.collect.CompactLinkedHashMap;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.1G6P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G6P extends C1G6R<Object> {
    public final /* synthetic */ int LIZ = 8;

    @Override // X.C1G6R
    public final <K, V> Map<K, Collection<V>> LIZ() {
        return CompactLinkedHashMap.createWithExpectedSize(this.LIZ);
    }
}
