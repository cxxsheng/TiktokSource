package com.bytedance.android.live.effect.avadjust;

import X.AbstractC1436640nNb;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1436600nNX;
import X.C1484910odS;
import X.InterfaceC1434390nJy;
import X.InterfaceC1436650nNc;
import Y.ACListenerS30S0300000_30;
import android.os.Handler;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustAdapter;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveColorAdjustAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final List<Sticker> c;
    public int d;
    public InterfaceC1436650nNc e;
    public final SparseArray<Boolean> f;
    public final Lazy g;
    public final C1436600nNX h;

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
        return new AbstractC1436640nNb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nNa
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nNb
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0nNX] */
    public LiveColorAdjustAdapter(int i, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = type;
        this.c = new ArrayList();
        this.f = new SparseArray<>();
        this.g = LazyKt__LazyJVMKt.lazy((LiveColorAdjustAdapter$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.effect.avadjust.LiveColorAdjustAdapter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveColorAdjustAdapter$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.h = new InterfaceC1434390nJy() { // from class: X.0nNX
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Handler handler = (Handler) this.LIZ.g.getValue();
                final LiveColorAdjustAdapter liveColorAdjustAdapter = this.LIZ;
                handler.post(new Runnable() { // from class: X.0nNZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveColorAdjustAdapter.notifyDataSetChanged();
                    }
                });
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        List<String> tags;
        Integer numValueOf;
        String strLJFF;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AbstractC1436640nNb) {
            final AbstractC1436640nNb abstractC1436640nNb = (AbstractC1436640nNb) holder;
            AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(11);
            AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(179);
            if (this.d == i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.b3b).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(abstractC1436640nNb.itemView.getContext().getResources(), R.color.__res_0x7f061ef2));
            } else {
                this.f.put(i, Boolean.FALSE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.b3b).setVisibility(4);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
            }
            Sticker sticker = (Sticker) ((ArrayList) this.c).get(i);
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.b).LIZ();
            String effectId = sticker.getEffectId();
            String str = "";
            if (effectId == null) {
                effectId = "";
            }
            C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
            if (smallItemConfig != null && (strLJFF = smallItemConfig.LJFF()) != null) {
                str = strLJFF;
            }
            Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(effectId, str);
            if (fLLLZLL == null) {
                C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
                if (smallItemConfig2 != null) {
                    numValueOf = Integer.valueOf(smallItemConfig2.LIZ());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                fLLLZLL = Float.valueOf(C1434810nKe.LIZJ(numValueOf.intValue(), sticker));
            }
            if (!Intrinsics.areEqual(fLLLZLL, 0.0f)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.l_l_res_0x7f0a5293).setVisibility(0);
                if (this.d == i) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.l_l_res_0x7f0a5293).setBackgroundResource(R.drawable.__res_0x7f086751);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.l_l_res_0x7f0a5293).setBackgroundResource(R.drawable.__res_0x7f086752);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.l_l_res_0x7f0a5293).setVisibility(8);
            }
            C1484910odS icon = sticker.getIcon();
            if (icon != null) {
                ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()));
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.tv_name)).setText(sticker.getName());
            if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(0);
                C1435400nLb.LIZ(this.b).LIZIZ().LIZIZ().LJFF(sticker, true, null, false);
            }
            aFLambdaS443S0000000_30.invoke(abstractC1436640nNb, sticker);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC1436640nNb.itemView, new ACListenerS30S0300000_30(abstractC1436640nNb, this, aFLambdaS388S0000000_30, 3));
            if (C1435400nLb.LIZ(this.b).LIZIZ().LJIIL().LIZ() && (tags = ((Sticker) ((ArrayList) this.c).get(i)).getTags()) != null && tags.contains("outer_test")) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.l_1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
                }
            }
            LiveAccessibilityHelper.LIZLLL(abstractC1436640nNb.itemView, new AccessibilityDelegateCompat() { // from class: X.0nNv
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    CharSequence text;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    boolean z = true;
                    info.setCheckable(true);
                    if (this.a.d != i) {
                        z = false;
                    }
                    info.setChecked(z);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC1436640nNb.itemView, R.id.tv_name);
                    if (textView != null) {
                        text = textView.getText();
                    } else {
                        text = null;
                    }
                    info.setContentDescription(text);
                }
            });
        }
    }
}
