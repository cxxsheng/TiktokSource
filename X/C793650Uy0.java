package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Uy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793650Uy0 {
    public final Map<String, String> LIZ = new HashMap();

    public final void LJ(HashMap map) {
        if (map != null) {
            ((HashMap) this.LIZ).putAll(map);
        }
    }

    public final void LIZLLL(String str, String str2) {
        LJFF(str, str2);
    }

    public final void LIZ(int i, String str) {
        LJFF(str, String.valueOf(i));
    }

    public final void LIZIZ(long j, String str) {
        LJFF(str, String.valueOf(j));
    }

    public final void LJFF(String str, String str2) {
        C793660Uy1 c793660Uy1 = InterfaceC793670Uy2.LIZ;
        ((HashMap) this.LIZ).put(str, c793660Uy1.LIZ(str2));
    }

    public final void LIZJ(Object obj, String str) {
        if (obj != null) {
            if (obj instanceof String) {
                LIZLLL(str, (String) obj);
                return;
            }
            if (obj instanceof Integer) {
                LIZ(((Integer) obj).intValue(), str);
            } else if (obj instanceof Long) {
                LIZIZ(((Long) obj).longValue(), str);
            } else {
                LIZLLL(str, GsonProtectorUtils.toJson(GsonUtil.getGson(), obj));
            }
        }
    }
}
