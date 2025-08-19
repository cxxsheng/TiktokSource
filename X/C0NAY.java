package X;

import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAY {
    public static final C0NAZ<String, Pair<Object, Boolean>> LIZ = new C0NAZ<>();

    public static boolean LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strLIZ = UriUtilKt.LIZ(schema);
        if (strLIZ == null) {
            return false;
        }
        C0NAZ<String, Pair<Object, Boolean>> c0naz = LIZ;
        if (!c0naz.LIZ.containsKey(strLIZ) && !c0naz.LIZIZ.containsKey(strLIZ)) {
            return false;
        }
        return true;
    }
}
