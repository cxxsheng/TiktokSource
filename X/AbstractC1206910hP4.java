package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1206910hP4<T> implements InterfaceC1195490h6e<T> {
    public T LIZ;
    public final List<InterfaceC1206940hP7<T>> LIZIZ = new ArrayList();

    public final void LIZ(InterfaceC1206940hP7<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LIZIZ).add(observer);
    }

    public final void LIZIZ(T t2) {
        if (!(!Intrinsics.areEqual(t2, this.LIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state not change and not notify, state=");
            sb.append(t2);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            return;
        }
        T t3 = this.LIZ;
        this.LIZ = t2;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1206940hP7) it.next()).LLIZ(t3, t2);
        }
    }
}
