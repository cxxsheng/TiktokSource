package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711140uWL {
    public static final Map<Context, C1711130uWK> LIZ = new LinkedHashMap();
    public static int LIZIZ = 100;

    public static Context LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<Context, C1711130uWK> map = LIZ;
        C1711130uWK c1711130uWK = (C1711130uWK) ((LinkedHashMap) map).get(context);
        if (c1711130uWK != null) {
            return c1711130uWK.b;
        }
        if (context instanceof FragmentActivity) {
            C1711130uWK c1711130uWK2 = new C1711130uWK((FragmentActivity) context);
            map.put(context, c1711130uWK2);
            return c1711130uWK2.b;
        }
        return context;
    }
}
