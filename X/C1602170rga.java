package X;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0rga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602170rga {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<AbstractC1602080rgR> LIZ;

    public C1602170rga(List list) {
        this.LIZ = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Function1<? super AbstractC1602080rgR, Unit> function1) {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }
}
