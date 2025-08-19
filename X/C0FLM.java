package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FLM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FLM implements C0F8F, Iterable<Map.Entry<? extends C0FLQ<?>, ? extends Object>>, KMappedMarker {
    public final Map<C0FLQ<?>, Object> a = new LinkedHashMap();
    public boolean b;
    public boolean c;

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<? extends C0FLQ<?>, ? extends Object>> iterator() {
        return ((LinkedHashMap) this.a).entrySet().iterator();
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.a.hashCode() * 31;
        int i2 = 1231;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (iHashCode + i) * 31;
        if (!this.c) {
            i2 = 1237;
        }
        return i3 + i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.b) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.c) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : ((LinkedHashMap) this.a).entrySet()) {
            C0FLQ c0flq = (C0FLQ) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(c0flq.LIZ);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FLO.LIZ(this));
        sb2.append("{ ");
        sb2.append((Object) sb);
        sb2.append(" }");
        return StringBuilderCache.release(sb2);
    }

    public final <T> boolean LIZLLL(C0FLQ<T> c0flq) {
        return this.a.containsKey(c0flq);
    }

    public final <T> T LJ(C0FLQ<T> c0flq) {
        T t2 = (T) ((LinkedHashMap) this.a).get(c0flq);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key not present: ");
        sb.append(c0flq);
        sb.append(" - consider getOrElse or getOrNull");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FLM)) {
            return false;
        }
        C0FLM c0flm = (C0FLM) obj;
        if (Intrinsics.areEqual(this.a, c0flm.a) && this.b == c0flm.b && this.c == c0flm.c) {
            return true;
        }
        return false;
    }

    public final <T> T LJI(C0FLQ<T> c0flq, Function0<? extends T> function0) {
        T t2 = (T) ((LinkedHashMap) this.a).get(c0flq);
        if (t2 == null) {
            return function0.invoke();
        }
        return t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0F8F
    public final <T> void LIZ(C0FLQ<T> c0flq, T t2) {
        if ((t2 instanceof C392750FLi) && LIZLLL(c0flq)) {
            Object obj = ((LinkedHashMap) this.a).get(c0flq);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            C392750FLi c392750FLi = (C392750FLi) obj;
            Map<C0FLQ<?>, Object> map = this.a;
            C392750FLi c392750FLi2 = (C392750FLi) t2;
            String str = c392750FLi2.LIZ;
            if (str == null) {
                str = c392750FLi.LIZ;
            }
            Function function = c392750FLi2.LIZIZ;
            if (function == null) {
                function = c392750FLi.LIZIZ;
            }
            map.put(c0flq, new C392750FLi(str, function));
            return;
        }
        this.a.put(c0flq, t2);
    }
}
