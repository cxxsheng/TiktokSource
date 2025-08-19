package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137240fah {
    public static final boolean LIZ(C1137370fau c1137370fau, String newScene) {
        List<String> list;
        Intrinsics.checkNotNullParameter(newScene, "newScene");
        if (c1137370fau != null && (list = c1137370fau.LIZ) != null) {
            return list.contains(newScene);
        }
        return false;
    }
}
