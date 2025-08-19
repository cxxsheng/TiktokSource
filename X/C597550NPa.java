package X;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597550NPa {
    public static void LIZ(ArrayDeque arrayDeque, String element) {
        Intrinsics.checkNotNullParameter(arrayDeque, "<this>");
        Intrinsics.checkNotNullParameter(element, "element");
        if (arrayDeque.size() >= 20) {
            arrayDeque.removeLast();
        }
        arrayDeque.addFirst(element);
    }
}
