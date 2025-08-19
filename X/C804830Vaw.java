package X;

import android.content.Context;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Vaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804830Vaw {
    public static final Map<Integer, AbstractC804820Vav> LIZ = new LinkedHashMap();

    public static AbstractC804820Vav LIZ(int i) {
        return (AbstractC804820Vav) ((LinkedHashMap) LIZ).get(Integer.valueOf(i));
    }

    public static AbstractC804820Vav LIZIZ(Context context) {
        return LIZ(NetworkTypeHelper.LIZIZ(context));
    }

    public static void LIZJ(AbstractC804820Vav abstractC804820Vav) {
        LIZ.put(Integer.valueOf(abstractC804820Vav.LJ), abstractC804820Vav);
    }
}
