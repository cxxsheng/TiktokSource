package X;

import com.bytedance.android.ec.core.utils.ScreenUtils;

/* renamed from: X.0Cu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332600Cu7 {
    public static final int[] LIZ = new int[2];
    public static int LIZIZ;

    public static int LIZ() {
        if (LIZIZ <= 0) {
            LIZIZ = ScreenUtils.getStatusBarHeight();
        }
        return LIZIZ;
    }
}
