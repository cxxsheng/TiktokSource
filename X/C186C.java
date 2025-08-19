package X;

import com.google.common.collect.ImmutableListMultimap;
import java.util.Map;

/* renamed from: X.186C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186C<K, V> extends C186A<K, V> {
    public final ImmutableListMultimap<K, V> LIZLLL() {
        return ImmutableListMultimap.fromMapEntries(this.LIZ.entrySet(), null);
    }

    @Override // X.C186A
    public final void LIZJ(Map.Entry entry) {
        super.LIZJ(entry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C186A
    public final C186A LIZIZ(Object obj, Object obj2) {
        super.LIZIZ(obj, obj2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Object obj, Object obj2) {
        super.LIZIZ(obj, obj2);
    }
}
