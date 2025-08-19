package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0oJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472830oJy {
    public final List<AbstractC1472860oK1> LIZ = new ArrayList();
    public int LIZIZ;

    public final void LIZ() {
        List<AbstractC1472860oK1> list = this.LIZ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        AbstractC1472860oK1 abstractC1472860oK1 = (AbstractC1472860oK1) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (abstractC1472860oK1 != null) {
            abstractC1472860oK1.LIZ(this);
        }
    }
}
