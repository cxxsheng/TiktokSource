package com.bytedance.android.live.effect.beauty.smallitem;

import X.AbstractC1437200nOV;
import X.C1431860nFt;
import X.C1433660nIn;
import X.C1434140nJZ;
import X.C1435400nLb;
import X.C1437130nOO;
import X.C1437170nOS;
import X.InterfaceC1433650nIm;
import X.InterfaceC1434390nJy;
import X.InterfaceC1437160nOR;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSmallItemBeautyTemplateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC1433650nIm {
    public final int a;
    public final int b;
    public final LiveEffectContextFactoryDelegate$Type c;
    public boolean d;
    public final List<Sticker> e;
    public final List<String> f;
    public final Map<String, List<Integer>> g;
    public int h;
    public InterfaceC1437160nOR i;
    public final SparseArray<Boolean> j;
    public final SparseArray<Integer> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1434140nJZ f5777m;
    public final C1437130nOO n;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (((ArrayList) this.e).size() > 0) {
            return ((ArrayList) this.e).size() + 1;
        }
        return 0;
    }

    public final int LLLLIL(int i) {
        int i2 = -1;
        Integer num = this.k.get(i, -1);
        List<Sticker> subStickers = ((Sticker) ((ArrayList) this.e).get(i)).getSubStickers();
        if (subStickers != null) {
            Iterator<Sticker> it = subStickers.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Sticker next = it.next();
                List<String> list = LiveEffectContext.LJII;
                Iterator<T> it2 = C1435400nLb.LIZ(this.c).LIZ().getCurrentSticker(C1431860nFt.LJIIIIZZ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((Sticker) next2).getEffectId(), next.getEffectId())) {
                            if (next2 != null) {
                                i2 = i3;
                                break;
                            }
                        }
                    }
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (numValueOf != null && numValueOf.intValue() >= 0) {
                num = numValueOf;
            }
        }
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 0) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d3b18, view, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nOS
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.a, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new AbstractC1437200nOV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0nOW
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020c  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && !(holder instanceof C1437170nOS)) {
            int i2 = i - 1;
            if (i2 >= 0 && i2 < ((ArrayList) this.e).size()) {
                List<String> list = LiveEffectContext.LJII;
                if (C1435400nLb.LIZ(this.c).LIZ().LLLLLLLLL((Sticker) ((ArrayList) this.e).get(i2))) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ja__res_0x7f0a4000);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id._3ze_res_0x7f0ac25e)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        return;
                    }
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ja__res_0x7f0a4000);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id._3ze_res_0x7f0ac25e)) == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                return;
            }
            return;
        }
        onBindViewHolder(holder, i);
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
        C1433660nIn.LIZ(this, str, sticker, str2, f);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0nOO] */
    public LiveSmallItemBeautyTemplateAdapter(int i, int i2, LiveEffectContextFactoryDelegate$Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = i2;
        this.c = type;
        this.d = z;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new LinkedHashMap();
        this.j = new SparseArray<>();
        this.k = new SparseArray<>();
        this.l = LazyKt__LazyJVMKt.lazy((LiveSmallItemBeautyTemplateAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveSmallItemBeautyTemplateAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
        if (!this.d) {
            this.h = -1;
        }
        this.n = new InterfaceC1434390nJy() { // from class: X.0nOO
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Handler handler = (Handler) this.LIZ.l.getValue();
                final LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapter = this.LIZ;
                handler.post(new Runnable() { // from class: X.0nOX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveSmallItemBeautyTemplateAdapter.notifyDataSetChanged();
                    }
                });
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        String effectId;
        String effectId2;
        String effectId3;
        String effectId4;
        ArrayList arrayListEmptyList;
        if (Intrinsics.areEqual(str, C1431860nFt.LJIIIIZZ)) {
            Map<String, List<Integer>> map2 = this.g;
            String effectId5 = null;
            if (sticker != null) {
                effectId = sticker.getEffectId();
            } else {
                effectId = null;
            }
            if (map2.containsKey(effectId)) {
                Map<String, List<Integer>> map3 = this.g;
                if (sticker != null) {
                    effectId5 = sticker.getEffectId();
                }
                ?? r2 = (List) ((LinkedHashMap) map3).get(effectId5);
                arrayListEmptyList = r2;
                if (r2 == 0) {
                    arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                Iterable iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(this.f);
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableWithIndex) {
                    IndexedValue indexedValue = (IndexedValue) obj;
                    Object value = indexedValue.getValue();
                    if (sticker != null) {
                        effectId3 = sticker.getEffectId();
                    } else {
                        effectId3 = null;
                    }
                    if (!Intrinsics.areEqual(value, effectId3)) {
                        List<Sticker> subStickers = ((Sticker) ((ArrayList) this.e).get(indexedValue.getIndex())).getSubStickers();
                        if (subStickers != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subStickers, 10));
                            Iterator it = subStickers.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((Sticker) it.next()).getEffectId());
                            }
                            if (sticker != null) {
                                effectId4 = sticker.getEffectId();
                            } else {
                                effectId4 = null;
                            }
                            if (CollectionsKt___CollectionsKt.contains(arrayList2, effectId4)) {
                            }
                        }
                    }
                    arrayList.add(obj);
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf(((IndexedValue) it2.next()).getIndex()));
                }
                Map<String, List<Integer>> map4 = this.g;
                if (sticker == null || (effectId2 = sticker.getEffectId()) == null) {
                    effectId2 = "";
                }
                map4.put(effectId2, arrayList3);
                arrayListEmptyList = arrayList3;
            }
            Iterator it3 = arrayListEmptyList.iterator();
            while (it3.hasNext()) {
                int iIntValue = ((Number) it3.next()).intValue();
                if (iIntValue >= 0 && iIntValue < ((ArrayList) this.f).size()) {
                    notifyItemChanged(iIntValue + 1, "tagValueChangeListener");
                }
            }
            C1434140nJZ c1434140nJZ = this.f5777m;
            if (c1434140nJZ != null) {
                C1433660nIn.LIZ(c1434140nJZ, str, sticker, str2, f);
            }
        }
    }
}
