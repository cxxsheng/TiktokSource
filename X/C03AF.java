package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AF {
    public final /* synthetic */ List<C03AE> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C03AF(List<? extends C03AE> list) {
        this.LIZ = list;
    }

    public final <T extends C03AE> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            T t2 = (T) it.next();
            if (Intrinsics.areEqual(t2.getClass(), clazz)) {
                return t2;
            }
        }
        return null;
    }
}
