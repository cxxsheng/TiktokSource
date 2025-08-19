package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1157604Xz {
    public static final ArrayList<Class<? extends Object>> LIZ = new ArrayList<>();

    public static void LIZ(Class method) {
        Intrinsics.checkNotNullParameter(method, "method");
        ArrayList<Class<? extends Object>> arrayList = LIZ;
        if (!arrayList.contains(method)) {
            arrayList.add(method);
        }
    }
}
