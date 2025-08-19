package X;

import Y.ACListenerS9S0201000_16;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1436680nNf extends RecyclerView.Adapter<C1436720nNj> implements InterfaceC1433650nIm {
    public final Context a;
    public final LiveEffectContextFactoryDelegate$Type b;
    public final int c;
    public final C0QPQ d;
    public final String e;
    public final boolean f;
    public final List<Sticker> g;
    public final List<String> h;
    public boolean i;
    public int j;
    public final C1436730nNk k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.g).size();
    }

    public final Sticker LLLLIL() {
        int i = this.j;
        if (i >= 0 && i < getItemCount()) {
            return (Sticker) ((ArrayList) this.g).get(this.j);
        }
        return new Sticker();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), this.c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1436720nNj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1436720nNj holder, int i) {
        String resourceId;
        View view;
        List<String> tags;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Sticker sticker = (Sticker) ((ArrayList) this.g).get(i);
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.b).LIZ();
        String str = C1431860nFt.LIZ;
        Sticker sticker2 = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) iLiveEffectComposerManagerLIZ.getCurrentSticker(str));
        if (sticker2 == null || (resourceId = sticker2.getResourceId()) == null) {
            resourceId = "";
        }
        final boolean zAreEqual = Intrinsics.areEqual(resourceId, sticker.getResourceId());
        if (zAreEqual) {
            holder.a.setVisibility(0);
            holder.c.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ef2));
            if (this.f && (view3 = holder.g) != null) {
                view3.setSelected(true);
            }
            this.j = i;
        } else {
            holder.a.setVisibility(4);
            holder.c.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061eed));
            if (this.f && (view = holder.g) != null) {
                view.setSelected(false);
            }
        }
        if (sticker.getEffect() == null) {
            holder.d.setVisibility(4);
            holder.c.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11960b));
            holder.b.setImageResource(R.drawable.__res_0x7f086759);
            holder.e.setVisibility(4);
            holder.f.setVisibility(4);
            if (this.f && (view2 = holder.g) != null) {
                view2.setVisibility(4);
            }
        } else {
            C1484910odS icon = sticker.getIcon();
            if (icon != null) {
                if (this.f) {
                    LiveImageUtils.loadRoundImageWithRadius(holder.b, new ImageModel(icon.LIZ(), icon.LIZIZ()), C1621630sBy.LIZJ(8.0f));
                } else {
                    ImageUtil.LJIIL(holder.b, new ImageModel(icon.LIZ(), icon.LIZIZ()));
                }
            }
            holder.c.setText(sticker.getName());
            if (C1435400nLb.LIZ(this.b).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                holder.d.setVisibility(4);
            } else {
                holder.d.setVisibility(0);
                final LiveComposerFilterHelper liveComposerFilterHelperLJI = C1435400nLb.LIZ(this.b).LIZIZ().LJI();
                String page = this.e;
                liveComposerFilterHelperLJI.getClass();
                Intrinsics.checkNotNullParameter(page, "page");
                if (C1435400nLb.LIZ(liveComposerFilterHelperLJI.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                    Iterator it = ((ArrayList) liveComposerFilterHelperLJI.LIZLLL).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1434000nJL) it.next()).LIZIZ(sticker);
                    }
                } else {
                    C1435400nLb.LIZ(liveComposerFilterHelperLJI.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nJH
                        @Override // X.InterfaceC1435540nLp
                        public final void LLJJI(Sticker sticker3) {
                        }

                        @Override // X.InterfaceC1435540nLp
                        public final void LJZI(Sticker sticker3, String str2) {
                            if (StringUtils.equal(C1431860nFt.LIZ, str2)) {
                                if (sticker3 == null) {
                                    Iterator<InterfaceC1434000nJL> it2 = liveComposerFilterHelperLJI.LIZLLL.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().onError();
                                    }
                                } else {
                                    Iterator<InterfaceC1434000nJL> it3 = liveComposerFilterHelperLJI.LIZLLL.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().LIZIZ(sticker3);
                                    }
                                }
                            }
                        }

                        @Override // X.InterfaceC1435540nLp
                        public final void LJJLIIIJILLIZJL(String str2, Sticker sticker3, ExceptionResult exceptionResult) {
                            if (StringUtils.equal(C1431860nFt.LIZ, str2)) {
                                Iterator<InterfaceC1434000nJL> it2 = liveComposerFilterHelperLJI.LIZLLL.iterator();
                                while (it2.hasNext()) {
                                    it2.next().onError();
                                }
                            }
                        }
                    }, sticker, str);
                }
            }
            List<String> list2 = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(this.b).LIZIZ().LJIIL().LIZ() && (tags = sticker.getTags()) != null && tags.contains("outer_test")) {
                holder.f.setVisibility(0);
            } else {
                holder.f.setVisibility(4);
            }
            if (this.f) {
                if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL(sticker)) {
                    View view4 = holder.g;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                } else {
                    View view5 = holder.g;
                    if (view5 != null) {
                        view5.setVisibility(4);
                    }
                }
            } else {
                View view6 = holder.g;
                if (view6 != null) {
                    view6.setVisibility(4);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0201000_16(this, i, sticker, 1));
        LiveAccessibilityHelper.LIZLLL(holder.itemView, new AccessibilityDelegateCompat() { // from class: X.0nNz
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                info.setChecked(zAreEqual);
                info.setContentDescription(holder.c.getText());
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1436720nNj holder = (C1436720nNj) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (i < 0 || i >= ((ArrayList) this.g).size()) {
            return;
        }
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.b).LIZ().LLLLLLLLL((Sticker) ((ArrayList) this.g).get(i))) {
            View view = holder.g;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
            return;
        }
        View view2 = holder.g;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    @Override // X.InterfaceC1433670nIo
    public final void LLILLL(String str, Sticker sticker, String str2, float f) {
        C1433660nIn.LIZ(this, str, sticker, str2, f);
    }

    @Override // X.InterfaceC1433650nIm
    public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
        String effectId;
        if (Intrinsics.areEqual(str, C1431860nFt.LIZ)) {
            List<String> list = this.h;
            if (sticker != null) {
                effectId = sticker.getEffectId();
            } else {
                effectId = null;
            }
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) list, effectId);
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.h).size()) {
                notifyItemChanged(iIndexOf, "tagValueChangeListener");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nNk] */
    public C1436680nNf(Context context, LiveEffectContextFactoryDelegate$Type type, int i, C1436740nNl selectItemChangeListener, String page, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectItemChangeListener, "selectItemChangeListener");
        Intrinsics.checkNotNullParameter(page, "page");
        this.a = context;
        this.b = type;
        this.c = i;
        this.d = selectItemChangeListener;
        this.e = page;
        this.f = z;
        if (i == -1) {
            this.c = R.layout.__res_0x7f0d3b1c;
        }
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = true;
        this.k = new InterfaceC1434000nJL() { // from class: X.0nNk
            @Override // X.InterfaceC1434000nJL
            public final void onError() {
            }

            @Override // X.InterfaceC1434000nJL
            public final void LIZIZ(Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Iterator it = ((ArrayList) this.LIZ.g).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Sticker) it.next()).getResourceId(), sticker.getResourceId())) {
                        if (i2 >= 0 && i2 < this.LIZ.getItemCount()) {
                            this.LIZ.notifyItemChanged(i2);
                            return;
                        }
                        return;
                    }
                    i2++;
                }
            }
        };
    }
}
