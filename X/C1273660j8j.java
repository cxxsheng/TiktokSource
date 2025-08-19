package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273660j8j {
    public final int LIZ;
    public int LIZIZ;
    public final List<AbstractC1273700j8n> LIZJ;

    public C1273660j8j() {
        this(100);
    }

    public C1273660j8j(int i) {
        this.LIZ = i;
        this.LIZJ = new ArrayList();
    }

    public final void LIZ(AbstractC1273700j8n perfInfo) {
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        int size = ((ArrayList) this.LIZJ).size();
        int i = this.LIZ;
        if (size < i) {
            ((ArrayList) this.LIZJ).add(perfInfo);
            return;
        }
        List<AbstractC1273700j8n> list = this.LIZJ;
        int i2 = this.LIZIZ;
        this.LIZIZ = i2 + 1;
        AbstractC1273700j8n abstractC1273700j8n = (AbstractC1273700j8n) ((ArrayList) list).get(i2 % i);
        if (abstractC1273700j8n != null) {
            abstractC1273700j8n.LIZIZ = null;
            C1273710j8o.LIZ.put(Integer.valueOf(abstractC1273700j8n.LIZIZ().getValue()), abstractC1273700j8n);
        }
        List<AbstractC1273700j8n> list2 = this.LIZJ;
        int i3 = this.LIZIZ;
        this.LIZIZ = i3 + 1;
        ((ArrayList) list2).set(i3 % this.LIZ, perfInfo);
    }
}
