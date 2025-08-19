package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ZG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZG {
    @JvmStatic
    public static final void LIZ(C18YD c18yd, View view, int i, int i2, C18YT clickConfig) {
        boolean z;
        C18ZC c18zc;
        String str;
        Intrinsics.checkNotNullParameter(clickConfig, "clickConfig");
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && c18yd != null && c18yd.S != null && (c18zc = c18yd.S) != null && (str = c18zc.LJII) != null && str.length() != 0) {
            if (c18yd.S != null) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "skipView.context");
                int iLIZIZ = (int) C2198208cb.LIZIZ(context, r6.LIZLLL);
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "skipView.context");
                int iLIZIZ2 = (int) C2198208cb.LIZIZ(context2, r6.LJ);
                Rect rect2 = new Rect(rect);
                rect2.left -= iLIZIZ;
                rect2.right += iLIZIZ;
                rect2.top -= iLIZIZ2;
                rect2.bottom += iLIZIZ2;
                if (rect2.contains(i, i2)) {
                    clickConfig.LJI = ProfileManager.VERSION;
                    return;
                }
            }
            clickConfig.LJI = "0";
            return;
        }
        clickConfig.LJI = "0";
    }
}
