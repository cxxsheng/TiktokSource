package X;

import Y.ACListenerS18S0201000_30;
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
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435160nLD extends RecyclerView.Adapter<C1435200nLH> implements InterfaceC1433650nIm {
    public final int a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final boolean c;
    public final List<Sticker> d;
    public final List<String> e;
    public int f;
    public C0QPQ g;
    public final TransmitHandler h;
    public final C1435170nLE i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.a, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nLH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1435200nLH viewHolder, final int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<String> tags;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (this.f == i) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b3b).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewHolder.itemView.getContext().getResources(), R.color.__res_0x7f061ef2));
            if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setSelected(true);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b3b).setVisibility(4);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3FFFFFF"));
            if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
            }
        }
        if (i == 0) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.tv_name)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11960b));
            ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b1)).setImageResource(R.drawable.__res_0x7f086759);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.l_1).setVisibility(8);
            if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
            }
        } else {
            Sticker sticker = (Sticker) ((ArrayList) this.d).get(i - 1);
            C1484910odS icon = sticker.getIcon();
            if (icon != null) {
                if (this.c) {
                    LiveImageUtils.loadRoundImageWithRadius((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()), C1621630sBy.LIZJ(8.0f));
                } else {
                    ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()));
                }
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.tv_name)).setText(sticker.getName());
            List<String> list = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(0);
                C1435400nLb.LIZ(this.b).LIZIZ().LJIIJJI().LJIIJJI(sticker);
            }
            Effect effect = sticker.getEffect();
            if (effect != null) {
                C1435400nLb.LIZ(this.b).LIZIZ().LJIIJJI().LJIIJ(effect, new IIsTagNeedUpdatedListener() { // from class: X.0nLF
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedUpdate() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.l_1).setVisibility(0);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedNotUpdate() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.l_1).setVisibility(8);
                    }
                });
            }
            if (C1435400nLb.LIZ(this.b).LIZIZ().LJIIL().LIZ() && (tags = sticker.getTags()) != null && tags.contains("outer_test")) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(4);
                }
            }
            if (this.c) {
                if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL(sticker)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(4);
                    }
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id._3ze_res_0x7f0ac25e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(4);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS18S0201000_30(i, viewHolder, this, 0));
        LiveAccessibilityHelper.LIZLLL(viewHolder.itemView, new AccessibilityDelegateCompat() { // from class: X.0nNx
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                boolean z = true;
                info.setCheckable(true);
                if (this.f != i) {
                    z = false;
                }
                info.setChecked(z);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.itemView, R.id.tv_name);
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                info.setContentDescription(text);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nLE] */
    public C1435160nLD(int i, LiveEffectContextFactoryDelegate$Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = type;
        this.c = z;
        this.d = new ArrayList();
        this.e = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveMakeupsBeautyAdapter_<init>_mHandler");
        this.h = transmitHandler;
        this.i = new InterfaceC1434000nJL() { // from class: X.0nLE
            @Override // X.InterfaceC1434000nJL
            public final void onError() {
            }

            @Override // X.InterfaceC1434000nJL
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                final C1435160nLD c1435160nLD = this.LIZ;
                c1435160nLD.h.post(new Runnable() { // from class: X.0nLG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1435160nLD.notifyDataSetChanged();
                    }
                });
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1435200nLH holder = (C1435200nLH) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (i <= 0 || i > ((ArrayList) this.d).size()) {
            return;
        }
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL((Sticker) ((ArrayList) this.d).get(i - 1))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
        C1433660nIn.LIZ(this, str, sticker, str2, f);
    }

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        String effectId;
        if (Intrinsics.areEqual(str, C1431860nFt.LJIIJ)) {
            List<String> list = this.e;
            if (sticker != null) {
                effectId = sticker.getEffectId();
            } else {
                effectId = null;
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, effectId);
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.e).size()) {
                notifyItemChanged(iIndexOf + 1, "tagValueChangeListener");
            }
        }
    }
}
