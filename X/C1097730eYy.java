package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097730eYy {
    public static final void LIZ(int i, int i2, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size() && i2 >= 0 && i2 < list.size()) {
            Object obj = list.get(i);
            list.set(i, list.get(i2));
            list.set(i2, obj);
        }
    }
}
