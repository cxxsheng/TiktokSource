package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529630pna {
    public static final C1529620pnZ LIZLLL = new C1529620pnZ();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheIdentifier(baseUrl='");
        sb.append(this.LIZ);
        sb.append("', queryString='");
        sb.append(this.LIZIZ);
        sb.append("', userAgent='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1529630pna.class, cls)) {
            return false;
        }
        if (obj != null) {
            C1529630pna c1529630pna = (C1529630pna) obj;
            if (!(!Intrinsics.areEqual(this.LIZ, c1529630pna.LIZ)) && !(!Intrinsics.areEqual(this.LIZIZ, c1529630pna.LIZIZ)) && !(!Intrinsics.areEqual(this.LIZJ, c1529630pna.LIZJ))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.forest.utils.CacheIdentifier");
    }

    public C1529630pna(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
