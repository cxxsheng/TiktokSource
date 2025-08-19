package X;

import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.01gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C437101gE {
    public static final Map<Integer, Switches> LIZ = new ConcurrentHashMap();
    public static int LIZIZ = 0;

    public static String LIZ() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : ((ConcurrentHashMap) LIZ).entrySet()) {
            Integer num = (Integer) entry.getKey();
            Switches switches = (Switches) entry.getValue();
            sb.append(num.toString());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(switches.name());
            sb.append("=");
            sb.append(switches.enabled);
            sb.append(' ');
        }
        return sb.toString();
    }
}
