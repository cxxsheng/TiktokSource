package X;

import Y.AObjectS151S0100000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.ss.android.ugc.aweme.im.search.ui.JumpToIntegratedSearchVH;
import com.ss.android.ugc.aweme.im.search.ui.SearchHistoryListVH;
import com.ss.android.ugc.aweme.im.search.ui.SearchResultContactVH;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yK8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857330yK8 extends BaseAdapter<RecyclerView.ViewHolder> {
    public boolean A;
    public Long B;
    public final ImSearchViewModel x;
    public boolean y;
    public final MutableLiveData<Boolean> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (Intrinsics.areEqual(this.z.getValue(), Boolean.TRUE)) {
            return 1;
        }
        int itemCount = this.x.getItemCount();
        if (this.y) {
            return itemCount + 1 + 1;
        }
        return itemCount;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof SearchResultContactVH) {
            holder.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (this.y) {
            if (i == getBasicItemCount() - 1) {
                return 2;
            }
            if (i == 0) {
                return 1;
            }
            return super.getBasicItemViewType(i);
        }
        if (this.x.a == 4) {
            if (i == 0) {
                return 3;
            }
            return super.getBasicItemViewType(i);
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof SearchResultContactVH) {
            SearchResultContactVH searchResultContactVH = (SearchResultContactVH) holder;
            AbstractC1857320yK7 abstractC1857320yK7 = searchResultContactVH.y;
            if (abstractC1857320yK7 != null) {
                if (abstractC1857320yK7.LIZIZ != searchResultContactVH.w.f10885m) {
                    abstractC1857320yK7.LIZIZ = searchResultContactVH.w.f10885m;
                } else {
                    return;
                }
            }
            C1857350yKA c1857350yKA = C1857350yKA.LIZ;
            Integer numValueOf = Integer.valueOf(searchResultContactVH.w.a);
            int iDl1 = searchResultContactVH.w.dl1(searchResultContactVH.z);
            int i2 = searchResultContactVH.w.f10885m;
            AbstractC1857320yK7 abstractC1857320yK72 = searchResultContactVH.y;
            c1857350yKA.getClass();
            C1857350yKA.LJ(numValueOf, iDl1, i2, abstractC1857320yK72, "im_search_result_show", null);
            if (ImSearchColorRing.LIZJ) {
                if (searchResultContactVH.b.y || (i = searchResultContactVH.w.a) == 1 || i == 3) {
                    Pair pairS2 = SearchResultContactVH.s2(searchResultContactVH.y);
                    String str = (String) pairS2.getFirst();
                    String str2 = (String) pairS2.getSecond();
                    if (str != null && C1857350yKA.LIZIZ(str)) {
                        C0FF8 c0ff8 = new C0FF8();
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZ = str;
                        userRequestParam.LIZIZ = str2;
                        UserRequestParam userRequestParam2 = c0ff8.LIZ;
                        userRequestParam2.LJ = "SearchResultContactVH-bindConversation-2";
                        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS161S1100000_36(searchResultContactVH, str, 19));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!(holder instanceof JumpToIntegratedSearchVH)) {
            return;
        }
        JumpToIntegratedSearchVH jumpToIntegratedSearchVH = (JumpToIntegratedSearchVH) holder;
        if (!jumpToIntegratedSearchVH.e) {
            return;
        }
        jumpToIntegratedSearchVH.e = false;
        C1857350yKA c1857350yKA2 = C1857350yKA.LIZ;
        Integer numValueOf2 = Integer.valueOf(jumpToIntegratedSearchVH.f.a);
        int i3 = jumpToIntegratedSearchVH.f.f10885m;
        C1857310yK6 c1857310yK6 = jumpToIntegratedSearchVH.d;
        c1857350yKA2.getClass();
        C1857350yKA.LJ(numValueOf2, 0, i3, c1857310yK6, "im_search_result_show", null);
    }

    public C1857330yK8(ImSearchViewModel vm, ImBaseSearchActivity activity) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = vm;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.z = mutableLiveData;
        this.B = 0L;
        vm.c.observe(activity, new AObjectS151S0100000_13(this, 94));
        mutableLiveData.observe(activity, new AObjectS151S0100000_13(this, 95));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (IMMsgTabUIOptExp.LIZ()) {
                    i2 = R.layout.__res_0x7f0d1a19;
                } else {
                    i2 = R.layout.__res_0x7f0d1a18;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new SearchResultContactVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1925, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new JumpToIntegratedSearchVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a1a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new SearchHistoryListVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.y) {
            if (i == 0 && (holder instanceof SearchHistoryListVH)) {
                ((SearchHistoryListVH) holder).bind();
                return;
            }
            ImSearchViewModel imSearchViewModel = this.x;
            if (imSearchViewModel.a == 4 && i == 1) {
                if (holder instanceof SearchResultContactVH) {
                    ((SearchResultContactVH) holder).k2(imSearchViewModel.j, 0, this);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wrong holder type: ");
                sb.append(holder.getClass().getCanonicalName());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            if (i == getBasicItemCount() - 1) {
                if (holder instanceof JumpToIntegratedSearchVH) {
                    holder.getClass();
                    if (!DefaultFlavorService.LIZIZ().LJJJJJ()) {
                        holder.itemView.setVisibility(8);
                        return;
                    } else {
                        holder.itemView.setVisibility(0);
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Wrong holder type: ");
                sb2.append(holder.getClass().getCanonicalName());
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                return;
            }
            int i2 = i - 1;
            AbstractC1857320yK7 abstractC1857320yK7Zk1 = this.x.Zk1(i2);
            if (holder instanceof SearchResultContactVH) {
                ((SearchResultContactVH) holder).k2(abstractC1857320yK7Zk1, i2, this);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Wrong holder type: ");
            sb3.append(holder.getClass().getCanonicalName());
            IMLog.LIZJ(StringBuilderCache.release(sb3));
            return;
        }
        ImSearchViewModel imSearchViewModel2 = this.x;
        if (imSearchViewModel2.a == 4 && i == 0) {
            if (holder instanceof SearchResultContactVH) {
                ((SearchResultContactVH) holder).k2(imSearchViewModel2.j, 0, this);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Wrong holder type: ");
            sb4.append(holder.getClass().getCanonicalName());
            IMLog.LIZJ(StringBuilderCache.release(sb4));
            return;
        }
        AbstractC1857320yK7 abstractC1857320yK7Zk12 = imSearchViewModel2.Zk1(i);
        if (holder instanceof SearchResultContactVH) {
            ((SearchResultContactVH) holder).k2(abstractC1857320yK7Zk12, i, this);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Wrong holder type: ");
        sb5.append(holder.getClass().getCanonicalName());
        IMLog.LIZJ(StringBuilderCache.release(sb5));
    }
}
