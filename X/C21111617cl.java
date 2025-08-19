package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.MVIViewHolderImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* renamed from: X.17cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21111617cl<STATE extends MVIState<?>> extends RecyclerView.Adapter<MVIViewHolderImpl<?, ?>> {
    public List<? extends STATE> a = CollectionsKt__CollectionsKt.emptyList();
    public RecyclerView b;
    public final BaseMVIView<?, ?> c;
    public final Function2<ViewGroup, Integer, BaseMVIListItem<STATE, ?>> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object LLLLIL(InterfaceC21118517ds interfaceC21118517ds) {
        return ((AbstractC21117617dj) interfaceC21118517ds).LIZJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        MVIViewHolderImpl mVIViewHolderImpl = (MVIViewHolderImpl) viewHolder;
        mVIViewHolderImpl.b = true;
        mVIViewHolderImpl.a.unbind();
    }

    public final void LLLLJI(final Function0<Unit> function0) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.17cr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LLLLJI(function0);
                    }
                });
                return;
            }
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21111617cl(BaseMVIView<?, ?> baseMVIView, Function2<? super ViewGroup, ? super Integer, ? extends BaseMVIListItem<STATE, ?>> function2) {
        this.c = baseMVIView;
        this.d = function2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((MVIViewHolderImpl) viewHolder).h2(this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MVIViewHolderImpl(this.c, this.d.invoke(viewGroup, Integer.valueOf(i)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MVIViewHolderImpl<?, ?> mVIViewHolderImpl, int i, List<Object> list) {
        if (list.isEmpty()) {
            mVIViewHolderImpl.h2(this.a.get(i));
            return;
        }
        Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) list);
        if (objLast != null) {
            C21111217ch<STATE> c21111217ch = (C21111217ch) ((Map) objLast).get(Integer.valueOf(i));
            if (c21111217ch != null) {
                mVIViewHolderImpl.c.LIZJ(c21111217ch);
                return;
            } else {
                mVIViewHolderImpl.h2(this.a.get(i));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.Int, com.bytedance.android.anya.Diff<STATE>>");
    }
}
