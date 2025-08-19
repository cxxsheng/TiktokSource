package X;

import android.graphics.Point;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569300MEj {
    public static final boolean LIZ(Point point) {
        Intrinsics.checkNotNullParameter(point, "<this>");
        int screenWidth = ScreenUtils.getScreenWidth(ApplicationUtil.LIZ().getBaseContext());
        int iLIZ = DimensUtilKt.LIZ(72);
        int i = point.x;
        if (i > iLIZ && i < screenWidth - iLIZ) {
            return false;
        }
        return true;
    }
}
