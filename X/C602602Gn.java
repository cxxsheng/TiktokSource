package X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602602Gn {
    public static final <T> int LIZ(List<? extends T> list, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (predicate.invoke(list.get(i)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }
}
