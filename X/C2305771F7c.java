package X;

import Y.AObjectS52S0000000_50;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;

/* renamed from: X.1F7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305771F7c {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS52S0000000_50(22));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS52S0000000_50(24));
    public static final C2305961F7v LIZJ = new C2305961F7v(null, null, null, null);

    public static final void LIZ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can not create a ");
        sb.append(name);
        sb.append(" from the given input: the field ");
        sb.append(name);
        sb.append(" is missing");
        throw new DateTimeFormatException(StringBuilderCache.release(sb));
    }
}
