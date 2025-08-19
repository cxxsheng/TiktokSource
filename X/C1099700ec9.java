package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ec9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099700ec9<T> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final T LIZ;
    public final PigeonError LIZIZ;
    public final T LIZJ;

    public /* synthetic */ C1099700ec9() {
        throw null;
    }

    public final PigeonError LIZIZ() {
        if (this.LIZ == null && this.LIZIZ == null) {
            PigeonError pigeonError = new PigeonError(10500);
            pigeonError.LIZJ = "empty data!";
            return pigeonError;
        }
        return this.LIZIZ;
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonDataContainer(data=");
        sb.append(this.LIZJ);
        sb.append(", error=");
        sb.append(LIZIZ());
        sb.append(", isMyErrorNull=");
        if (this.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final <E> C1099700ec9<E> LIZ(Function1<? super T, ? extends E> mapFunc) {
        Intrinsics.checkNotNullParameter(mapFunc, "mapFunc");
        T t2 = this.LIZ;
        if (t2 == null) {
            return new C1099700ec9<>(null, this.LIZIZ);
        }
        return new C1099700ec9<>(mapFunc.invoke(t2), this.LIZIZ);
    }

    public C1099700ec9(T t2, PigeonError pigeonError) {
        this.LIZ = t2;
        this.LIZIZ = pigeonError;
        this.LIZJ = t2;
    }
}
