package X;

import java.util.Collection;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1100704Cc {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T> Collection<T> LIZ(Collection<? extends T> collection, Collection<? extends T> collection2) {
        if (collection == 0) {
            return collection2;
        }
        if (collection2 == 0) {
            return collection;
        }
        return CollectionsKt___CollectionsKt.plus((Collection) collection, (Iterable) collection2);
    }
}
