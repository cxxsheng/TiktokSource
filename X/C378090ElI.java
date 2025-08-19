package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ElI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378090ElI<V> {
    public static final /* synthetic */ int LIZJ = 0;
    public final V LIZ;
    public final LocalizeException LIZIZ;

    public /* synthetic */ C378090ElI() {
        throw null;
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return LIZ();
    }

    public final String LIZ() {
        Integer numValueOf;
        if (LIZIZ()) {
            return "success";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail(code:");
        LocalizeException localizeException = this.LIZIZ;
        String message = null;
        if (localizeException != null) {
            numValueOf = Integer.valueOf(localizeException.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", msg:");
        LocalizeException localizeException2 = this.LIZIZ;
        if (localizeException2 != null) {
            message = localizeException2.getMessage();
        }
        sb.append(message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final <K> C378090ElI<K> LIZJ(Function1<? super V, ? extends K> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        if (LIZIZ()) {
            return new C378090ElI<>(mapper.invoke(this.LIZ), this.LIZIZ);
        }
        return new C378090ElI<>(null, this.LIZIZ);
    }

    public C378090ElI(V v, LocalizeException localizeException) {
        this.LIZ = v;
        this.LIZIZ = localizeException;
    }
}
