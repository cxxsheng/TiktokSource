package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4Q, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B4Q {
    public static C19872112iK LIZ = new C19872112iK("", 0, 0, 0, 0, 0, 0, 0, 0);

    public static String LIZ() {
        String json = GsonProtectorUtils.toJson(new Gson(), LIZ);
        if (json.length() > 600) {
            return "";
        }
        Intrinsics.checkNotNull(json);
        return json;
    }
}
