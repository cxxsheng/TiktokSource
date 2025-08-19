package X;

import com.bytedance.keva.Keva;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19918812pr {
    public static final C19918812pr LIZ = new C19918812pr();
    public static final Keva LIZIZ;
    public static volatile int LIZJ;

    static {
        Keva repo = Keva.getRepo("privacy");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        LIZJ = -100;
    }

    @JvmStatic
    public static final int LIZ() {
        LIZ.getClass();
        if (LIZJ == -100) {
            LIZJ = LIZIZ.getInt("app_list_permission_granted", -1);
        }
        return LIZJ;
    }

    public static void LIZIZ(int i) {
        if (ArraysKt___ArraysKt.contains(new Integer[]{-1, 0}, Integer.valueOf(i))) {
            LIZJ = i;
            LIZIZ.storeInt("app_list_permission_granted", i);
        }
    }
}
