package com.bytedance.android.live.effect.beauty.body;

import X.C1431860nFt;
import X.C1433660nIn;
import X.C1435400nLb;
import X.C1436000nMZ;
import X.C1437190nOU;
import X.C838760WoZ;
import X.InterfaceC1433650nIm;
import X.InterfaceC1434390nJy;
import X.InterfaceC1436020nMb;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBodyBeautyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC1433650nIm {
    public final int a;
    public final int b;
    public final LiveEffectContextFactoryDelegate$Type c;
    public boolean d;
    public final boolean e;
    public final List<Sticker> f;
    public final List<String> g;
    public int h;
    public InterfaceC1436020nMb i;
    public final SparseArray<Boolean> j;
    public final SparseArray<Integer> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C1436000nMZ f5766m;

    public final boolean LLLLJI() {
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = this.c;
        if (liveEffectContextFactoryDelegate$Type != LiveEffectContextFactoryDelegate$Type.DEFAULT && liveEffectContextFactoryDelegate$Type != LiveEffectContextFactoryDelegate$Type.LINK) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!LLLLJI()) {
            return ((ArrayList) this.f).size();
        }
        if (((ArrayList) this.f).size() > 0) {
            return ((ArrayList) this.f).size() + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLJI() && i == 0) {
            return 1;
        }
        return 0;
    }

    public final int LLLLIL(int i) {
        int i2 = -1;
        Integer num = this.k.get(i, -1);
        List<Sticker> subStickers = ((Sticker) ((ArrayList) this.f).get(i)).getSubStickers();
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
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 1) {
            if (this.e) {
                i2 = R.layout.__res_0x7f0d3b18;
            } else {
                i2 = R.layout.__res_0x7f0d3b26;
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), i2, view, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0WoZ
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.a, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1437190nOU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f0  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && !(holder instanceof C838760WoZ)) {
            if (LLLLJI()) {
                i--;
            }
            if (i >= 0 && i < ((ArrayList) this.f).size()) {
                List<String> list = LiveEffectContext.LJII;
                if (C1435400nLb.LIZ(this.c).LIZ().LLLLLLLLL((Sticker) ((ArrayList) this.f).get(i))) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        return;
                    }
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                    return;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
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

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        String effectId;
        if (Intrinsics.areEqual(str, "livebody")) {
            List<String> list = this.g;
            if (sticker != null) {
                effectId = sticker.getEffectId();
            } else {
                effectId = null;
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, effectId);
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.g).size()) {
                notifyItemChanged(iIndexOf + 1, "tagValueChangeListener");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nMZ] */
    public LiveBodyBeautyAdapter(int i, int i2, LiveEffectContextFactoryDelegate$Type type, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = i2;
        this.c = type;
        this.d = z;
        this.e = z2;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.j = new SparseArray<>();
        this.k = new SparseArray<>();
        this.l = LazyKt__LazyJVMKt.lazy((LiveBodyBeautyAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveBodyBeautyAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
        if (!this.d) {
            this.h = -1;
        }
        this.f5766m = new InterfaceC1434390nJy() { // from class: X.0nMZ
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Handler handler = (Handler) this.LIZ.l.getValue();
                final LiveBodyBeautyAdapter liveBodyBeautyAdapter = this.LIZ;
                handler.post(new Runnable() { // from class: X.0nMa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveBodyBeautyAdapter.notifyDataSetChanged();
                    }
                });
            }
        };
    }
}
