package com.bytedance.android.live.effect.avadjust.lens;

import X.AbstractC1437450nOu;
import X.C1435400nLb;
import X.C1437410nOq;
import X.C1437420nOr;
import X.C1484910odS;
import X.InterfaceC1434390nJy;
import X.InterfaceC1437460nOv;
import Y.ACListenerS42S0200000_30;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.lens.LiveLensAdapter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveLensAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final List<C1437410nOq> c;
    public int d;
    public InterfaceC1437460nOv e;
    public final SparseArray<Boolean> f;
    public final Lazy g;
    public final C1437420nOr h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.a, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AbstractC1437450nOu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nOt
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nOu
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                    }
                };
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nOr] */
    public LiveLensAdapter(int i, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = type;
        this.c = new ArrayList();
        this.d = -1;
        this.f = new SparseArray<>();
        this.g = LazyKt__LazyJVMKt.lazy((LiveLensAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.effect.avadjust.lens.LiveLensAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveLensAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.h = new InterfaceC1434390nJy() { // from class: X.0nOr
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Handler handler = (Handler) this.LIZ.g.getValue();
                final LiveLensAdapter liveLensAdapter = this.LIZ;
                handler.post(new Runnable() { // from class: X.0nOs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveLensAdapter.notifyDataSetChanged();
                    }
                });
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AbstractC1437450nOu) {
            AbstractC1437450nOu abstractC1437450nOu = (AbstractC1437450nOu) holder;
            C1437410nOq c1437410nOq = (C1437410nOq) ((ArrayList) this.c).get(i);
            if (this.d == i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.b3b).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(abstractC1437450nOu.itemView.getContext().getResources(), R.color.__res_0x7f061ef2));
            } else {
                this.f.put(i, Boolean.FALSE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.b3b).setVisibility(4);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
            }
            if (c1437410nOq.LJFF > 0.0f) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.l_l_res_0x7f0a5293).setVisibility(0);
                if (this.d == i) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.l_l_res_0x7f0a5293).setBackgroundResource(R.drawable.__res_0x7f086751);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.l_l_res_0x7f0a5293).setBackgroundResource(R.drawable.__res_0x7f086752);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.l_l_res_0x7f0a5293).setVisibility(8);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.tv_name)).setText(c1437410nOq.LIZLLL);
            int i2 = c1437410nOq.LIZ;
            if (i2 == 1) {
                C1484910odS c1484910odS = c1437410nOq.LIZJ;
                if (c1484910odS != null) {
                    ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.b1), new ImageModel(c1484910odS.LIZ(), c1484910odS.LIZIZ()));
                }
                Sticker sticker = c1437410nOq.LIZIZ;
                if (sticker != null) {
                    List<String> list = LiveEffectContext.LJII;
                    if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
                    } else {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(0);
                        C1435400nLb.LIZ(this.b).LIZIZ().LIZIZ().LJFF(sticker, true, null, false);
                    }
                }
            } else if (i2 == 0) {
                ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.b1)).setActualImageResource(R.drawable.__res_0x7f086745);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1437450nOu.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC1437450nOu.itemView, new ACListenerS42S0200000_30(abstractC1437450nOu, this, 8));
        }
    }
}
