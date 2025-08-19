package X;

import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0kXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327280kXD {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    public static float LIZ(int i) {
        return (C2317371Fga.LIZ.getResources().getDisplayMetrics().density * i) + 0.5f;
    }

    public static void LIZIZ(int i) {
        LIZIZ = i;
        if (i == 0) {
            return;
        }
        LIZJ = (int) Math.max((int) LIZ(44), (((((UIUtils.getScreenHeight(C2317371Fga.LIZ) - ((int) LIZ(44))) - ((int) LIZ(159))) - ((int) LIZ(44))) * 0.382d) + ((int) LIZ(44))) - (LIZIZ / 2));
    }
}
