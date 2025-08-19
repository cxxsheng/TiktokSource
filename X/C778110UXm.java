package X;

import com.ss.android.ad.lynx.utils.LynxEventInterceptor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0UXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778110UXm implements InterfaceC778120UXn {
    public static final Map<String, Boolean> LIZ;

    static {
        C778110UXm c778110UXm = new C778110UXm();
        LynxEventInterceptor.INSTANCE.getClass();
        ArrayList arrayList = (ArrayList) LynxEventInterceptor.LIZ;
        if (!arrayList.contains(c778110UXm)) {
            arrayList.add(c778110UXm);
        }
        Boolean bool = Boolean.FALSE;
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("show", bool), TuplesKt.to("showOver", bool));
    }

    @Override // X.InterfaceC778120UXn
    public final void LIZ(String name, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Boolean> map = LIZ;
        if (Intrinsics.areEqual(map.get(name), Boolean.TRUE)) {
            params.putOpt("disable_pause", 1);
            map.put(name, Boolean.FALSE);
        }
    }
}
