package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886760Yjn {
    public static final C886760Yjn LIZ = new C886760Yjn();
    public static Integer LIZIZ;
    public static Integer LIZJ;

    public static float LIZIZ(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (C14HI.LIZIZ(context, num, null) - C850710XIs.LIZ(3 * 4.0f)) / 2;
    }

    public static int LIZJ(Context context, float f, int i) {
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setTextSize(i);
        dmtTextView.measure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return dmtTextView.getMeasuredHeight();
    }

    public static int LIZ(float f, int i, Context context, boolean z) {
        int iLIZJ;
        int iLIZJ2;
        int iLIZJ3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            float f2 = 2;
            float fLIZIZ = (f - C850710XIs.LIZIZ(25)) / f2;
            Integer num = LIZJ;
            if (num != null) {
                iLIZJ2 = num.intValue();
            } else {
                iLIZJ2 = LIZJ(context, f, 13);
                LIZJ = Integer.valueOf(iLIZJ2);
            }
            float fLIZIZ2 = ((fLIZIZ + iLIZJ2 + C850710XIs.LIZIZ(8)) * f2) + (C850710XIs.LIZIZ(16) * 1) + C850710XIs.LIZIZ(36);
            Integer num2 = LIZIZ;
            if (num2 != null) {
                iLIZJ3 = num2.intValue();
            } else {
                iLIZJ3 = LIZJ(context, f, 14);
                LIZIZ = Integer.valueOf(iLIZJ3);
            }
            return (int) (fLIZIZ2 + iLIZJ3);
        }
        float fLIZIZ3 = (C850710XIs.LIZIZ(SearchDulRecommendCardConfigExp.LIZIZ().LJFF()) * Math.min(SearchDulRecommendCardConfigExp.LIZIZ().LJI(), i)) + (C850710XIs.LIZIZ(8) * (r3 - 1));
        Integer num3 = LIZIZ;
        if (num3 != null) {
            iLIZJ = num3.intValue();
        } else {
            iLIZJ = LIZJ(context, f, 14);
            LIZIZ = Integer.valueOf(iLIZJ);
        }
        return (int) (fLIZIZ3 + iLIZJ + C850710XIs.LIZIZ(28));
    }
}
