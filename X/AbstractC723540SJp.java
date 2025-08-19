package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioItemViewHolderNew;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.categorypanel.VcCategoryPanelViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC723540SJp extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Effect> a;
    public RecyclerView b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.b = recyclerView;
    }

    public final Effect LLLLJI(int i) {
        List<Effect> list;
        List<Effect> list2;
        if (i < 0 || (list = this.a) == null || i >= list.size() || (list2 = this.a) == null) {
            return null;
        }
        return list2.get(i);
    }

    public final void LLLLIL(int i, int i2) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int i3;
        if (i >= 0 && i < getItemCount()) {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C723610SJw) {
                final C723610SJw c723610SJw = (C723610SJw) viewHolderFindViewHolderForAdapterPosition;
                if (c723610SJw.getAdapterPosition() != 0 && i2 != (i3 = c723610SJw.a)) {
                    c723610SJw.a = i2;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                c723610SJw.b = System.currentTimeMillis();
                                return;
                            }
                            return;
                        } else {
                            if (2 != i3 || c723610SJw.b <= 0) {
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() - c723610SJw.b;
                            if (jCurrentTimeMillis >= 100) {
                                return;
                            }
                            TimonTransmit.android_view_View_postDelayed(c723610SJw.itemView, new Runnable() { // from class: X.0SJx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c723610SJw.getClass();
                                }
                            }, 100 - jCurrentTimeMillis);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof AudioItemViewHolderNew) {
                ((AudioItemViewHolderNew) viewHolderFindViewHolderForAdapterPosition).i2(i2);
            } else if (viewHolderFindViewHolderForAdapterPosition instanceof VcCategoryPanelViewHolder) {
                ((VcCategoryPanelViewHolder) viewHolderFindViewHolderForAdapterPosition).i2(i2);
            } else {
                notifyItemChanged(i);
            }
        }
    }
}
