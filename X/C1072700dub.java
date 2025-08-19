package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;

/* renamed from: X.0dub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072700dub {
    public static boolean LIZ(RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            View viewFindViewByPosition = layoutManager.findViewByPosition(i);
            if (viewFindViewByPosition != null && viewFindViewByPosition.getHeight() > 0) {
                if (ViewUtilsKt.LIZJ(viewFindViewByPosition).getSecond().intValue() <= 0) {
                    if ((((viewFindViewByPosition.getHeight() + r4) - i2) * 1.0f) / viewFindViewByPosition.getHeight() > 0.4f) {
                        return false;
                    }
                } else {
                    Context context = recyclerView.getContext();
                    if (!(context instanceof Activity)) {
                        context = null;
                    }
                    if (((ScreenUtils.getScreenHeight(context) - r4) * 1.0f) / viewFindViewByPosition.getHeight() <= 0.4f) {
                        return true;
                    }
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
