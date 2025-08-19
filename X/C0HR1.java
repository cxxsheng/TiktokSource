package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.0HR1, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HR1 {
    public static final Map<String, String> LIZ;

    static {
        Map<String, String> mapEmptyMap;
        try {
            Field declaredField = C0HR0.class.getDeclaredField("LIZ");
            declaredField.setAccessible(true);
            mapEmptyMap = (Map) declaredField.get(null);
        } catch (Throwable th) {
            mapEmptyMap = Collections.emptyMap();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZ = mapEmptyMap;
    }
}
