package X;

import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343000DPz extends QFragmentPresenter {
    public MatchPurchaseGroupViewModel a;
    public RecyclerView b;
    public C0DQ0 c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C343000DPz(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        final float f;
        this.a = (MatchPurchaseGroupViewModel) getQContext().vmOfFragment(MatchPurchaseGroupViewModel.class);
        this.b = (RecyclerView) getQuery().find(R.id.wmt).view();
        Fragment fragment = getQContext().getFragment();
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = null;
        if (fragment != null) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            Context context = getQContext().context();
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel2 = this.a;
            if (matchPurchaseGroupViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel2 = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(context, !matchPurchaseGroupViewModel2.isFullScreen() ? 1 : 0, false));
            MatchPurchaseGroupViewModel matchPurchaseGroupViewModel3 = this.a;
            if (matchPurchaseGroupViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                matchPurchaseGroupViewModel3 = null;
            }
            boolean zIsFullScreen = matchPurchaseGroupViewModel3.isFullScreen();
            C0DQ0 c0dq0 = new C0DQ0(fragment, !zIsFullScreen);
            this.c = c0dq0;
            recyclerView.setAdapter(c0dq0);
            if (zIsFullScreen) {
                f = 5.0f;
            } else {
                f = 24.0f;
            }
            final int i = zIsFullScreen ? 1 : 0;
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(f, i) { // from class: X.05Tc
                public final float a;
                public final int b;

                {
                    this.a = f;
                    this.b = i;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    Context context2 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iDp2Px = DimensUtilKt.dp2Px(context2, this.a);
                    int i2 = this.b;
                    if (i2 == 0) {
                        if (childAdapterPosition == 0) {
                            outRect.top = 0;
                            outRect.bottom = iDp2Px / 2;
                            return;
                        } else if (childAdapterPosition == itemCount - 1) {
                            outRect.top = iDp2Px / 2;
                            outRect.bottom = 0;
                            return;
                        } else {
                            int i3 = iDp2Px / 2;
                            outRect.top = i3;
                            outRect.bottom = i3;
                            return;
                        }
                    }
                    if (i2 != 1) {
                        return;
                    }
                    if (childAdapterPosition == 0) {
                        outRect.left = 0;
                        outRect.right = iDp2Px / 2;
                    } else if (childAdapterPosition == itemCount - 1) {
                        outRect.left = iDp2Px / 2;
                        outRect.right = 0;
                    } else {
                        int i4 = iDp2Px / 2;
                        outRect.left = i4;
                        outRect.right = i4;
                    }
                }
            });
        }
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel4 = this.a;
        if (matchPurchaseGroupViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            matchPurchaseGroupViewModel = matchPurchaseGroupViewModel4;
        }
        matchPurchaseGroupViewModel.g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS147S0100000_7(this, 81), true);
    }
}
