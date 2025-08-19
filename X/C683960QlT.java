package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683960QlT {
    public static boolean LIZ;
    public static long LIZIZ;
    public static boolean LIZJ;
    public static long LIZLLL = -1;
    public static Boolean LJ;

    public static int LIZ() {
        Boolean bool = LJ;
        if (bool == null) {
            return -1;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open camera to first frame cost = ");
        sb.append(jCurrentTimeMillis);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (LJ == null) {
            Keva repo = Keva.getRepo("launch_to_shoot");
            String string = repo.getString("APP_LAST_VERSION", "");
            String strValueOf = String.valueOf(AppContextManager.INSTANCE.getVersionCode());
            Boolean boolValueOf = Boolean.valueOf(!Intrinsics.areEqual(string, strValueOf));
            LJ = boolValueOf;
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                repo.storeString("APP_LAST_VERSION", strValueOf);
            }
        }
    }
}
