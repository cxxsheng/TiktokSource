package X;

import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.infosticker.view.internal.base.StickerItemViewKt;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359290lMq extends BaseInfoStickerListView<InfoStickerEffect> implements InterfaceC1354420lEz<EffectCategoryModel, InfoStickerEffect>, InterfaceC1359340lMv {
    public final LifecycleOwner LJJIJ;
    public final InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public C1359310lMs LJJIL;
    public C1359320lMt LJJIZ;
    public C1359320lMt LJJJ;
    public final List<Pair<EffectCategoryModel, List<InfoStickerEffect>>> LJJJI;
    public final BehaviorSubject<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> LJJJIL;
    public boolean LJJJJ;
    public View LJJJJI;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final LifecycleOwner LJIIIZ() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIIJ() {
        return this.LJJIJIIJIL;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0lMs, androidx.recyclerview.widget.RecyclerView$Adapter<androidx.recyclerview.widget.RecyclerView$ViewHolder>] */
    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJJI() {
        final RecyclerView.Adapter<RecyclerView.ViewHolder> adapterLJJI = super.LJJI();
        ?? r0 = new AbstractC1021160cZT<EffectCategoryModel>(this, adapterLJJI) { // from class: X.0lMs
            public final /* synthetic */ C1359290lMq d;

            @Override // X.AbstractC1021160cZT
            public final RecyclerView.ViewHolder LLLLL(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1359290lMq c1359290lMq = this.d;
                c1359290lMq.getClass();
                if (c1359290lMq.LJJIJL) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3743, parent, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4b);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNull(textView);
                    return new C1359320lMt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, textView);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d43, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C1359270lMo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(adapterLJJI);
                Intrinsics.checkNotNullParameter(adapterLJJI, "delegate");
                this.d = this;
            }

            @Override // X.AbstractC1021160cZT
            public final void LLLLJI(RecyclerView.ViewHolder holder, EffectCategoryModel effectCategoryModel) {
                EffectCategoryModel data = effectCategoryModel;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                this.d.LJJIIZI(holder, data);
            }
        };
        this.LJJIL = r0;
        return r0;
    }

    public final Observable<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> LJJIJ() {
        Observable<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> observableHide = this.LJJJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1359340lMv
    public final void LIZIZ() {
        if (!this.LJJIJLIJ || this.LJJJJ) {
            return;
        }
        this.LJJJJ = true;
        LJIILIIL(this.LJJIJ);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView, X.InterfaceC1359640lNP
    public final void destroy() {
        MutableLiveData mutableLiveDataW1;
        super.destroy();
        InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> interfaceC1354240lEh = this.LJJIJIIJI;
        if (interfaceC1354240lEh != null && (mutableLiveDataW1 = interfaceC1354240lEh.w1()) != null) {
            mutableLiveDataW1.removeObservers(this.LJJIJ);
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        if (this.LJJIJL) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.h68);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y4b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LJJIZ = new C1359320lMt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.h6m);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.y4b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.LJJJ = new C1359320lMt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIILL(int i) {
        C1359310lMs c1359310lMs = this.LJJIL;
        if (c1359310lMs != null) {
            i = c1359310lMs.LLLLLILLIL(i);
        }
        return super.LJIILL(i);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final View LJJIFFI(ViewGroup viewGroup) throws Throwable {
        if (this.LJJIJL) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d3732, viewGroup, this.LJJIJIL);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.LJJIFFI(viewGroup);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILIIL(LifecycleOwner lifecycle) {
        MutableLiveData mutableLiveDataW1;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super.LJIILIIL(lifecycle);
        InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> interfaceC1354240lEh = this.LJJIJIIJI;
        if (interfaceC1354240lEh != null && (mutableLiveDataW1 = interfaceC1354240lEh.w1()) != null) {
            mutableLiveDataW1.observe(lifecycle, new AObjectS166S0100000_29(this, 258));
        }
        if (this.LJJIJL) {
            LJIIJJI().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0lMr
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    LinearLayoutManager linearLayoutManager;
                    C1359310lMs c1359310lMs;
                    Object next;
                    Pair pair;
                    EffectCategoryModel effectCategoryModel;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    if (((ArrayList) this.a.LJJJI).isEmpty()) {
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        C1359290lMq c1359290lMq = this.a;
                        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (viewFindViewByPosition != null && (c1359310lMs = c1359290lMq.LJJIL) != null) {
                            Object obj = c1359310lMs.c;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry : ((LinkedHashMap) obj).entrySet()) {
                                if (((Number) entry.getKey()).intValue() < iFindFirstVisibleItemPosition) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            Iterator it = linkedHashMap.entrySet().iterator();
                            if (!it.hasNext()) {
                                next = null;
                            } else {
                                next = it.next();
                                if (it.hasNext()) {
                                    int iIntValue = ((Number) ((Map.Entry) next).getKey()).intValue();
                                    do {
                                        Object next2 = it.next();
                                        int iIntValue2 = ((Number) ((Map.Entry) next2).getKey()).intValue();
                                        if (iIntValue < iIntValue2) {
                                            next = next2;
                                            iIntValue = iIntValue2;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) next;
                            if (entry2 != null) {
                                pair = new Pair(entry2.getKey(), entry2.getValue());
                            } else {
                                pair = null;
                            }
                            C1359320lMt c1359320lMt = c1359290lMq.LJJIZ;
                            Intrinsics.checkNotNull(c1359320lMt);
                            if (pair == null || (effectCategoryModel = (EffectCategoryModel) pair.getSecond()) == null) {
                                effectCategoryModel = (EffectCategoryModel) ((Pair) CollectionsKt___CollectionsKt.first((List) c1359290lMq.LJJJI)).getFirst();
                            }
                            c1359290lMq.LJJIIZI(c1359320lMt, effectCategoryModel);
                            EffectCategoryModel effectCategoryModel2 = (EffectCategoryModel) ((LinkedHashMap) c1359310lMs.c).get(Integer.valueOf(iFindFirstVisibleItemPosition));
                            if (effectCategoryModel2 != null) {
                                int top = viewFindViewByPosition.getTop();
                                C1359320lMt c1359320lMt2 = c1359290lMq.LJJJ;
                                Intrinsics.checkNotNull(c1359320lMt2);
                                if (top > (-c1359320lMt2.itemView.getMeasuredHeight())) {
                                    C1359320lMt c1359320lMt3 = c1359290lMq.LJJIZ;
                                    Intrinsics.checkNotNull(c1359320lMt3);
                                    c1359320lMt3.itemView.setTranslationY(viewFindViewByPosition.getTop());
                                    C1359320lMt c1359320lMt4 = c1359290lMq.LJJJ;
                                    Intrinsics.checkNotNull(c1359320lMt4);
                                    c1359320lMt4.itemView.setVisibility(0);
                                    C1359320lMt c1359320lMt5 = c1359290lMq.LJJJ;
                                    Intrinsics.checkNotNull(c1359320lMt5);
                                    c1359320lMt5.itemView.setTranslationY(viewFindViewByPosition.getTop());
                                    C1359320lMt c1359320lMt6 = c1359290lMq.LJJJ;
                                    Intrinsics.checkNotNull(c1359320lMt6);
                                    c1359290lMq.LJJIIZI(c1359320lMt6, effectCategoryModel2);
                                    viewFindViewByPosition.setVisibility(4);
                                    c1359290lMq.LJJJJI = viewFindViewByPosition;
                                    return;
                                }
                            }
                            C1359320lMt c1359320lMt7 = c1359290lMq.LJJIZ;
                            Intrinsics.checkNotNull(c1359320lMt7);
                            c1359320lMt7.itemView.setTranslationY(0.0f);
                            C1359320lMt c1359320lMt8 = c1359290lMq.LJJJ;
                            Intrinsics.checkNotNull(c1359320lMt8);
                            c1359320lMt8.itemView.setVisibility(4);
                            View view = c1359290lMq.LJJJJI;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            c1359290lMq.LJJJJI = null;
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView LJJIIJ(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RecyclerView recyclerViewLJJIIJ = super.LJJIIJ(content);
        if (this.LJJIJIIJIL >= 4) {
            Context context = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerViewLJJIIJ.setFadingEdgeLength((int) UIUtils.dip2Px(context, 4.0f));
            recyclerViewLJJIIJ.setVerticalFadingEdgeEnabled(true);
            Context context2 = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context2, 3.0f);
            recyclerViewLJJIIJ.setPadding(iDip2Px, 0, iDip2Px, 0);
        }
        return recyclerViewLJJIIJ;
    }

    public final void LJJIIZI(RecyclerView.ViewHolder holder, EffectCategoryModel category) {
        C1359320lMt c1359320lMt;
        TextView textView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(category, "category");
        if (this.LJJIJL && (holder instanceof C1359320lMt) && (c1359320lMt = (C1359320lMt) holder) != null && (textView = c1359320lMt.a) != null) {
            textView.setText(category.getName());
        }
    }

    @Override // X.InterfaceC1354420lEz
    public final void LIZ(int i, Object data) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = CollectionsKt___CollectionsKt.take(this.LJJJI, i).iterator();
        int iLLLLLIL = 0;
        while (it.hasNext()) {
            iLLLLLIL += ((List) ((Pair) it.next()).getSecond()).size();
        }
        List<Tuple3<InfoStickerEffect, CommonDataState, Integer>> data2 = LJIIIIZZ().getData();
        int size = data2.size();
        while (iLLLLLIL < size) {
            if (Intrinsics.areEqual(data2.get(iLLLLLIL).LIZ, data)) {
                if (iLLLLLIL >= 0) {
                    RecyclerView.LayoutManager layoutManager = LJIIJJI().getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        C1359310lMs c1359310lMs = this.LJJIL;
                        if (c1359310lMs != null) {
                            iLLLLLIL = c1359310lMs.LLLLLIL(iLLLLLIL);
                        }
                        linearLayoutManager.scrollToPositionWithOffset(iLLLLLIL, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            iLLLLLIL++;
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.ViewHolder LJI(ViewGroup parent, int i, Function3<? super InfoStickerEffect, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        Pair<FrameLayout, EffectResourceStickerView> pairLIZJ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (this.LJJIJIIJIL >= 4) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pairLIZJ = StickerItemViewKt.LIZLLL(context);
        } else {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            pairLIZJ = StickerItemViewKt.LIZJ(context2);
        }
        return new C1360300lOT(pairLIZJ.getFirst(), pairLIZJ.getSecond(), clickListener);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJ(RecyclerView.ViewHolder holder, int i, InfoStickerEffect sticker, CommonDataState state, Integer num) {
        AbstractC1359430lN4 abstractC1359430lN4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((holder instanceof C1360300lOT) && (abstractC1359430lN4 = (AbstractC1359430lN4) holder) != null) {
            abstractC1359430lN4.h2(sticker, i, state, num);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1359290lMq(Context context, LifecycleOwner lifecycle, InterfaceC1354240lEh interfaceC1354240lEh, InterfaceC1359130lMa interfaceC1359130lMa, ViewGroup viewGroup, int i, boolean z, boolean z2, Function1 function1) {
        boolean z3 = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super(context, lifecycle, interfaceC1354240lEh, interfaceC1359130lMa, viewGroup, i, z3, false, z3, function1);
        this.LJJIJ = lifecycle;
        this.LJJIJIIJI = interfaceC1354240lEh;
        this.LJJIJIIJIL = i;
        this.LJJIJIL = true;
        this.LJJIJL = z;
        this.LJJIJLIJ = z2;
        this.LJJJI = new ArrayList();
        BehaviorSubject<List<Pair<EffectCategoryModel, List<InfoStickerEffect>>>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJJJIL = behaviorSubjectCreate;
    }
}
