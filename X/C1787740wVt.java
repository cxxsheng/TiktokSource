package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787740wVt<T, C> implements InterfaceC1712690uYq {
    public final T LIZIZ;
    public final WeakReference<C> LIZJ;
    public Function2<? super C, ? super T, Unit> LIZLLL;
    public final TreeMap<String, C1787750wVu> LJ = new TreeMap<>();

    public final void LJ() {
        Function2<? super C, ? super T, Unit> function2 = this.LIZLLL;
        if (function2 == null) {
            return;
        }
        C c = this.LIZJ.get();
        if (c == null) {
            this.LIZLLL = null;
        } else {
            if (LJFF()) {
                return;
            }
            function2.invoke(c, this.LIZIZ);
        }
    }

    public final boolean LJFF() {
        Collection<C1787750wVu> collectionValues = this.LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (C1787750wVu c1787750wVu : collectionValues) {
            if (!c1787750wVu.LIZ || !c1787750wVu.LIZIZ || !c1787750wVu.LIZJ || !c1787750wVu.LIZLLL) {
                return true;
            }
        }
        return false;
    }

    public final void LJI(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.LJ.clear();
        Iterator<T> it = keys.iterator();
        while (it.hasNext()) {
            this.LJ.put(it.next(), new C1787750wVu(0));
        }
    }

    @Override // X.InterfaceC1712690uYq
    public final void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1787750wVu c1787750wVu = this.LJ.get(key);
        if (c1787750wVu == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no waitInfo found for ");
            sb.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        if (c1787750wVu.LIZ && c1787750wVu.LIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isUserDone is true for ");
            sb2.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb2)));
            return;
        }
        c1787750wVu.LIZ = true;
        c1787750wVu.LIZIZ = true;
        LJ();
    }

    @Override // X.InterfaceC1712690uYq
    public final void LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1787750wVu c1787750wVu = this.LJ.get(key);
        if (c1787750wVu == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no waitInfo found for ");
            sb.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        if (c1787750wVu.LIZJ && c1787750wVu.LIZLLL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isMemberDone is true for ");
            sb2.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb2)));
            return;
        }
        c1787750wVu.LIZJ = true;
        c1787750wVu.LIZLLL = true;
        LJ();
    }

    @Override // X.InterfaceC1712690uYq
    public final void LIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1787750wVu c1787750wVu = this.LJ.get(key);
        if (c1787750wVu == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no waitInfo found for ");
            sb.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        c1787750wVu.LIZ = true;
        c1787750wVu.LIZIZ = !z;
    }

    @Override // X.InterfaceC1712690uYq
    public final void LIZIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        C1787750wVu c1787750wVu = this.LJ.get(key);
        if (c1787750wVu == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no waitInfo found for ");
            sb.append(key);
            Logger.throwException(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        c1787750wVu.LIZJ = true;
        c1787750wVu.LIZLLL = !z;
    }

    public C1787740wVt(C c, T t2, Function2<? super C, ? super T, Unit> function2) {
        this.LIZIZ = t2;
        this.LIZJ = new WeakReference<>(c);
        this.LIZLLL = function2;
    }
}
