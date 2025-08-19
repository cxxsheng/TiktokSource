package X;

import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276800jDn {
    public static final ConcurrentHashSet<String> LIZ = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();

    public static void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator<String> it = LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next();
        }
        Iterator<String> it2 = LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
