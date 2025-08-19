package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0VOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801330VOu {
    public static final Map<Integer, InterfaceC801190VOg> LIZ = new HashMap();
    public static final List<InterfaceC801190VOg> LIZIZ = new ArrayList();
    public static String LIZJ = "";

    public static void LIZIZ(InterfaceC801190VOg... interfaceC801190VOgArr) {
        for (InterfaceC801190VOg interfaceC801190VOg : interfaceC801190VOgArr) {
            if (!((HashMap) LIZ).containsValue(interfaceC801190VOg) && !((ArrayList) LIZIZ).contains(interfaceC801190VOg)) {
                String name = interfaceC801190VOg.getName();
                if (LIZJ.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LIZJ);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    LIZJ = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LIZJ);
                sb2.append(name);
                LIZJ = StringBuilderCache.release(sb2);
            }
        }
    }

    public static void LIZ(int i, C801150VOc c801150VOc) {
        LIZIZ(c801150VOc);
        ((HashMap) LIZ).put(Integer.valueOf(i), c801150VOc);
    }
}
