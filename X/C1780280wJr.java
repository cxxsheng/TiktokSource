package X;

import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.0wJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780280wJr {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\D?(\\d+)$");
    public static final Map<String, Integer> LIZIZ;
    public static final Map<String, Integer> LIZJ;

    static {
        HashMap map = new HashMap();
        LIZJ = map;
        map.put("01", 1);
        map.put("02", 2);
        map.put("03", 4);
        map.put("04", 8);
        map.put("05", 16);
        map.put("06", 32);
        map.put("07", 64);
        map.put("08", 128);
        map.put("09", 256);
        HashMap map2 = new HashMap();
        LIZIZ = map2;
        map2.put("00", 1);
        map2.put("01", 2);
        map2.put("02", 4);
        map2.put("03", 8);
        map2.put("04", 16);
        map2.put("05", 32);
        map2.put("06", 64);
        map2.put("07", 128);
        map2.put("08", 256);
        map2.put("09", 512);
    }
}
