package X;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.RecyclerView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ls6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560670Ls6 extends RecyclerView.Adapter<MediaChooseViewHolder2> {
    public static final int f = UExKt.LIZIZ(72);
    public final MediaChooseViewModel2 a;
    public final ActivityResultLauncher<Intent> b;
    public final String c;
    public final int d;
    public final List<MediaModel> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return ((MediaModel) ((ArrayList) this.e).get(i)).getId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((MediaModel) ((ArrayList) this.e).get(i)).isVideo()) {
            return this.d;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0Lmt
            public static final int a = UExKt.LIZIZ(4);
            public static final int b = UExKt.LIZIZ(8);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                if (layoutManager != null) {
                    int itemCount = layoutManager.getItemCount();
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.left = b;
                        outRect.right = a;
                    } else if (childAdapterPosition == itemCount - 1) {
                        outRect.right = b;
                    } else {
                        outRect.right = a;
                    }
                }
            }
        });
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.a.ul1().removeObserver(holder.o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MediaChooseViewHolder2 holder = (MediaChooseViewHolder2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaModel mediaModel = (MediaModel) ((ArrayList) this.e).get(i);
        int i2 = f;
        holder.l2(mediaModel, i2, i2, null, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C560700Ls9.v;
        return C560690Ls8.LIZ(parent, this.a, this.c, this.b);
    }

    public C560670Ls6(MediaChooseViewModel2 viewModel, ActivityResultLauncher<Intent> launcher, String conversationId) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = viewModel;
        this.b = launcher;
        this.c = conversationId;
        this.d = 1;
        this.e = new ArrayList();
    }
}
