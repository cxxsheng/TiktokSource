package X;

import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.components.album.view.adapter.MaterialListViewAdapter;
import com.ss.ugc.android.editor.components.album.viewmodel.MaterialDataViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183951ASo {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final C2184051ASy LIZJ;
    public final MaterialListViewAdapter LIZLLL;
    public final MaterialDataViewModel LJ;
    public final C2183901ASj LJFF;
    public View LJI;
    public RecyclerView LJII;

    public final View LIZ() throws Throwable {
        if (this.LJI == null) {
            LIZIZ();
        }
        View view = this.LJI;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            return null;
        }
        return view;
    }

    public final void LIZIZ() throws Throwable {
        RecyclerView recyclerView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0f50, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ql4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.LIZ, this.LIZJ.LIZLLL);
        RecyclerView recyclerView2 = this.LJII;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView3 = this.LJII;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        final int iApplyDimension = (int) (TypedValue.applyDimension(1, 2.0f, this.LIZ.getResources().getDisplayMetrics()) + 0.5f);
        final int iApplyDimension2 = (int) (TypedValue.applyDimension(1, 2.0f, this.LIZ.getResources().getDisplayMetrics()) + 0.5f);
        final int i = this.LIZJ.LIZLLL;
        recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iApplyDimension, iApplyDimension2, i) { // from class: X.05TZ
            public final int a;
            public final int b;
            public final int c;
            public final int d = 0;

            {
                this.a = iApplyDimension;
                this.b = iApplyDimension2;
                this.c = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (this.c > 0) {
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        int childLayoutPosition = parent.getChildLayoutPosition(view);
                        int i2 = this.c;
                        if ((1 % i2) + childLayoutPosition == 0) {
                            outRect.left = this.b / 2;
                        }
                        if (childLayoutPosition % i2 == 0) {
                            outRect.right = this.b / 2;
                        }
                        if (childLayoutPosition % i2 != 0 && childLayoutPosition + (1 % i2) != 0) {
                            int i3 = this.b;
                            outRect.left = i3 / 2;
                            outRect.right = i3 / 2;
                        }
                        int itemCount = adapter.getItemCount();
                        int i4 = this.c;
                        int i5 = itemCount % i4;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition < this.c) {
                            outRect.bottom = this.a / 2;
                        }
                        if (childAdapterPosition >= adapter.getItemCount() - i4) {
                            outRect.top = this.a / 2;
                        }
                        if (childAdapterPosition >= this.c && childAdapterPosition < adapter.getItemCount() - i4) {
                            int i6 = this.a;
                            outRect.top = i6 / 2;
                            outRect.bottom = i6 / 2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this.d > 0) {
                    RecyclerView.Adapter adapter2 = parent.getAdapter();
                    if (adapter2 == null) {
                        return;
                    }
                    int childLayoutPosition2 = parent.getChildLayoutPosition(view);
                    int i7 = this.d;
                    if ((1 % i7) + childLayoutPosition2 == 0) {
                        outRect.top = this.a / 2;
                    }
                    if (childLayoutPosition2 % i7 == 0) {
                        outRect.bottom = this.a / 2;
                    }
                    if ((1 % i7) + childLayoutPosition2 != 0 && childLayoutPosition2 % i7 != 0) {
                        int i8 = this.a;
                        outRect.top = i8 / 2;
                        outRect.bottom = i8 / 2;
                    }
                    int itemCount2 = adapter2.getItemCount();
                    int i9 = this.d;
                    int i10 = itemCount2 % i9;
                    if (i10 != 0) {
                        i9 = i10;
                    }
                    int childAdapterPosition2 = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition2 < this.c) {
                        outRect.right = this.b / 2;
                    }
                    if (childAdapterPosition2 >= adapter2.getItemCount() - i9) {
                        outRect.left = this.b / 2;
                    }
                    if (childAdapterPosition2 < this.c || childAdapterPosition2 >= adapter2.getItemCount() - i9) {
                        return;
                    }
                    int i11 = this.b;
                    outRect.left = i11 / 2;
                    outRect.right = i11 / 2;
                    return;
                }
                throw new RuntimeException("Neither rowCountLimit nor horizontalSpace is larger than 0");
            }
        });
        RecyclerView recyclerView4 = this.LJII;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.getRecycledViewPool().setMaxRecycledViews(0, 30);
        RecyclerView recyclerView5 = this.LJII;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView5;
        }
        recyclerView.setAdapter(this.LIZLLL);
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        this.LJ.f.observe(lifecycleOwner, new AObjectS182S0100000_46(this, 241));
        C2183901ASj c2183901ASj = this.LJFF;
        if (c2183901ASj != null) {
            c2183901ASj.c.observe(lifecycleOwner, new AObjectS182S0100000_46(this, 242));
            c2183901ASj.d.observe(lifecycleOwner, new AObjectS182S0100000_46(this, 243));
        }
    }

    public C2183951ASo(Context context, LifecycleOwner lifecycle, C2184051ASy materialListViewConfig, MaterialListViewAdapter materialListViewAdapter, MaterialDataViewModel materialDataViewModel, C2183901ASj c2183901ASj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(materialListViewConfig, "materialListViewConfig");
        Intrinsics.checkNotNullParameter(materialListViewAdapter, "materialListViewAdapter");
        Intrinsics.checkNotNullParameter(materialDataViewModel, "materialDataViewModel");
        this.LIZ = context;
        this.LIZIZ = lifecycle;
        this.LIZJ = materialListViewConfig;
        this.LIZLLL = materialListViewAdapter;
        this.LJ = materialDataViewModel;
        this.LJFF = c2183901ASj;
    }
}
