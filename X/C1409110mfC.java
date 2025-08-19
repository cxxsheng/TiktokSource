package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0mfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409110mfC {
    public static boolean LIZ;
    public static String LIZIZ = "";
    public static final Boolean LIZJ = new SSettingKey<Boolean>() { // from class: X.0mfB
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final Boolean LIZLLL = new SSettingKey<Boolean>() { // from class: X.0mfA
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZ() {
        if (!LIZJ.booleanValue() || !LIZ || LIZIZ.length() <= 0) {
            return false;
        }
        return true;
    }
}
