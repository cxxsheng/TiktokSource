package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* renamed from: X.08De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122708De {
    public static final <T> Map<String, String> LIZ(T t2) {
        Gson gson = C2122808Df.LIZ;
        Gson gson2 = C2122808Df.LIZ;
        return (Map) GsonProtectorUtils.fromJson(gson2, GsonProtectorUtils.toJson(gson2, t2), new TypeToken<Map<String, String>>() { // from class: X.08BT
        }.getType());
    }
}
