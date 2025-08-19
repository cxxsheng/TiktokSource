package X;

import com.bytedance.forest.model.RequestParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530610ppA {
    public final String LIZ;
    public final RequestParams LIZIZ;
    public final C1529630pna LIZJ;
    public final C1530620ppB LIZLLL;

    public final int hashCode() {
        return this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadTask@");
        sb.append(hashCode());
        sb.append("(key=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(", delegate=");
        sb.append(this.LIZLLL);
        sb.append(')');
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
        if (!Intrinsics.areEqual(C1530610ppA.class, cls)) {
            return false;
        }
        if (obj != null) {
            if (!(!Intrinsics.areEqual(this.LIZJ, ((C1530610ppA) obj).LIZJ))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.forest.preload.PreloadTask");
    }

    public C1530610ppA(String str, RequestParams requestParams, C1529630pna c1529630pna, C1530620ppB c1530620ppB) {
        this.LIZ = str;
        this.LIZIZ = requestParams;
        this.LIZJ = c1529630pna;
        this.LIZLLL = c1530620ppB;
    }
}
