package X;

import android.os.Bundle;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infosticker.InfoStickerCategoryParams;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366880lZ5 extends AbstractC1366960lZD<EffectCategoryResponse> {
    public final FragmentActivity p;
    public InterfaceC1366860lZ3 x;
    public final SparseBooleanArray r = new SparseBooleanArray();
    public final SparseArray<StickerWrapper> s = new SparseArray<>();

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, C1366900lZ7> f3274t = new HashMap<>();
    public boolean w = true;
    public final String q = null;
    public final ArrayList<Integer> u = new ArrayList<>();
    public final HashMap<String, Integer> v = new HashMap<>();

    @Override // X.AbstractC1366960lZD, X.AbstractC1367260lZh, X.AbstractC1367000lZH
    public final int getBasicItemCount() {
        return this.r.size() + 2;
    }

    @Override // X.AbstractC1366960lZD
    public final int LLLLLJLJLL(int i) {
        if (!this.r.get(i - 1)) {
            return 1;
        }
        return 4;
    }

    @Override // X.AbstractC1366960lZD
    public final RecyclerView.ViewHolder LLLLLJIL(ViewGroup viewGroup) {
        C1366900lZ7 c1366900lZ7 = new C1366900lZ7(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d02a7, viewGroup, false), this.p, this);
        c1366900lZ7.g = "sticker";
        c1366900lZ7.c = this.o;
        return c1366900lZ7;
    }

    @Override // X.AbstractC1366960lZD, X.AbstractC1367010lZI, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lZ6
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZIZ.getBasicItemViewType(i) != -2 && this.LIZIZ.getBasicItemViewType(i) != -5 && this.LIZIZ.getBasicItemViewType(i) != -4 && this.LIZIZ.getBasicItemViewType(i) != 3 && this.LIZIZ.getBasicItemViewType(i) != 4 && this.LIZIZ.getItemViewType(i) != Integer.MIN_VALUE) {
                        return 1;
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    public C1366880lZ5(FragmentActivity fragmentActivity) {
        this.p = fragmentActivity;
    }

    @Override // X.AbstractC1367260lZh
    public final void setData(List<EffectCategoryResponse> list) {
        InfoStickerCategoryParams infoStickerCategoryParams;
        super.setData(list);
        if (Lists.isEmpty(list)) {
            return;
        }
        VideoPublishEditModel videoPublishEditModel = C1375450lmu.LIZJ(this.p).g;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            EffectCategoryResponse effectCategoryResponse = list.get(i2);
            if (effectCategoryResponse != null && !Lists.isEmpty(effectCategoryResponse.getTotalEffects())) {
                ArrayList<Integer> arrayList = this.u;
                if (arrayList != null) {
                    arrayList.add(Integer.valueOf(i + 1));
                }
                HashMap<String, Integer> map = this.v;
                if (map != null) {
                    map.put(effectCategoryResponse.getName(), Integer.valueOf(i2));
                }
                for (int i3 = 0; i3 < effectCategoryResponse.getTotalEffects().size(); i3++) {
                    StickerWrapper stickerWrapperLIZ = StickerWrapper.LIZ(effectCategoryResponse.getTotalEffects().get(i3), effectCategoryResponse.getName());
                    InterfaceC1366860lZ3 interfaceC1366860lZ3 = this.x;
                    if (interfaceC1366860lZ3 == null || !interfaceC1366860lZ3.LJJZ(stickerWrapperLIZ.a)) {
                        if (this.w || !C739500Ssr.LJIIIZ(stickerWrapperLIZ.a)) {
                            this.r.put(i, false);
                            this.s.put(i, stickerWrapperLIZ);
                            i++;
                        }
                        if (videoPublishEditModel != null && (infoStickerCategoryParams = videoPublishEditModel.infoStickerCategoryParams) != null && infoStickerCategoryParams.getInfoStickerCategoryMap() != null) {
                            videoPublishEditModel.infoStickerCategoryParams.getInfoStickerCategoryMap().put(stickerWrapperLIZ.a.getEffectId(), effectCategoryResponse.getId());
                        }
                    }
                }
                if (i2 != size - 1) {
                    this.r.put(i, true);
                    i++;
                }
            }
        }
    }

    @Override // X.AbstractC1366960lZD, X.AbstractC1367000lZH
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i == 3) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1d43, viewGroup, false);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0UgZ
                public final View a;

                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.divider);
                }
            };
        }
        if (i == 4) {
            return new C1366830lZ0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1d44, viewGroup, false));
        }
        return super.onCreateBasicViewHolder(viewGroup, i);
    }

    @Override // X.AbstractC1366960lZD
    public final void LLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        StickerWrapper stickerWrapper;
        Integer num;
        Integer num2;
        Bundle bundle = new Bundle();
        if (i == 1 && this.s.size() > 0 && this.s.get(0) != null) {
            bundle.putString("bundle_pre_subtitle", this.s.get(0).b);
        }
        if (LLLLLJLJLL(i) == 1) {
            StickerWrapper stickerWrapper2 = this.s.get(i - 1);
            if (stickerWrapper2 != null) {
                C1366900lZ7 c1366900lZ7 = (C1366900lZ7) viewHolder;
                c1366900lZ7.h2(this.p, stickerWrapper2, this.q);
                c1366900lZ7.getClass();
                this.f3274t.put(stickerWrapper2.a.getEffectId(), c1366900lZ7);
                bundle.putString("bundle_subtitle", stickerWrapper2.b);
                bundle.putInt("bundle_view_type", 1);
                HashMap<String, Integer> map = this.v;
                if (map != null && (num2 = map.get(stickerWrapper2.b)) != null) {
                    bundle.putInt("bundle_subtitle_position", num2.intValue());
                }
            }
        } else if (LLLLLJLJLL(i) == 4 && (stickerWrapper = this.s.get(i)) != null) {
            C1366830lZ0 c1366830lZ0 = (C1366830lZ0) viewHolder;
            String category = stickerWrapper.b;
            c1366830lZ0.getClass();
            Intrinsics.checkNotNullParameter(category, "category");
            c1366830lZ0.a.setText(category);
            bundle.putString("bundle_subtitle", stickerWrapper.b);
            StickerWrapper stickerWrapper3 = this.s.get(i - 2);
            if (stickerWrapper3 != null) {
                bundle.putString("bundle_pre_subtitle", stickerWrapper3.b);
            }
            bundle.putInt("bundle_view_type", 4);
            HashMap<String, Integer> map2 = this.v;
            if (map2 != null && (num = map2.get(stickerWrapper.b)) != null) {
                bundle.putInt("bundle_subtitle_position", num.intValue());
            }
        }
        viewHolder.itemView.setTag(bundle);
    }
}
