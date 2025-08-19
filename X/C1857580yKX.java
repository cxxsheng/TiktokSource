package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0yKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1857580yKX extends BaseAdapter<AbstractC1859050yMu> implements C0B7U {
    public static final int y = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
    public final LifecycleOwner x;

    @Override // X.C0B7U
    public final List<Long> LLJLILLLLZIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (i < 0) {
            return CameraPositionSearchWaitTime.DEFAULT;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C1859020yMr) {
            ((C1859020yMr) viewHolder).h2(this.x);
        } else {
            if (!(viewHolder instanceof AbstractC1858830yMY)) {
                return;
            }
            ((AbstractC1858830yMY) viewHolder).h2(this.x);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof C1859020yMr) {
            ((C1859020yMr) viewHolder).detachView();
        } else {
            if (!(viewHolder instanceof AbstractC1858830yMY)) {
                return;
            }
            ((AbstractC1858830yMY) viewHolder).detachView();
        }
    }

    public C1857580yKX(LifecycleOwner lifecycleOwner, RecyclerView recyclerView) {
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.__res_0x7f060198);
        LLLLLJIL(R.string.__res_0x7f1143f6);
        this.x = lifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        return new C1859030yMs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1a44, viewGroup, false), this, "");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 0;
        if (viewHolder instanceof C1857600yKZ) {
            ((C1857600yKZ) viewHolder).a.setText(((C0K8M) ((AbstractC1859050yMu) this.mItems.get(i))).q);
        } else {
            ((C1859020yMr) viewHolder).j2((AbstractC1859050yMu) this.mItems.get(i), i);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.itemView.getLayoutParams();
        int i3 = marginLayoutParams.leftMargin;
        if (i == 0) {
            i2 = y;
        }
        marginLayoutParams.setMargins(i3, i2, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        super.onBindViewHolder(viewHolder, i, list);
    }

    public void LLILII(int i, int i2, Context context, AbstractC1859050yMu abstractC1859050yMu) {
        if (i2 == 0) {
            if (abstractC1859050yMu.p != null) {
                C1858930yMi.LIZ(context, i, abstractC1859050yMu.LJIIZILJ(), "doAction");
                abstractC1859050yMu.p.LIZ(context, abstractC1859050yMu, 0, i, null);
                return;
            } else {
                C1858930yMi.LIZ(context, i, abstractC1859050yMu.LJIIZILJ(), "getAction==null");
                return;
            }
        }
        if (abstractC1859050yMu.LJIIIIZZ() == null) {
            abstractC1859050yMu.LJJJIL(new HashMap<>());
        }
        abstractC1859050yMu.LJIIIIZZ().put("position", String.valueOf(i));
        if (abstractC1859050yMu.p != null) {
            C1858930yMi.LIZ(context, i, abstractC1859050yMu.LJIIZILJ(), "doAction");
            abstractC1859050yMu.p.LIZ(context, abstractC1859050yMu, i2, i, null);
        } else {
            C1858930yMi.LIZ(context, i, abstractC1859050yMu.LJIIZILJ(), "getAction==null");
        }
        notifyItemChanged(i);
    }
}
