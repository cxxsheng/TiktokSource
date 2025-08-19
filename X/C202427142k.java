package X;

import androidx.core.util.Predicate;

/* renamed from: X.142k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202427142k extends C141Y {
    public static final C202433142q LJFF = new Predicate<Object>() { // from class: X.142q
        @Override // androidx.core.util.Predicate
        public final /* synthetic */ Predicate<Object> and(Predicate<? super Object> predicate) {
            return Predicate.CC.$default$and(this, predicate);
        }

        @Override // androidx.core.util.Predicate
        public final /* synthetic */ Predicate<Object> negate() {
            return Predicate.CC.$default$negate(this);
        }

        @Override // androidx.core.util.Predicate
        public final /* synthetic */ Predicate<Object> or(Predicate<? super Object> predicate) {
            return Predicate.CC.$default$or(this, predicate);
        }

        @Override // androidx.core.util.Predicate
        public final boolean test(Object obj) {
            C939740aS9 c939740aS9;
            if (!(obj instanceof C141Y) || (c939740aS9 = ((C141Y) obj).LIZIZ) == null || !c939740aS9.LJII()) {
                return false;
            }
            return true;
        }
    };
}
