package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* renamed from: X.0XNW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNW {
    public static Gson LIZ;

    public static String LIZ(Object obj) {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return GsonProtectorUtils.toJson(LIZ, obj);
    }
}
