package X;

import Y.ACListenerS10S0300000_9;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.RecommendKeywordUIManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUD extends RecyclerView.Adapter<C0GUE> {
    public final AsyncListDiffer<C419680GQx> a = new AsyncListDiffer<>(this, new DiffUtil.ItemCallback<C419680GQx>() { // from class: X.0GXq
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(C419680GQx oldItem, C419680GQx newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(C419680GQx oldItem, C419680GQx newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final Object getChangePayload(C419680GQx oldItem, C419680GQx newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return newItem;
        }
    });
    public final /* synthetic */ RecommendKeywordUIManager b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public C0GUD(RecommendKeywordUIManager recommendKeywordUIManager) {
        this.b = recommendKeywordUIManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0GUE holder = (C0GUE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C419680GQx c419680GQx = this.a.getCurrentList().get(i);
        Intrinsics.checkNotNull(c419680GQx);
        LLLLIL(holder, c419680GQx);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d022c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0GUE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void LLLLIL(C0GUE c0gue, C419680GQx c419680GQx) {
        String str;
        CheckedTextView checkedTextView = c0gue.a;
        String str2 = c419680GQx.LIZJ;
        if (str2 != null && str2.length() != 0) {
            str = c419680GQx.LIZJ;
        } else {
            str = c419680GQx.LIZ;
        }
        checkedTextView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0gue.a, new ACListenerS10S0300000_9(c0gue, this, c419680GQx, 1));
        c0gue.a.setChecked(c419680GQx.LIZLLL);
        if (!c419680GQx.LJFF) {
            c419680GQx.LJFF = true;
            this.b.LJI.invoke(c419680GQx, Integer.valueOf(c0gue.getAdapterPosition()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        Object next;
        C0GUE holder = (C0GUE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Iterator it = payloads.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!(next instanceof C419680GQx));
        if ((next instanceof C419680GQx) && next != null) {
            List<C419680GQx> currentList = this.a.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            LLLLIL(holder, currentList.get(i));
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
