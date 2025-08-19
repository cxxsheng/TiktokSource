package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0RWD, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RWD extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC696770REq {
    public List<Effect> a = new ArrayList();
    public IStickerMob b;
    public int c;
    public int d;
    public boolean e;
    public final InterfaceC708930Rke f;
    public final InterfaceC700130RRo g;
    public final InterfaceC1825220xUL<Effect> h;
    public final C1827240xXb i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Effect> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Pair<FrameLayout, EffectResourceStickerView> pairLIZJ;
        C1827240xXb c1827240xXb = this.i;
        if (c1827240xXb.LJJIL) {
            pairLIZJ = C1827260xXd.LIZIZ(c1827240xXb, viewGroup.getContext());
        } else {
            pairLIZJ = C1827250xXc.LIZJ(c1827240xXb, viewGroup.getContext());
        }
        final FrameLayout first = pairLIZJ.getFirst();
        final EffectResourceStickerView second = pairLIZJ.getSecond();
        final InterfaceC700130RRo interfaceC700130RRo = this.g;
        final InterfaceC708930Rke interfaceC708930Rke = this.f;
        final InterfaceC1825220xUL<Effect> interfaceC1825220xUL = this.h;
        final int i2 = this.c;
        C0RWV c0rwv = new C0RWV(first, second, interfaceC700130RRo, interfaceC708930Rke, interfaceC1825220xUL, i2) { // from class: X.0RWN
            public final InterfaceC708930Rke f;
            public final int g;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    l2(this, view);
                } else {
                    OperateMonitor.onClick(view, C0RWN.class.getName());
                    l2(this, view);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
            public final void bindDataActual(Effect effect, int i3) {
                String str;
                Effect data = effect;
                Intrinsics.checkNotNullParameter(data, "data");
                EffectResourceStickerView effectResourceStickerView = this.a;
                List<String> urlList = data.getIconUrl().getUrlList();
                if (urlList != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                C1369740ldh.LIZJ(effectResourceStickerView, str);
                this.f.isTagUpdated(data, new IIsTagNeedUpdatedListener() { // from class: X.0RWO
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedNotUpdate() {
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                    public final void onTagNeedUpdate() {
                    }
                });
                InterfaceC696770REq interfaceC696770REq = this.d;
                if (interfaceC696770REq != null && interfaceC696770REq.LLJLIL(getCategoryPosition(), i3, data)) {
                    TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0RWM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (this.a.itemView.getParent() != null) {
                                this.a.itemView.performClick();
                            }
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void l2(C0RWN c0rwn, View view) {
                c0rwn.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Effect data = c0rwn.getData();
                if (data != null) {
                    int adapterPosition = c0rwn.getAdapterPosition();
                    int i3 = -1;
                    if (-1 != adapterPosition) {
                        C319410CXg c319410CXg = (C319410CXg) c0rwn.b.stickerChanges().LJIILIIL().getValue();
                        if (c319410CXg != null) {
                            i3 = c319410CXg.LIZ;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putInt("order", adapterPosition + 1);
                        c0rwn.c.requestSelectSticker(new C709000Rkl<>(data, c0rwn.g, i3, false, true, true, bundle, null, null, null, 896));
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c0rwn.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.mul11.adpater.MultiStickerViewHolder", "com_ss_android_ugc_aweme_sticker_types_multi_adpater_MultiStickerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C0RWV, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
            public final /* bridge */ /* synthetic */ void bindStateActual(Effect effect, CommonDataState commonDataState, Integer num) {
                bindStateActual(effect, commonDataState, num);
            }

            @Override // X.C0RWV
            /* renamed from: h2 */
            public final void bindStateActual(Effect data, CommonDataState state, Integer num) throws Resources.NotFoundException {
                String effectId;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(state, "state");
                String effectId2 = data.getEffectId();
                Effect data2 = getData();
                if (data2 != null) {
                    effectId = data2.getEffectId();
                } else {
                    effectId = null;
                }
                if (!Intrinsics.areEqual(effectId2, effectId)) {
                    return;
                }
                k2(state, num);
                if (C701110RVi.LJI(this.b, data)) {
                    i2(true);
                } else {
                    i2(false);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(first, second, interfaceC700130RRo, interfaceC1825220xUL);
                Intrinsics.checkNotNullParameter(first, "itemView");
                Intrinsics.checkNotNullParameter(second, "stickerImageView");
                Intrinsics.checkNotNullParameter(interfaceC700130RRo, "stickerDataManager");
                Intrinsics.checkNotNullParameter(interfaceC708930Rke, "tagHandler");
                Intrinsics.checkNotNullParameter(interfaceC1825220xUL, "viewModel");
                this.f = interfaceC708930Rke;
                this.g = i2;
            }
        };
        c0rwv.d = this;
        return c0rwv;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Effect effect;
        if (i >= 0 && i < getItemCount()) {
            effect = this.a.get(i);
        } else {
            effect = null;
        }
        Pair<CommonDataState, Integer> pairUz0 = this.h.Uz0(effect, false);
        ((BaseStickerViewHolder) viewHolder).bind(effect, pairUz0.getFirst(), pairUz0.getSecond(), i, -1);
        if (this.i.LJJIL) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(44.0f);
            layoutParams.height = (int) UIUtils.dip2Px(44.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, layoutParams);
        }
    }

    @Override // X.InterfaceC696770REq
    public final boolean LLJLIL(int i, int i2, Effect effect) {
        int i3 = this.d;
        boolean z = false;
        if (i3 >= 0 && C0RQX.LJJIJIIJI(this.a.get(i3))) {
            boolean z2 = !C0RQX.LJJIJIIJI(this.a.get(i2));
            if (this.e || !z2) {
                return false;
            }
            this.e = true;
            return true;
        }
        if (this.d == i2) {
            z = true;
        }
        if (!this.e && z) {
            this.e = true;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
        if (objFirstOrNull instanceof Effect) {
            Pair<CommonDataState, Integer> pairUz0 = this.h.Uz0(objFirstOrNull, false);
            ((BaseStickerViewHolder) viewHolder).bindWithPayloads(objFirstOrNull, pairUz0.getFirst(), pairUz0.getSecond());
        } else {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }

    public C0RWD(InterfaceC700130RRo interfaceC700130RRo, InterfaceC708930Rke interfaceC708930Rke, C0RWE c0rwe, C1827240xXb c1827240xXb) {
        this.g = interfaceC700130RRo;
        this.h = c0rwe;
        this.f = interfaceC708930Rke;
        this.i = c1827240xXb;
    }
}
