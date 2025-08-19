package X;

import android.content.Context;
import android.graphics.Paint;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363740lU1 {
    public static final void LIZIZ(TabLayout tabLayout, int i) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        int i2 = 0;
        if (i <= 1) {
            tabLayout.setHideIndicatorView(true);
        } else {
            tabLayout.setHideIndicatorView(false);
            if (i <= 4) {
            }
            tabLayout.setTabMode(i2);
        }
        i2 = 1;
        tabLayout.setTabMode(i2);
    }

    public static final void LIZ(TabLayout tabLayout, int i, List list) {
        float fMeasureText;
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        LIZIZ(tabLayout, i);
        if (C676810QZw.LIZ(list)) {
            return;
        }
        Paint paint = new Paint();
        Context context = tabLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setTextSize(UIUtils.dip2Px(context, 15.0f));
        Iterator it = ((ArrayList) list).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                fMeasureText = paint.measureText(str);
            } else {
                fMeasureText = 0.0f;
            }
            if (fMeasureText > i2) {
                i2 = (int) fMeasureText;
            }
        }
        float f = i2;
        Context context2 = tabLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (f > UIUtils.dip2Px(context2, 50.0f) && i > 2) {
            tabLayout.setTabMode(0);
        }
    }
}
