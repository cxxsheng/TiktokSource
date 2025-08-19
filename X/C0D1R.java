package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0D1R, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1R {
    public static final Rect LIZ = new Rect();
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        ScreenUtil screenUtil = ScreenUtil.INSTANCE;
        LIZIZ = screenUtil.getScreenHeight();
        LIZJ = C333640Cvn.LIZ(R.dimen.__res_0x7f070286);
        LIZLLL = screenUtil.getNavigationBarHeight();
    }

    public static boolean LIZ(View view) {
        boolean z;
        boolean z2;
        int i = LIZJ;
        if (view == null) {
            return false;
        }
        Rect rect = LIZ;
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        int i2 = (LIZIZ - i) - LIZLLL;
        int i3 = rect.top;
        if (1 <= i3 && i3 < i2) {
            z = true;
        } else {
            z = false;
        }
        int i4 = rect.bottom;
        if (1 <= i4 && i4 < i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (view.getParent() == null || !globalVisibleRect) {
            return false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }
}
