package X;

import android.content.Context;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.14HH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14HH {
    public static int LIZ = -1;

    public static int LIZ(Context context) {
        if (C334801Bn.LIZ) {
            if (LIZ == -1) {
                LIZ = ScreenUtils.getNavigationBarHeight(context);
            }
            return LIZ;
        }
        return ScreenUtils.getNavigationBarHeight(context);
    }
}
