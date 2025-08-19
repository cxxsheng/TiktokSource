package X;

import Y.ARunnableS39S0101000_29;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0lZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367070lZO extends AbstractC1367260lZh<FilterBean> {
    public static final /* synthetic */ int v = 0;
    public int o;
    public boolean p = true;
    public InterfaceC1367120lZT q;
    public RecyclerView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0SYB f3275t;
    public final InterfaceC1368210lbE u;

    @Override // X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public final int getBasicItemCount() {
        return super.getBasicItemCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1367260lZh
    public final void setData(List<FilterBean> list) {
        this.f3277m = list;
    }

    @Override // X.AbstractC1367010lZI, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.r = recyclerView;
    }

    @Override // X.AbstractC1367000lZH
    public final int getBasicItemViewType(int i) {
        if (((FilterBean) this.f3277m.get(i)).getName().equals("LINE")) {
            return 2;
        }
        return 1;
    }

    @Override // X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public final void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
        this.n = getItemCount();
    }

    public final void LLLLLILLIL(FilterBean filterBean) {
        if (filterBean == null) {
            return;
        }
        for (int i = 0; i < getItemCount(); i++) {
            if (filterBean.getId() == ((FilterBean) this.f3277m.get(i)).getId()) {
                RecyclerView recyclerView = this.r;
                if (recyclerView != null) {
                    if (recyclerView.getWidth() == 0) {
                        TimonTransmit.android_view_View_post(this.r, new ARunnableS39S0101000_29(this, i, 1));
                        return;
                    } else {
                        this.r.scrollToPosition(i);
                        return;
                    }
                }
                return;
            }
        }
    }

    public final void LLLLLJIL(boolean z) {
        this.s = z;
        int itemCount = getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (((FilterBean) this.f3277m.get(i)).getId() == this.o) {
                notifyItemChanged(i, this.f3277m.get(i));
                notifyItemRangeChanged(i, 1);
                return;
            }
        }
    }

    public final boolean LLLLLJLJLL(FilterBean filterBean) {
        int itemCount = getItemCount();
        int id = filterBean.getId();
        if (this.o == id) {
            return true;
        }
        int i = 0;
        while (true) {
            if (i >= itemCount) {
                break;
            }
            if (((FilterBean) this.f3277m.get(i)).getId() == this.o) {
                notifyItemChanged(i, this.f3277m.get(i));
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (((FilterBean) this.f3277m.get(i2)).getId() == id) {
                notifyItemChanged(i2, this.f3277m.get(i2));
                Effect effectLIZIZ = C0SYF.LIZIZ((FilterBean) this.f3277m.get(i2), this.u.LJIIL());
                C0SYB c0syb = this.f3275t;
                if (c0syb != null && effectLIZIZ != null) {
                    ((C0SY5) c0syb).LIZ.LIZIZ(effectLIZIZ.getId(), effectLIZIZ.getTagsUpdatedAt(), new IUpdateTagListener() { // from class: X.0lZS
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
                        public final void onFinally() {
                        }
                    });
                }
                RecyclerView recyclerView = this.r;
                if (recyclerView != null) {
                    if (recyclerView.getWidth() == 0) {
                        TimonTransmit.android_view_View_post(this.r, new ARunnableS39S0101000_29(this, i2, 1));
                    } else {
                        this.r.scrollToPosition(i2);
                    }
                }
                this.o = id;
                return true;
            }
        }
        return false;
    }

    public C1367070lZO(C0SYB c0syb, InterfaceC1368210lbE interfaceC1368210lbE) {
        this.f3275t = c0syb;
        this.u = interfaceC1368210lbE;
    }

    @Override // X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i != -4) {
            if (i != -3) {
                if (i != 2) {
                    return new C1367060lZN(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d029c, viewGroup, false));
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d029f, viewGroup, false);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0lZQ
                };
            }
            return new C991803nV(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d02a0, viewGroup, false));
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d029d, viewGroup, false);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0lZP
        };
    }

    @Override // X.AbstractC1367000lZH
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != -3) {
            if (basicItemViewType == 1) {
                C1367060lZN c1367060lZN = (C1367060lZN) viewHolder;
                FilterBean filterBean = (FilterBean) this.f3277m.get(i);
                C1369740ldh.LIZJ(c1367060lZN.b, filterBean.getThumbnailFileUri().toString());
                EffectResourceStickerView effectResourceStickerView = c1367060lZN.b;
                C1367070lZO c1367070lZO = c1367060lZN.e;
                if (!c1367070lZO.s && c1367070lZO.o == filterBean.getId()) {
                    z = true;
                } else {
                    z = false;
                }
                C1369740ldh.LJI(effectResourceStickerView, z);
                c1367060lZN.b.setText(filterBean.getName());
                FilterState filterStateLIZLLL = c1367060lZN.e.u.LIZLLL(filterBean.getId());
                if (c1367060lZN.c != filterStateLIZLLL) {
                    c1367060lZN.c = filterStateLIZLLL;
                    int i2 = C1361840lQx.LIZ[filterStateLIZLLL.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                c1367060lZN.a.setVisibility(0);
                                c1367060lZN.a.setImageResource(R.drawable.__res_0x7f080658);
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1367060lZN.a, "rotation", 0.0f, 360.0f);
                                c1367060lZN.d = objectAnimatorOfFloat;
                                objectAnimatorOfFloat.setDuration(800L);
                                c1367060lZN.d.setRepeatMode(1);
                                c1367060lZN.d.setRepeatCount(-1);
                                c1367060lZN.d.setInterpolator(new LinearInterpolator());
                                c1367060lZN.d.start();
                                return;
                            }
                            return;
                        }
                        c1367060lZN.h2();
                        c1367060lZN.a.setVisibility(8);
                        return;
                    }
                    c1367060lZN.h2();
                    c1367060lZN.a.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        C991803nV c991803nV = (C991803nV) viewHolder;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c991803nV.a, "rotation", 0.0f, 360.0f);
        c991803nV.b = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(800L);
        c991803nV.b.setRepeatMode(1);
        c991803nV.b.setRepeatCount(-1);
        c991803nV.b.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        boolean z;
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
            return;
        }
        if (getItemViewType(i) != 1) {
            return;
        }
        C1367060lZN c1367060lZN = (C1367060lZN) viewHolder;
        FilterBean filterBean = (FilterBean) this.f3277m.get(i);
        EffectResourceStickerView effectResourceStickerView = c1367060lZN.b;
        if (!this.s && this.o == filterBean.getId()) {
            z = true;
        } else {
            z = false;
        }
        C1369740ldh.LJI(effectResourceStickerView, z);
        if (this.o == filterBean.getId()) {
            C1369740ldh.LJI(c1367060lZN.b, true);
        }
        c1367060lZN.b.LJIIJJI(false);
    }
}
