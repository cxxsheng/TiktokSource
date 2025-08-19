package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380880Epn<V> {
    public static final /* synthetic */ int LIZJ = 0;
    public final V LIZ;
    public final Exception LIZIZ;

    public /* synthetic */ C380880Epn() {
        throw null;
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String message;
        if (LIZIZ()) {
            return "success";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail:");
        Exception exc = this.LIZIZ;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final <K> C380880Epn<K> LIZJ(Function1<? super V, ? extends K> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        if (LIZIZ()) {
            return new C380880Epn<>(mapper.invoke(this.LIZ), this.LIZIZ);
        }
        return new C380880Epn<>(null, this.LIZIZ);
    }

    public static String LIZ(C380880Epn c380880Epn) {
        String message = null;
        if (c380880Epn.LIZIZ()) {
            if (c380880Epn.LIZ instanceof List) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("success:");
                sb.append(((List) c380880Epn.LIZ).size());
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("success:");
            V v = c380880Epn.LIZ;
            if (v != null) {
                message = v.toString();
            }
            sb2.append(message);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fail:");
        Exception exc = c380880Epn.LIZIZ;
        if (exc != null) {
            message = exc.getMessage();
        }
        sb3.append(message);
        sb3.append(')');
        return StringBuilderCache.release(sb3);
    }

    public C380880Epn(V v, Exception exc) {
        this.LIZ = v;
        this.LIZIZ = exc;
    }
}
