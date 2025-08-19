package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20108813fP<T> {
    public final int LIZ;
    public final InterfaceC20111013fl<T> LIZIZ;
    public final Queue<T> LIZJ;

    public final int LIZJ() {
        return ((LinkedList) this.LIZJ).size();
    }

    public final T LIZLLL() {
        return (T) ((LinkedList) this.LIZJ).poll();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachePoolImpl@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" [\n");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        for (T t2 : this.LIZJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('\t');
            sb3.append(t2);
            sb3.append(",\n");
            sb2.append(StringBuilderCache.release(sb3));
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean LIZIZ(T t2) {
        if (t2 == null) {
            return false;
        }
        return ((LinkedList) this.LIZJ).remove(t2);
    }

    public final void LIZ(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public final T LJ(Function1<? super T, Boolean> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        for (T t2 : this.LIZJ) {
            if (filter.invoke(t2).booleanValue()) {
                if (t2 != 0) {
                    ((LinkedList) this.LIZJ).remove(t2);
                }
                return t2;
            }
        }
        return null;
    }

    public C20108813fP(int i, C20108913fQ trimPolicy) {
        Intrinsics.checkNotNullParameter(trimPolicy, "trimPolicy");
        this.LIZ = i;
        this.LIZIZ = trimPolicy;
        this.LIZJ = new LinkedList();
    }
}
