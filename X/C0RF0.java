package X;

import android.content.Context;
import java.util.HashMap;

/* renamed from: X.0RF0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RF0 {
    public static final HashMap<String, C696850REy> LIZ = new HashMap<>();

    public static C696850REy LIZ(Context context, String str) {
        HashMap<String, C696850REy> map = LIZ;
        C696850REy c696850REy = map.get(str);
        if (c696850REy == null) {
            C696850REy c696850REy2 = new C696850REy(context.getApplicationContext(), str);
            map.put(str, c696850REy2);
            return c696850REy2;
        }
        return c696850REy;
    }
}
