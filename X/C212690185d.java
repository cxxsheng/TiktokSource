package X;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collection;

/* renamed from: X.185d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212690185d {
    public static C212689185c LIZ(Collection collection, Predicate predicate) {
        if (collection instanceof C212689185c) {
            C212689185c c212689185c = (C212689185c) collection;
            c212689185c.getClass();
            return new C212689185c(c212689185c.a, Predicates.and(c212689185c.b, predicate));
        }
        Preconditions.checkNotNull(collection);
        Preconditions.checkNotNull(predicate);
        return new C212689185c(collection, predicate);
    }
}
