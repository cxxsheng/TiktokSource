package X;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0jWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288660jWv {
    public static final Map<String, String> LIZJ;
    public final String LIZ;
    public final boolean LIZIZ;

    static {
        new SecureRandom();
        LIZJ = new HashMap();
    }

    public C1288660jWv(String str) {
        boolean z;
        this.LIZ = str;
        if (!"homepage_hot".equals(str) && !"system_launch".equals(str) && !"video_play".equals(str)) {
            z = false;
        } else {
            z = true;
        }
        this.LIZIZ = z;
    }
}
