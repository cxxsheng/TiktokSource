package X;

import Y.ACListenerS53S0100000_16;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RTL extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final AppCompatActivity a;
    public final InterfaceC681450QhQ b;
    public final String c;
    public final InterfaceC700130RRo d;
    public final InterfaceC681430QhO e;
    public final C0RTP f;
    public final C1827240xXb g;
    public final int h;
    public final int i;
    public List<? extends StickerWrapper> j;
    public int k;
    public final C0RTM l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size = this.j.size();
        int i = this.h;
        if (size < i) {
            return this.j.size() + 1;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.j.size() >= this.h || i != this.j.size()) {
            return 0;
        }
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLIL(int i) {
        if (i < 0) {
            return;
        }
        notifyItemChanged(this.k);
        this.k = i;
        notifyItemChanged(i);
        C0RTP c0rtp = this.f;
        if (c0rtp != null) {
            c0rtp.LJJIJIL(this.j.get(this.k));
        }
        Effect effect = (Effect) this.d.stickerChanges().LJIJJ().getValue();
        if (effect != null) {
            this.b.LIZIZ(effect);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            C1827240xXb c1827240xXb = this.g;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair<FrameLayout, EffectResourceStickerView> pairLIZJ = C1827250xXc.LIZJ(c1827240xXb, context);
            return new C0RTO(pairLIZJ.getFirst(), pairLIZJ.getSecond(), this.l);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02ae, parent, false);
        AppCompatActivity appCompatActivity = this.a;
        String str = this.c;
        InterfaceC700130RRo interfaceC700130RRo = this.d;
        InterfaceC681450QhQ interfaceC681450QhQ = this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C681440QhP(appCompatActivity, str, interfaceC700130RRo, interfaceC681450QhQ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        boolean z;
        String str;
        UrlModel iconUrl;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i) == 0) {
            C0RTO c0rto = (C0RTO) holder;
            StickerWrapper stickerWrapper = this.j.get(i);
            if (i == this.k) {
                z = true;
            } else {
                z = false;
            }
            c0rto.getClass();
            Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
            c0rto.a.setCustomSelected(z);
            int i2 = stickerWrapper.c;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        c0rto.a.LJIJ(false);
                        c0rto.a.setShowDownloadIcon(true);
                        c0rto.a.LJJ();
                    }
                } else {
                    c0rto.a.setShowDownloadIcon(false);
                    c0rto.a.LJIJJLI();
                    c0rto.a.LJIJ(true);
                }
            } else {
                c0rto.a.LJIJ(false);
                c0rto.a.setShowDownloadIcon(false);
                c0rto.a.LJIJJLI();
            }
            EffectResourceStickerView effectResourceStickerView = c0rto.a;
            Effect effect = stickerWrapper.a;
            if (effect != null && (iconUrl = effect.getIconUrl()) != null && (urlList = iconUrl.getUrlList()) != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            C1369740ldh.LIZJ(effectResourceStickerView, str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0rto.itemView, new ACListenerS7S0101000_2(i, c0rto, 66));
            return;
        }
        C681440QhP c681440QhP = (C681440QhP) holder;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c681440QhP.d, new ACListenerS53S0100000_16(c681440QhP, 161));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0RTM] */
    public C0RTL(AppCompatActivity activity, InterfaceC681450QhQ mobHelper, String panel, InterfaceC700130RRo stickerDataManager, InterfaceC681430QhO interfaceC681430QhO, C0RTP c0rtp, C1827240xXb configure, final Function0<Gson> gsonSupplier) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(gsonSupplier, "gsonSupplier");
        this.a = activity;
        this.b = mobHelper;
        this.c = panel;
        this.d = stickerDataManager;
        this.e = interfaceC681430QhO;
        this.f = c0rtp;
        this.g = configure;
        this.h = 3;
        this.i = 1;
        this.j = new ArrayList();
        this.l = new InterfaceC1301804wP() { // from class: X.0RTM
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v12, types: [X.0RTN] */
            @Override // X.InterfaceC1301804wP
            public final void onItemClick(final int i) {
                C0RTL c0rtl = this.LIZ;
                if (c0rtl.k == i) {
                    return;
                }
                StickerWrapper stickerWrapper = c0rtl.j.get(i);
                if (stickerWrapper.c == 2) {
                    return;
                }
                ResourceListModel resourceListModel = (ResourceListModel) GsonProtectorUtils.fromJson(gsonSupplier.invoke(), stickerWrapper.a.getResourceId(), ResourceListModel.class);
                if (stickerWrapper.c == 3 && resourceListModel != null) {
                    final C0RTL c0rtl2 = this.LIZ;
                    c0rtl2.j.get(i).c = 2;
                    c0rtl2.notifyItemChanged(i);
                    C0RTP c0rtp2 = c0rtl2.f;
                    if (c0rtp2 != 0) {
                        c0rtp2.LJJI(c0rtl2.j.get(i), resourceListModel, i, new InterfaceC700550RTe() { // from class: X.0RTN
                            @Override // X.InterfaceC700550RTe
                            public final void LIZIZ() {
                                c0rtl2.j.get(i).c = 3;
                                c0rtl2.notifyItemChanged(i);
                            }

                            @Override // X.InterfaceC700550RTe
                            public final void LIZ(String id, StickerWrapper stickerWrapper2, boolean z) {
                                Effect effect;
                                Intrinsics.checkNotNullParameter(id, "id");
                                c0rtl2.j.get(i).c = 1;
                                StickerWrapper stickerWrapper3 = c0rtl2.j.get(i);
                                if (stickerWrapper2 != null) {
                                    effect = stickerWrapper2.a;
                                } else {
                                    effect = null;
                                }
                                stickerWrapper3.a = effect;
                                if (z) {
                                    c0rtl2.LLLLIL(i);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                this.LIZ.LLLLIL(i);
            }
        };
    }
}
