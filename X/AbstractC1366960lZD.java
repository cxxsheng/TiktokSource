package X;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0lZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1366960lZD<T> extends AbstractC1367260lZh<T> {
    public boolean o;

    public abstract RecyclerView.ViewHolder LLLLLJIL(ViewGroup viewGroup);

    public abstract int LLLLLJLJLL(int i);

    public abstract void LLLLLL(int i, RecyclerView.ViewHolder viewHolder);

    @Override // X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public int getBasicItemCount() {
        return super.getBasicItemCount() + 2;
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        if (i == 0) {
            return -2;
        }
        if (i == getBasicItemCount() - 1) {
            return -5;
        }
        return LLLLLJLJLL(i);
    }

    @Override // X.AbstractC1367010lZI, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lZE
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZIZ.getBasicItemViewType(i) != -2 && this.LIZIZ.getBasicItemViewType(i) != -5 && this.LIZIZ.getBasicItemViewType(i) != -4 && this.LIZIZ.getItemViewType(i) != Integer.MIN_VALUE) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    public static View LLLLLILLIL(int i, ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) UIUtils.dip2Px(viewGroup.getContext(), i));
        View view = new View(viewGroup.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundColor(0);
        return view;
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != -5) {
            if (basicItemViewType != -4) {
                if (basicItemViewType != -3) {
                    if (basicItemViewType != -2) {
                        LLLLLL(i, viewHolder);
                        return;
                    }
                    return;
                }
                C991903nW c991903nW = (C991903nW) viewHolder;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c991903nW.a, "rotation", 0.0f, 360.0f);
                c991903nW.b = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(800L);
                c991903nW.b.setRepeatMode(1);
                c991903nW.b.setRepeatCount(-1);
                c991903nW.b.start();
                return;
            }
            viewHolder.getClass();
        }
    }

    @Override // X.AbstractC1367000lZH
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i != -5) {
            if (i != -4) {
                if (i != -3) {
                    if (i != -2) {
                        return LLLLLJIL(viewGroup);
                    }
                    final View viewLLLLLILLIL = LLLLLILLIL(5, viewGroup);
                    return new RecyclerView.ViewHolder(viewLLLLLILLIL) { // from class: X.0lZF
                    };
                }
                return new C991903nW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e8c, viewGroup, false));
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e8b, viewGroup, false);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lZG
            };
        }
        final View viewLLLLLILLIL2 = LLLLLILLIL(8, viewGroup);
        return new RecyclerView.ViewHolder(viewLLLLLILLIL2) { // from class: X.0lZF
        };
    }
}
