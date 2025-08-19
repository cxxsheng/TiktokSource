package X;

import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297240jkl {
    public static final C1297240jkl LIZ = new C1297240jkl();
    public static final Map<String, C1297660jlR> LIZIZ = new LinkedHashMap();
    public static final C1297660jlR LIZJ = new C1297660jlR();
    public static long LIZLLL = -1;

    public static C1297660jlR LIZIZ(String str) {
        if (str != null && (!TextUtils.isEmpty(str))) {
            C1297660jlR c1297660jlR = (C1297660jlR) ((LinkedHashMap) LIZIZ).get(str);
            if (c1297660jlR == null) {
                return LIZJ;
            }
            return c1297660jlR;
        }
        return LIZJ;
    }

    public static C1297660jlR LIZ(String str) {
        if ((!TextUtils.isEmpty(str)) && str != null) {
            if (LIZLLL < 0) {
                LIZLLL = System.currentTimeMillis();
            }
            Map<String, C1297660jlR> map = LIZIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(str) != null) {
                if (!TextUtils.equals(str, "homepage_playlet_cinema") && !TextUtils.equals(str, "homepage_playlet_stream")) {
                    map.remove(str);
                } else {
                    Object obj = linkedHashMap.get(str);
                    Intrinsics.checkNotNull(obj);
                    return (C1297660jlR) obj;
                }
            }
            C1297660jlR c1297660jlR = new C1297660jlR();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1297660jlR.LIZ = str;
            map.put(str, c1297660jlR);
            return c1297660jlR;
        }
        return LIZJ;
    }
}
