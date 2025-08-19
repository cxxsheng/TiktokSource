package X;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Apo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278970Apo {
    public static C278970Apo LIZIZ;
    public final LinkedHashSet<Long> LIZ = new LinkedHashSet<>();

    public C278970Apo() {
        new LinkedHashMap();
    }

    public final void LIZ(int i, long j) {
        if (i == -1) {
            if (this.LIZ.size() > 100) {
                LinkedHashSet<Long> linkedHashSet = this.LIZ;
                linkedHashSet.remove(CollectionsKt___CollectionsKt.first(linkedHashSet));
            }
            this.LIZ.add(Long.valueOf(j));
            return;
        }
        this.LIZ.remove(Long.valueOf(j));
    }
}
