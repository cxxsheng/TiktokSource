package com.bytedance.android.live.effect.beauty.smallitem;

import X.C1431860nFt;
import X.C1435400nLb;
import X.C1437140nOP;
import X.C1437190nOU;
import X.InterfaceC1434390nJy;
import X.InterfaceC676600QZb;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSmallItemBeautyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final int b;
    public final LiveEffectContextFactoryDelegate$Type c;
    public boolean d;
    public final boolean e;
    public final List<Sticker> f;
    public int g;
    public InterfaceC676600QZb h;
    public final SparseArray<Boolean> i;
    public final SparseArray<Integer> j;
    public final Lazy k;
    public final C1437140nOP l;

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
        Integer num = this.j.get(i, -1);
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
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d3b26, view, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Wob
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

    /* JADX WARN: Removed duplicated region for block: B:49:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f6  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nOP] */
    public LiveSmallItemBeautyAdapter(int i, int i2, LiveEffectContextFactoryDelegate$Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = i2;
        this.c = type;
        this.d = z;
        this.e = false;
        this.f = new ArrayList();
        this.i = new SparseArray<>();
        this.j = new SparseArray<>();
        this.k = LazyKt__LazyJVMKt.lazy((LiveSmallItemBeautyAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveSmallItemBeautyAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
        if (!this.d) {
            this.g = -1;
        }
        this.l = new InterfaceC1434390nJy() { // from class: X.0nOP
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Handler handler = (Handler) this.LIZ.k.getValue();
                final LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapter = this.LIZ;
                handler.post(new Runnable() { // from class: X.0nOY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveSmallItemBeautyAdapter.notifyDataSetChanged();
                    }
                });
            }
        };
    }
}
