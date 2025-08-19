package X;

import X.C0RWP;
import X.C1824920xTr;
import X.C1825020xU1;
import X.C1826850xWy;
import X.C1827240xXb;
import X.C1827250xXc;
import X.C699860RQn;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.effect.impl.XrStickerFilterByLabelsSetting;
import com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$remoteMode$1;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sticker.panel.defaultpanel.viewholder.EffectLockStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824920xTr extends CategoryStickerAdapter {
    public Function0<Boolean> o;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter
    public final C1827240xXb LLLLLLLLL() {
        C1827240xXb c1827240xXb = this.i.LJII;
        c1827240xXb.LJIIZILJ = true;
        c1827240xXb.LJIJ = true;
        return c1827240xXb;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        registry.LIZ(new Function1<Integer, Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                num.intValue();
                return this.this$0.o.invoke();
            }
        }, new Function1<ViewGroup, BaseStickerViewHolder<Effect>>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ BaseStickerViewHolder<Effect> invoke(ViewGroup viewGroup) {
                ViewGroup parent = viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1827240xXb c1827240xXbLLLLLLLLL = this.this$0.LLLLLLLLL();
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<FrameLayout, EffectResourceStickerView> pairLIZLLL = C1827250xXc.LIZLLL(c1827240xXbLLLLLLLLL, context, this.this$0.LLLLLLLLL().LJJIJLIJ);
                FrameLayout first = pairLIZLLL.getFirst();
                EffectResourceStickerView second = pairLIZLLL.getSecond();
                C1824920xTr c1824920xTr = this.this$0;
                return new C1825020xU1(first, second, c1824920xTr.g, c1824920xTr.getListViewModel());
            }
        });
        registry.LIZ(new Function1<Integer, Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return Boolean.valueOf(C699860RQn.LJIIJJI(this.this$0.getItem(num.intValue())));
            }
        }, new Function1<ViewGroup, BaseStickerViewHolder<Effect>>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ BaseStickerViewHolder<Effect> invoke(ViewGroup viewGroup) {
                ViewGroup parent = viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1827240xXb c1827240xXbLLLLLLLLL = this.this$0.LLLLLLLLL();
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<FrameLayout, EffectResourceStickerView> pairLIZLLL = C1827250xXc.LIZLLL(c1827240xXbLLLLLLLLL, context, this.this$0.LLLLLLLLL().LJJIJLIJ);
                FrameLayout first = pairLIZLLL.getFirst();
                EffectResourceStickerView second = pairLIZLLL.getSecond();
                C1824920xTr c1824920xTr = this.this$0;
                return new C0RWP(first, second, c1824920xTr.g, c1824920xTr.h, c1824920xTr.getListViewModel());
            }
        });
        registry.LIZ(new Function1<Integer, Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                this.this$0.getItem(num.intValue());
                this.this$0.getClass();
                return false;
            }
        }, new Function1<ViewGroup, BaseStickerViewHolder<Effect>>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ BaseStickerViewHolder<Effect> invoke(ViewGroup viewGroup) throws Throwable {
                ViewGroup parent = viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1df5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                this.this$0.getClass();
                C1824920xTr c1824920xTr = this.this$0;
                EffectLockStickerViewHolder effectLockStickerViewHolder = new EffectLockStickerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1824920xTr.g, c1824920xTr.h, c1824920xTr.getListViewModel());
                effectLockStickerViewHolder.d = this.this$0.j;
                return effectLockStickerViewHolder;
            }
        });
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new Function1<ViewGroup, BaseStickerViewHolder<Effect>>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$registerFactories$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ BaseStickerViewHolder<Effect> invoke(ViewGroup viewGroup) {
                ViewGroup parent = viewGroup;
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1827240xXb c1827240xXbLLLLLLLLL = this.this$0.LLLLLLLLL();
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<FrameLayout, EffectResourceStickerView> pairLIZLLL = C1827250xXc.LIZLLL(c1827240xXbLLLLLLLLL, context, this.this$0.LLLLLLLLL().LJJIJLIJ);
                FrameLayout first = pairLIZLLL.getFirst();
                EffectResourceStickerView second = pairLIZLLL.getSecond();
                C1824920xTr c1824920xTr = this.this$0;
                C1826850xWy c1826850xWy = new C1826850xWy(first, second, c1824920xTr.g, c1824920xTr.h, c1824920xTr.getListViewModel()) { // from class: X.0xU0
                    public boolean g;

                    static {
                        new Object() { // from class: X.0xKI
                        };
                    }

                    @Override // X.C1826850xWy, android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            p2(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1825010xU0.class.getName());
                            p2(this, view);
                        }
                    }

                    @Override // X.C1826850xWy, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
                    public final /* bridge */ /* synthetic */ void bindDataActual(Effect effect, int i) {
                        bindDataActual(i, effect);
                    }

                    @Override // X.C1826850xWy
                    /* renamed from: m2 */
                    public final void bindDataActual(int i, Effect data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        super.bindDataActual(i, data);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[xr_sticker_view] XrSelfStickerViewHolder # bindDataActual, name=");
                        sb.append(data.getName());
                        sb.append(", position=");
                        sb.append(i);
                        sb.append(", state=");
                        sb.append(getState());
                        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb));
                    }

                    public static void p2(C1825010xU0 c1825010xU0, View view) {
                        String labels;
                        c1825010xU0.getClass();
                        Intrinsics.checkNotNullParameter(view, "view");
                        C1825030xU2 c1825030xU2 = XrStickerFilterByLabelsSetting.LIZ;
                        Effect data = c1825010xU0.getData();
                        if (data != null) {
                            labels = data.getLabels();
                        } else {
                            labels = null;
                        }
                        if (XrStickerFilterByLabelsSetting.LIZJ(labels)) {
                            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb7e, ToastType.TYPE_SHOW_GLOBAL, null, 9);
                        } else {
                            super.onClick(view);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1825010xU0.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.pa.v.XrSelfStickerViewHolder", "com_bytedance_android_xr_business_effect_panel_view_XrSelfStickerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
                        float f;
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(state, "state");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[xr_sticker_view] XrSelfStickerViewHolder # bindStateActual, name=");
                        sb.append(data.getName());
                        sb.append(", progress=");
                        sb.append(num);
                        sb.append(", state=");
                        sb.append(state);
                        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb));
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
                        TextView textView = this.a.getTextView();
                        if (C701110RVi.LJII(this.b, data) && !C699860RQn.LJIIJJI(data)) {
                            i2(true);
                            this.g = true;
                            if (textView instanceof MarqueeTextView) {
                                ((MarqueeTextView) textView).setMarqueeEnable(true);
                            }
                        } else {
                            i2(false);
                            this.g = false;
                            if (textView instanceof MarqueeTextView) {
                                ((MarqueeTextView) textView).setMarqueeEnable(false);
                            }
                        }
                        if (XrStickerFilterByLabelsSetting.LIZ()) {
                            boolean zLIZJ = XrStickerFilterByLabelsSetting.LIZJ(data.getLabels());
                            View view = this.itemView;
                            if (zLIZJ) {
                                f = 0.5f;
                            } else {
                                f = 1.0f;
                            }
                            view.setAlpha(f);
                            BaseStickerViewHolder.enableItemTouchScale$default(this, !zLIZJ, 0.0f, 2, null);
                        }
                        boolean z = this.g;
                        String name = data.getName();
                        StringBuilder sb2 = new StringBuilder();
                        Context context2 = this.itemView.getContext();
                        if (z) {
                            sb2.append(context2.getResources().getString(R.string.__res_0x7f11b9e6));
                        } else {
                            sb2.append(context2.getResources().getString(R.string.__res_0x7f11b9e5));
                        }
                        sb2.append(name);
                        sb2.append(context2.getResources().getString(R.string.__res_0x7f11b9ea));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[xr_sticker_view] XrSelfStickerViewHolder # updateAccessibilityContent, description=");
                        sb3.append((Object) sb2);
                        C1814570xDA.LIZJ("XQ_ACCESSIBILITY", StringBuilderCache.release(sb3));
                        this.itemView.setContentDescription(sb2.toString());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(first, second, stickerDataManager, tagHandler, viewModel);
                        Intrinsics.checkNotNullParameter(first, "itemView");
                        Intrinsics.checkNotNullParameter(second, "stickerImageView");
                        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    }
                };
                c1826850xWy.d = this.this$0.j;
                return c1826850xWy;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1824920xTr(InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL listViewModel, C1825290xUS listViewConfigure, C1813160xAt c1813160xAt) {
        super(stickerDataManager, tagHandler, listViewModel, listViewConfigure, c1813160xAt, new C1825260xUP(null, null, false, 255), null, UserPublishActiveness.INVALID_VALUE);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        this.o = (XRStickerAdapter$remoteMode$1) new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XRStickerAdapter$remoteMode$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.FALSE;
            }
        };
    }
}
