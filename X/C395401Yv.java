package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C395401Yv {
    public static final C395401Yv LIZ = new C395401Yv();
    public static volatile List<Function2<Integer, JSONObject, Unit>> LIZIZ = new ArrayList();

    public final void LIZ(int i, JSONObject extra) {
        List<Function2<Integer, JSONObject, Unit>> list;
        Intrinsics.checkNotNullParameter(extra, "extra");
        synchronized (this) {
            list = LIZIZ;
            LIZIZ = null;
        }
        if (list != null) {
            Iterator<Function2<Integer, JSONObject, Unit>> it = list.iterator();
            while (it.hasNext()) {
                it.next().invoke(Integer.valueOf(i), extra);
            }
        }
    }
}
