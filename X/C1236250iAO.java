package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* renamed from: X.0iAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236250iAO {
    public static Context LIZ;
    public static String LIZIZ;
    public static Long LIZJ;
    public static Integer LIZLLL;
    public static String LJ;
    public static String LJFF;

    public static Context LIZ() {
        Context context = LIZ;
        if (context == null) {
            return AppContextManager.INSTANCE.getApplicationContext();
        }
        return context;
    }

    public static void LIZIZ(Context context, String str, Integer num, Long l, String str2) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        LIZ = applicationContext;
        LIZIZ = str;
        LIZJ = l;
        LJ = str2;
        LIZLLL = num;
        LJFF = null;
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZIZ = AFLambdaS385S0000000_27.get$arr$(9);
    }
}
