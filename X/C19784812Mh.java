package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.Map;

/* renamed from: X.12Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19784812Mh {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.0Oqd
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final C19784912Mi LIZIZ = new SSettingKey<C19784912Mi>() { // from class: X.12Ml
        {
            new C19784912Mi();
            new C19784912Mi();
        }
    }.getValue();

    public static boolean LIZ() {
        Map<String, C19785012Mj> mapLIZIZ;
        if (!LIZ.booleanValue() || (mapLIZIZ = LIZIZ.LIZIZ()) == null || !(!mapLIZIZ.isEmpty())) {
            return false;
        }
        return true;
    }
}
