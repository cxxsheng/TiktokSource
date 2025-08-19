package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Exx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385940Exx<T> extends C0FH9<T> {
    public C385940Exx(Function0<? extends T> function0) {
        super(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC212594181l
    public final C0EV9<T> LIZ(final T t2, C0EV9<? extends T> c0ev9) {
        if (c0ev9 != 0 && Intrinsics.areEqual(c0ev9.getValue(), t2)) {
            return c0ev9;
        }
        return new C0EV9<T>(t2) { // from class: X.0975
            public final T a;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AnonymousClass0975) && Intrinsics.areEqual(this.a, ((AnonymousClass0975) obj).a);
            }

            public final int hashCode() {
                T t3 = this.a;
                if (t3 == null) {
                    return 0;
                }
                return t3.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StaticValueHolder(value=");
                sb.append(this.a);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0EV9
            public final T getValue() {
                return this.a;
            }

            {
                this.a = t2;
            }
        };
    }
}
