package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19272310Le extends RecyclerView.ViewHolder {
    public final RecyclerView a;
    public final AnonymousClass0581 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19272310Le(View view, AnonymousClass0582 listener) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ox0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = recyclerView;
        AnonymousClass0581 anonymousClass0581 = new AnonymousClass0581(listener);
        this.b = anonymousClass0581;
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(this.itemView.getContext(), 0));
        recyclerView.setAdapter(anonymousClass0581);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.10Lf
            public final float a;
            public final float b;
            public final float c;

            {
                this.a = UIUtils.dip2Px(this.d.a.getContext(), 12.0f);
                this.b = UIUtils.dip2Px(this.d.a.getContext(), 2.0f);
                this.c = UIUtils.dip2Px(this.d.a.getContext(), 3.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view2);
                if (childAdapterPosition == 0) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(this.a);
                    outRect.right = MathKt__MathJVMKt.roundToInt(this.c);
                } else if (childAdapterPosition == this.d.b.getItemCount() - 1) {
                    outRect.left = MathKt__MathJVMKt.roundToInt(this.b);
                    outRect.right = MathKt__MathJVMKt.roundToInt(this.a);
                } else {
                    outRect.left = MathKt__MathJVMKt.roundToInt(this.b);
                    outRect.right = MathKt__MathJVMKt.roundToInt(this.c);
                }
            }
        });
    }
}
