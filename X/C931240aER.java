package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931240aER extends RecyclerView.ItemDecoration {
    public static final int a = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f);

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        float f;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (parent.getChildAdapterPosition(view) == 0) {
            f = 16.0f;
        } else {
            f = 0.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(applicationContext, f);
        if (C1069280dp5.LIZ(view.getContext())) {
            outRect.set(a, 0, iDip2Px, 0);
        } else {
            outRect.set(iDip2Px, 0, a, 0);
        }
    }
}
