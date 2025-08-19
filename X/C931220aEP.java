package X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931220aEP extends RecyclerView.ItemDecoration {
    public final InterfaceC931230aEQ a;
    public final ArrayList<Integer> b;
    public boolean c;

    public C931220aEP(C941330aUi mCallback) {
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.a = mCallback;
        this.b = new ArrayList<>();
    }

    public final void LIZLLL(RecyclerView parent) {
        int childCount;
        int childAdapterPosition;
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.c && (childCount = parent.getChildCount()) >= 0) {
            int i2 = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) >= 0) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                    int i3 = iArr[0];
                    if (i3 >= 0 && i3 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() <= C913390Zle.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext()) && (i = iArr[1]) >= 0 && i + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() <= C913390Zle.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getContext()) && !this.b.contains(Integer.valueOf(childAdapterPosition))) {
                        this.b.add(Integer.valueOf(childAdapterPosition));
                        this.a.LIZ(childAdapterPosition);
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

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        LIZLLL(parent);
    }
}
