package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0o2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462120o2h {
    public final List<AbstractC1462130o2i> LIZ = new ArrayList();
    public int LIZIZ;

    public final void LIZ() {
        List<AbstractC1462130o2i> list = this.LIZ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        AbstractC1462130o2i abstractC1462130o2i = (AbstractC1462130o2i) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (abstractC1462130o2i != null) {
            abstractC1462130o2i.LIZ(this);
        }
    }
}
