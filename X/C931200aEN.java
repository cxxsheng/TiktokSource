package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931200aEN extends RecyclerView.ItemDecoration {
    public final InterfaceC931210aEO a;
    public final int b;
    public final int c;
    public final ArrayList<Long> d;
    public Function0<Boolean> e;

    public C931200aEN(Context mContext, C940410aTE mCallback) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.a = mCallback;
        this.b = (int) UIUtils.dip2Px(mContext, 12.0f);
        this.c = (int) UIUtils.dip2Px(mContext, 22.0f);
        this.d = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C0ZUU.LIZ()) {
            i2 = this.c;
        } else {
            i2 = this.b;
        }
        if (i == 0) {
            i3 = this.b;
        } else {
            i3 = 0;
        }
        if (i == parent.getChildCount() - 1) {
            i2 = this.b;
        }
        outRect.set(i3, 0, i2, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int childCount;
        int childAdapterPosition;
        int i;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        Function0<Boolean> function0 = this.e;
        if (function0 != null && function0.invoke().booleanValue() && (childCount = parent.getChildCount()) >= 0) {
            int i2 = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) >= 0) {
                    long itemId = this.a.getItemId(childAdapterPosition);
                    if (!this.d.contains(Long.valueOf(itemId))) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                        int i3 = iArr[0];
                        if (i3 >= 0 && i3 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() <= C913390Zle.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext()) && (i = iArr[1]) >= 0 && i + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() <= C913390Zle.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext())) {
                            this.d.add(Long.valueOf(itemId));
                            this.a.LIZ(childAdapterPosition);
                        }
                    }
                }
                if (i2 != childCount) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
