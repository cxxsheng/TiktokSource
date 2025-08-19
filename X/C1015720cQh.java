package X;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015720cQh {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public final CopyOnWriteArrayList<InterfaceC1015310cQ2> LIZIZ = new CopyOnWriteArrayList<>();

    public C1015720cQh(Context context) {
        this.LIZ = context;
    }

    public final C1015810cQq LIZIZ(Function1<? super C1015810cQq, Unit> compose) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        C1015810cQq c1015810cQq = new C1015810cQq(this);
        compose.invoke(c1015810cQq);
        return c1015810cQq;
    }

    public final void LIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        C1015280cPz.LIZIZ(eventName, new C1015300cQ1(MapsKt__MapsKt.toMutableMap(map)), this.LIZ, this.LIZIZ);
    }
}
