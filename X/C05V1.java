package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.adapter.SelectAdapter;
import com.ss.android.ugc.aweme.comment.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05V1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05V1 extends RecyclerView.ViewHolder {
    public final View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05V1(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_a);
        recyclerView.setAdapter(new SelectAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(ViewUtils.getActivity(view), 0, false));
        final int i = Constants.LJII;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(i) { // from class: X.05V0
            public final int a;
            public final int b = 0;

            {
                this.a = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view2) == 0) {
                    outRect.left = this.b;
                }
                outRect.right = this.a;
            }
        });
    }
}
