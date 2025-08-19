package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310290k5o<T> {
    public final Function0<T> LIZ;
    public final List<T> LIZIZ;
    public int LIZJ;

    public final T LIZ() {
        if (this.LIZJ < ((ArrayList) this.LIZIZ).size()) {
            List<T> list = this.LIZIZ;
            int i = this.LIZJ;
            this.LIZJ = i + 1;
            return (T) ((ArrayList) list).get(i);
        }
        T tInvoke = this.LIZ.invoke();
        this.LIZJ++;
        ((ArrayList) this.LIZIZ).add(tInvoke);
        return tInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1310290k5o(Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = new ArrayList();
    }
}
