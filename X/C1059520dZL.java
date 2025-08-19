package X;

import androidx.core.math.MathUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* renamed from: X.0dZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059520dZL {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        int iDp2px = UnitUtils.dp2px(24);
        LIZ = iDp2px;
        int iDp2px2 = iDp2px + (UnitUtils.dp2px(10) * 2);
        LIZIZ = UnitUtils.dp2px(48);
        LIZJ = UnitUtils.dp2px(16);
        LIZLLL = MathUtils.clamp((iDp2px2 / UnitUtils.dp2px(390)) * ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext()), UnitUtils.dp2px(32), UnitUtils.dp2px(44));
    }
}
