package X;

import Y.ACListenerS42S0200000_30;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nJZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434140nJZ extends RecyclerView.Adapter<AbstractC1432160nGN> implements InterfaceC1433650nIm {
    public final int a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final boolean c;
    public final String d;
    public List<Sticker> e;
    public final List<String> f;
    public int g;
    public InterfaceC1431980nG5 h;
    public final C1434150nJa i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    public final void setData(List<Sticker> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.e = list;
        ((ArrayList) this.f).clear();
        List<String> list2 = this.f;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Sticker) it.next()).getEffectId());
        }
        ((ArrayList) list2).addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), this.a, view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AbstractC1432160nGN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nGO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0nGN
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        List<String> tags;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AbstractC1432160nGN holder = (AbstractC1432160nGN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1432170nGO) {
            AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(15);
            if (this.g == i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b3b).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f061ef2));
                if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setSelected(true);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b3b).setVisibility(4);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3ffffff"));
                if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
                }
            }
            C1484910odS icon = this.e.get(i).getIcon();
            if (icon != null) {
                if (this.c) {
                    LiveImageUtils.loadRoundImageWithRadius((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()), C1621630sBy.LIZJ(8.0f));
                } else {
                    ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()));
                }
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setText(this.e.get(i).getName());
            List<String> list = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(this.e.get(i))) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
                if (this.g != i) {
                    ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.b).LIZ();
                    String str = C1431860nFt.LJIIIIZZ;
                    Sticker sticker = this.e.get(i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.d);
                    sb.append("_onBindViewHolderReal");
                    iLiveEffectComposerManagerLIZ.removeCurrentSticker(str, sticker, StringBuilderCache.release(sb));
                }
            } else {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(0);
                C1434340nJt c1434340nJtLIZIZ = C1435400nLb.LIZ(this.b).LIZIZ().LIZIZ();
                Sticker sticker2 = this.e.get(i);
                if (this.g == i) {
                    z = true;
                } else {
                    z = false;
                }
                c1434340nJtLIZIZ.LJFF(sticker2, z, this.i, this.c);
            }
            if (this.c) {
                if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL(this.e.get(i))) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
                    }
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(4);
                }
            }
            aFLambdaS443S0000000_30.invoke(holder, this.e.get(i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0200000_30(holder, this, 9));
            if (C1435400nLb.LIZ(this.b).LIZIZ().LJIIL().LIZ() && (tags = this.e.get(i).getTags()) != null && tags.contains("outer_test")) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.l_1);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(4);
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dsz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(4);
                }
            }
            LiveAccessibilityHelper.LIZLLL(holder.itemView, new C1476305jS(holder));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nJa] */
    public C1434140nJZ(int i, LiveEffectContextFactoryDelegate$Type type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = i;
        this.b = type;
        this.c = z;
        this.d = "LiveSmallSubItemBeautyAdapter";
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.i = new InterfaceC1434390nJy() { // from class: X.0nJa
            @Override // X.InterfaceC1434390nJy
            public final void onError() {
            }

            @Override // X.InterfaceC1434390nJy
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                this.LIZ.notifyDataSetChanged();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        List<String> tags;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AbstractC1432160nGN holder = (AbstractC1432160nGN) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            if (holder instanceof C1432170nGO) {
                AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(15);
                if (this.g == i) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b3b).setVisibility(0);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f061ef2));
                    if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setSelected(true);
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b3b).setVisibility(4);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B3ffffff"));
                    if (this.c && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
                    }
                }
                C1484910odS icon = this.e.get(i).getIcon();
                if (icon != null) {
                    if (this.c) {
                        LiveImageUtils.loadRoundImageWithRadius((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()), C1621630sBy.LIZJ(8.0f));
                    } else {
                        ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.b1), new ImageModel(icon.LIZ(), icon.LIZIZ()));
                    }
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name)).setText(this.e.get(i).getName());
                List<String> list = LiveEffectContext.LJII;
                if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(this.e.get(i))) {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(8);
                    if (this.g != i) {
                        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.b).LIZ();
                        String str = C1431860nFt.LJIIIIZZ;
                        Sticker sticker = this.e.get(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.d);
                        sb.append("_onBindViewHolderReal");
                        iLiveEffectComposerManagerLIZ.removeCurrentSticker(str, sticker, StringBuilderCache.release(sb));
                    }
                } else {
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.kf__res_0x7f0a4712)).setVisibility(0);
                    C1434340nJt c1434340nJtLIZIZ = C1435400nLb.LIZ(this.b).LIZIZ().LIZIZ();
                    Sticker sticker2 = this.e.get(i);
                    if (this.g == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1434340nJtLIZIZ.LJFF(sticker2, z, this.i, this.c);
                }
                if (this.c) {
                    if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL(this.e.get(i))) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                        }
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
                        }
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(4);
                    }
                }
                aFLambdaS443S0000000_30.invoke(holder, this.e.get(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS42S0200000_30(holder, this, 9));
                if (C1435400nLb.LIZ(this.b).LIZIZ().LJIIL().LIZ() && (tags = this.e.get(i).getTags()) != null && tags.contains("outer_test")) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dsz);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.l_1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(4);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.dsz);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(4);
                    }
                }
                LiveAccessibilityHelper.LIZLLL(holder.itemView, new C1476305jS(holder));
                return;
            }
            return;
        }
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL(this.e.get(i))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._3ze_res_0x7f0ac25e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(4);
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
        C1433660nIn.LIZ(this, str, sticker, str2, f);
    }

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        String effectId;
        if (Intrinsics.areEqual(str, C1431860nFt.LJIIIIZZ)) {
            List<String> list = this.f;
            if (sticker != null) {
                effectId = sticker.getEffectId();
            } else {
                effectId = null;
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, effectId);
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.f).size()) {
                notifyItemChanged(iIndexOf, "tagValueChangeListener");
            }
        }
    }
}
