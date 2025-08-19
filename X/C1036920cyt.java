package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0cyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036920cyt {
    public final View LIZ;
    public final RecyclerView LIZIZ;
    public final C1421605ad LIZJ;
    public InterfaceC1421005aX LIZLLL;

    public final void LIZ(ImageModel imageModel) {
        C1421605ad c1421605ad;
        int iIndexOf;
        if (imageModel != null && (c1421605ad = this.LIZJ) != null && (iIndexOf = ((ArrayList) c1421605ad.d).indexOf(imageModel)) >= 0) {
            c1421605ad.notifyItemRemoved(iIndexOf);
            ((ArrayList) c1421605ad.d).remove(iIndexOf);
        }
    }

    public final void LIZJ(Integer num) {
        RecyclerView recyclerView;
        if (num != null && num.intValue() >= 0 && (recyclerView = this.LIZIZ) != null) {
            recyclerView.smoothScrollToPosition(num.intValue());
        }
    }

    public final void LJ(List<ImageModel> selectedImageModelList) {
        Intrinsics.checkNotNullParameter(selectedImageModelList, "selectedImageModelList");
        if (selectedImageModelList.isEmpty()) {
            return;
        }
        View view = this.LIZ;
        if (view != null) {
            view.setVisibility(0);
        }
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        C1421605ad c1421605ad = this.LIZJ;
        if (c1421605ad != null) {
            ((ArrayList) c1421605ad.d).clear();
            ((ArrayList) c1421605ad.d).addAll(selectedImageModelList);
            c1421605ad.notifyDataSetChanged();
        }
    }

    public final void LIZLLL(int i) {
        List<ImageModel> list;
        C1421505ac c1421505ac;
        FrameLayout frameLayout;
        C1421505ac c1421505ac2;
        FrameLayout frameLayout2;
        C1421605ad c1421605ad = this.LIZJ;
        if (c1421605ad != null && (list = c1421605ad.d) != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (i2 == i) {
                    RecyclerView recyclerView = this.LIZIZ;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1421505ac) && (c1421505ac2 = (C1421505ac) viewHolderFindViewHolderForAdapterPosition) != null && (frameLayout2 = c1421505ac2.e) != null) {
                        ViewExtentionKt.LIZIZ(frameLayout2, true);
                    }
                } else {
                    RecyclerView recyclerView2 = this.LIZIZ;
                    if (recyclerView2 != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i2);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1421505ac) && (c1421505ac = (C1421505ac) viewHolderFindViewHolderForAdapterPosition) != null && (frameLayout = c1421505ac.e) != null) {
                        ViewExtentionKt.LIZIZ(frameLayout, false);
                    }
                }
                i2 = i3;
            }
        }
    }

    public final void LIZIZ(int i, Integer num) {
        if (num == null) {
            C1421605ad c1421605ad = this.LIZJ;
            if (c1421605ad != null) {
                c1421605ad.notifyItemChanged(i);
                return;
            }
            return;
        }
        C1421605ad c1421605ad2 = this.LIZJ;
        if (c1421605ad2 == null) {
            return;
        }
        c1421605ad2.notifyItemMoved(i, num.intValue());
    }

    public C1036920cyt(Context context, View view, boolean z, CommentColorMode commentColorMode) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = view;
        if (view != null) {
            view.setVisibility(8);
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lij);
        } else {
            recyclerView = null;
        }
        this.LIZIZ = recyclerView;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
            linearLayoutManager.setInitialPrefetchItemCount(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setOverScrollMode(2);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RW
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getAdapter() == null) {
                        outRect.set(0, 0, 0, 0);
                    }
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        if (childAdapterPosition == adapter.getItemCount() - 1) {
                            outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            outRect.set(0, 0, 0, 0);
                        }
                    }
                }
            });
        }
        C1421605ad c1421605ad = new C1421605ad(commentColorMode, z);
        this.LIZJ = c1421605ad;
        new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: X.0cyu
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean isLongPressDragEnabled() {
                List<ImageModel> list;
                C1421605ad c1421605ad2 = this.LIZJ.LIZJ;
                if (c1421605ad2 == null || (list = c1421605ad2.d) == null || ((ArrayList) list).size() <= 1) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (viewHolder instanceof C0X30) {
                    return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
                }
                return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public final boolean onMove(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                List<ImageModel> list;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                if (!(viewHolder instanceof C0X30) && !(target instanceof C0X30)) {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    int adapterPosition2 = target.getAdapterPosition();
                    C1421605ad c1421605ad2 = this.LIZJ.LIZJ;
                    if (c1421605ad2 != null && (list = c1421605ad2.d) != null) {
                        ArrayList arrayList = (ArrayList) list;
                        arrayList.add(adapterPosition2, arrayList.remove(adapterPosition));
                        C1421605ad c1421605ad3 = this.LIZJ.LIZJ;
                        if (c1421605ad3 != null) {
                            c1421605ad3.notifyItemMoved(adapterPosition, adapterPosition2);
                        }
                        InterfaceC1421005aX interfaceC1421005aX = this.LIZJ.LIZLLL;
                        if (interfaceC1421005aX != null) {
                            interfaceC1421005aX.LIZIZ(adapterPosition, adapterPosition2);
                            return true;
                        }
                        return true;
                    }
                }
                return false;
            }
        }).attachToRecyclerView(recyclerView);
        if (recyclerView != null) {
            recyclerView.setAdapter(c1421605ad);
        }
    }
}
