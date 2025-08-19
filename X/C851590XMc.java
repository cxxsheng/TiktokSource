package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.utility.view.RecyclerViewUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0XMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851590XMc extends C0XMU<RecyclerView.ViewHolder> {
    public static final boolean l = Logger.debug();
    public final Map<Object, AbstractC851600XMd<?, RecyclerView.ViewHolder>> h = new HashMap();
    public final Map<Integer, AbstractC851600XMd<?, RecyclerView.ViewHolder>> i = new HashMap();
    public List<Object> j;
    public LayoutInflater k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        AbstractC851600XMd<?, ?> abstractC851600XMdLLLLLILLIL;
        if (viewHolder != null && (abstractC851600XMdLLLLLILLIL = LLLLLILLIL(viewHolder.itemView)) != null) {
            abstractC851600XMdLLLLLILLIL.LJ(viewHolder);
        }
    }

    public final AbstractC851600XMd<?, ?> LLLLLILLIL(View view) {
        Object tag;
        if (view != null) {
            tag = view.getTag(R.id.etm);
        } else {
            tag = null;
        }
        if (!(tag instanceof Integer)) {
            return null;
        }
        return (AbstractC851600XMd) ((HashMap) this.i).get(Integer.valueOf(((Integer) tag).intValue()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj;
        Object dataType;
        if (i >= 0 && i < this.j.size() && (obj = this.j.get(i)) != null) {
            if (obj instanceof InterfaceC851620XMf) {
                dataType = ((InterfaceC851620XMf) obj).getDataType();
            } else {
                dataType = obj.getClass();
            }
            AbstractC851600XMd abstractC851600XMd = (AbstractC851600XMd) ((HashMap) this.h).get(dataType);
            if (abstractC851600XMd != null) {
                return abstractC851600XMd.LIZIZ();
            }
        }
        return C851610XMe.LIZIZ;
    }

    public final void LLLLLIL(AbstractC851600XMd<?, RecyclerView.ViewHolder> abstractC851600XMd) {
        if (abstractC851600XMd == null) {
            return;
        }
        AbstractC851600XMd<?, RecyclerView.ViewHolder> abstractC851600XMdPut = this.h.put(abstractC851600XMd.LIZ(), abstractC851600XMd);
        boolean z = l;
        if (z && abstractC851600XMdPut != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC851600XMd.LIZ());
            sb.append(" has multiple templates.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        int iLIZIZ = abstractC851600XMd.LIZIZ();
        AbstractC851600XMd<?, RecyclerView.ViewHolder> abstractC851600XMd2 = this.i.get(Integer.valueOf(iLIZIZ));
        if (z && abstractC851600XMd2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the viewType: ");
            sb2.append(iLIZIZ);
            sb2.append(", has already template.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        this.i.put(Integer.valueOf(iLIZIZ), abstractC851600XMd);
    }

    @Override // X.C0XMU
    public final boolean LLLLIL(int i, RecyclerView.ViewHolder viewHolder) {
        LLLLLILLIL(viewHolder.itemView);
        return super.LLLLIL(i, viewHolder);
    }

    @Override // X.C0XMU
    public final void LLLLJI(RecyclerView recyclerView, int i) {
        if (recyclerView == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2);
            if (LLLLLILLIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                RecyclerViewUtils.getChildViewHolder(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    @Override // X.C0XMU, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object obj;
        super.onBindViewHolder(viewHolder, i);
        View view = viewHolder.itemView;
        if (view == null && l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("item view is null, position = ");
            sb.append(i);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        AbstractC851600XMd<?, ?> abstractC851600XMdLLLLLILLIL = LLLLLILLIL(view);
        if (i >= 0 && i < this.j.size()) {
            obj = this.j.get(i);
        } else {
            obj = null;
        }
        if (abstractC851600XMdLLLLLILLIL != null && obj != null) {
            abstractC851600XMdLLLLLILLIL.LIZJ(obj, viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        if (this.k == null) {
            this.k = LayoutInflater.from(viewGroup.getContext());
        }
        AbstractC851600XMd abstractC851600XMd = (AbstractC851600XMd) ((HashMap) this.i).get(Integer.valueOf(i));
        if (abstractC851600XMd != null) {
            RecyclerView.ViewHolder viewHolderLIZLLL = abstractC851600XMd.LIZLLL(this.k, viewGroup);
            if (viewHolderLIZLLL != null && (view = viewHolderLIZLLL.itemView) != null) {
                view.setTag(R.id.etm, Integer.valueOf(i));
            }
            return viewHolderLIZLLL;
        }
        return null;
    }

    public C851590XMc(List<AbstractC851600XMd<?, RecyclerView.ViewHolder>> list, List<?> list2) {
        this.j = list2 == null ? new ArrayList<>() : list2;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            LLLLLIL((AbstractC851600XMd) it.next());
        }
        if (!l) {
            if (!((HashMap) this.i).containsKey(Integer.valueOf(C851610XMe.LIZIZ))) {
                LLLLLIL(new C851610XMe());
            }
        }
    }
}
