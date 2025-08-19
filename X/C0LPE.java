package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0LPE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LPE {
    public static String LIZ;
    public static WeakReference<AbstractC1023460cdB<Object, Object>> LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static int LJ = -1;
    public static List<Aweme> LJFF;
    public static Future<Boolean> LJI;

    @JvmStatic
    public static final boolean LIZ() {
        Boolean bool;
        if (LIZJ) {
            return LIZLLL;
        }
        boolean zBooleanValue = false;
        try {
            Future<Boolean> future = LJI;
            if (future != null && (bool = future.get(100L, TimeUnit.MILLISECONDS)) != null) {
                zBooleanValue = bool.booleanValue();
            }
        } finally {
            try {
                LIZJ = true;
                LIZLLL = zBooleanValue;
                return zBooleanValue;
            } catch (Throwable th) {
            }
        }
        LIZJ = true;
        LIZLLL = zBooleanValue;
        return zBooleanValue;
    }
}
