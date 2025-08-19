package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0XiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860380XiL {
    public static boolean LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    public static boolean LIZ() {
        if (LIZ && LIZIZ > 0 && LIZJ > 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), LIZJ);
    }

    public static int LIZJ() {
        return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), LIZIZ);
    }

    public static void LIZLLL(int i, int i2, boolean z) {
        if (C19631711ke.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            LIZ = z;
            if (z) {
                LIZIZ = i;
                LIZJ = i2;
            } else {
                LIZIZ = 0;
                LIZJ = 0;
            }
        } else {
            LIZ = false;
            LIZIZ = 0;
            LIZJ = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sIsInMultiWindowMode = ");
        sb.append(LIZ);
        sb.append(" sScreenWidthDpInMultiWindowMode = ");
        sb.append(LIZIZ);
        sb.append("  sScreenHeightDpInMultiWindowMode = ");
        sb.append(LIZJ);
        StringBuilderCache.release(sb);
    }
}
