package X;

import android.content.Context;
import com.bytedance.push.settings.LocalFrequencySettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447750HaM {
    public static Map<Integer, C447830HaU> LIZ;

    public static void LIZ(Context context) {
        if (LIZ != null) {
            return;
        }
        List<C447830HaU> listLLLLLLJ = ((LocalFrequencySettings) C0HTK.LIZ(context, LocalFrequencySettings.class)).LLLLLLJ();
        if (listLLLLLLJ == null) {
            LIZ = new HashMap();
            return;
        }
        HashMap map = new HashMap();
        for (C447830HaU c447830HaU : listLLLLLLJ) {
            if (c447830HaU != null) {
                map.put(Integer.valueOf(c447830HaU.LJ), c447830HaU);
            }
        }
        LIZ = map;
    }

    public static synchronized C447830HaU LIZIZ(int i, Context context) {
        LIZ(context);
        Map<Integer, C447830HaU> map = LIZ;
        if (map == null) {
            return null;
        }
        return (C447830HaU) ((HashMap) map).get(Integer.valueOf(i));
    }

    public static synchronized void LIZJ(Context context, C447830HaU c447830HaU) {
        LIZ(context);
        Map<Integer, C447830HaU> map = LIZ;
        if (map == null) {
            return;
        }
        ((HashMap) map).put(Integer.valueOf(c447830HaU.LJ), c447830HaU);
        ((LocalFrequencySettings) C0HTK.LIZ(context, LocalFrequencySettings.class)).LLLJL(new ArrayList(((HashMap) LIZ).values()));
    }
}
