package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;

/* renamed from: X.1HNE, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HNE {
    public final String LIZ;
    public boolean LIZIZ;

    public C1HNE(String str) {
        this.LIZ = str;
    }

    public final int LIZ(C1HND c1hnd, String str) throws IllegalAccessException, IllegalArgumentException {
        Object objLIZIZ = LIZIZ(c1hnd, str);
        if (objLIZIZ == null) {
            return 0;
        }
        return ((Integer) objLIZIZ).intValue();
    }

    public final Object LIZIZ(C1HND c1hnd, String str) throws IllegalAccessException, IllegalArgumentException {
        Field fieldLIZ;
        String str2 = this.LIZ;
        Class<?> clsLIZJ = C1HND.LIZJ(str2);
        Object obj = null;
        if (clsLIZJ == null) {
            fieldLIZ = null;
        } else {
            fieldLIZ = c1hnd.LIZ(clsLIZJ, str);
        }
        if (fieldLIZ == null) {
            this.LIZIZ = true;
            return null;
        }
        try {
            obj = fieldLIZ.get(null);
            return obj;
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LIZIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("#");
            sb.append(str);
            sb.append(" ");
            sb.append(e.getLocalizedMessage());
            C1HNS.LIZ(StringBuilderCache.release(sb));
            return obj;
        }
    }
}
