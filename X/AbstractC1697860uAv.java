package X;

import X.AbstractC1696680u91;
import X.AbstractC1697830uAs;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1697860uAv<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>, VH extends AbstractC1697830uAs<K, VM>> extends BaseAdapter<Aweme> implements InterfaceC1698850uCW {
    public static final /* synthetic */ int A = 0;
    public InterfaceC1697870uAw x;
    public View y;
    public boolean z;

    public abstract void LLLLZLL(VH vh, int i);

    public abstract RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup);

    public final void LLLLZIL() {
        if (this.y != null) {
            notifyItemInserted(0);
        } else {
            notifyItemRemoved(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<T> list = this.mItems;
        int i = 0;
        if (list == 0) {
            if (this.y == null) {
                return 0;
            }
            return 1;
        }
        int size = list.size();
        if (this.y != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // X.InterfaceC1698850uCW
    public final void LLJILJIL(C1701980uHZ preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        this.x = preloader;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        if (this.y == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (i >= i2) {
            return 0;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder.getItemViewType() != 0 && holder.getItemViewType() == Integer.MAX_VALUE) {
            this.z = false;
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC1697870uAw interfaceC1697870uAw = this.x;
        if (interfaceC1697870uAw != null) {
            interfaceC1697870uAw.LIZ(holder);
        }
        if (holder.getItemViewType() == 0) {
            AbstractC1697830uAs abstractC1697830uAs = (AbstractC1697830uAs) holder;
            MutableLiveData<String> mutableLiveData = ((AbstractC1696680u91) abstractC1697830uAs.b.getViewModel()).u;
            if (mutableLiveData != null) {
                mutableLiveData.observe(abstractC1697830uAs.b.getPocketActivity(), new C508690JqS(new ALambdaS917S0100000_33(abstractC1697830uAs, (AbstractC1697830uAs<FlowAwemeSet, AbstractC1696680u91<Object>>) CameraPositionSearchWaitTime.DEFAULT)));
                return;
            }
            return;
        }
        if (holder.getItemViewType() != Integer.MAX_VALUE) {
            return;
        }
        this.z = true;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1697830uAs abstractC1697830uAs;
        if (getItemViewType(i) != Integer.MAX_VALUE) {
            if (viewHolder instanceof AbstractC1697830uAs) {
                abstractC1697830uAs = (AbstractC1697830uAs) viewHolder;
            } else {
                abstractC1697830uAs = null;
            }
            LLLLZLL(abstractC1697830uAs, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (Integer.MAX_VALUE == i) {
            final View view = this.y;
            Intrinsics.checkNotNull(view);
            return new RecyclerView.ViewHolder(view) { // from class: X.0eVJ
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(view);
                    Intrinsics.checkNotNullParameter(view, "itemView");
                }
            };
        }
        return LLLLZLLIL(i, parent);
    }
}
