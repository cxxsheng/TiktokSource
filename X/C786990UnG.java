package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0UnG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786990UnG {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public C786990UnG(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
    }
}
