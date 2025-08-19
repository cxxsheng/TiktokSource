package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.helper.DynamicStickerIconHelper;
import com.ss.android.ugc.aweme.sticker.panel.StickerIconOptiConfig;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826840xWx extends C1826850xWy {
    public final C1827240xXb g;

    @Override // X.C1826850xWy, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            r2(this, view);
        } else {
            OperateMonitor.onClick(view, C1826840xWx.class.getName());
            r2(this, view);
        }
    }

    public final void p2(Effect effect) {
        String str;
        boolean z;
        StickerIconOptiConfig stickerIconOptiConfig;
        StickerIconOptiConfig stickerIconOptiConfig2;
        StickerIconOptiConfig stickerIconOptiConfig3;
        if (!this.g.LJJJJIZL.LIZLLL() && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList())) != null) {
            C1827240xXb c1827240xXb = this.f;
            if (c1827240xXb != null && (stickerIconOptiConfig3 = c1827240xXb.LJJJJIZL) != null && stickerIconOptiConfig3.getEnable()) {
                z = true;
            } else {
                z = false;
            }
            AbstractC1390720mBX abstractC1390720mBXInvoke = null;
            if (z) {
                AVFresco.FrescoConfig frescoConfig = new AVFresco.FrescoConfig(this.a.getImageView());
                frescoConfig.url(str);
                if (this.b.getEffectIconClickTime() != -1 || this.b.LJIILL() != -1) {
                    StickerIconLoadListener.LIZ.getClass();
                    frescoConfig.requestListener(new C779970Ubw());
                    frescoConfig.controllerListener(new C1826750xWo(this.b, getLoadIconCallback()));
                }
                C1827240xXb c1827240xXb2 = this.f;
                if (c1827240xXb2 != null && (stickerIconOptiConfig2 = c1827240xXb2.LJJJJIZL) != null && stickerIconOptiConfig2.LIZIZ()) {
                    frescoConfig.config(Bitmap.Config.RGB_565);
                }
                C1827240xXb c1827240xXb3 = this.f;
                if (c1827240xXb3 != null && (stickerIconOptiConfig = c1827240xXb3.LJJJJIZL) != null && stickerIconOptiConfig.LIZ()) {
                    frescoConfig.autoPlay(true);
                }
                AVFresco aVFresco = AVFresco.INSTANCE;
                Function0<AbstractC1390720mBX> function0 = this.g.LJJJJJL;
                if (function0 != null) {
                    abstractC1390720mBXInvoke = function0.invoke();
                }
                aVFresco.getClass();
                AVFresco.LIZ(frescoConfig, abstractC1390720mBXInvoke);
                return;
            }
            if (this.b.getEffectIconClickTime() == -1 && this.b.LJIILL() == -1) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                Function0<AbstractC1390720mBX> function02 = this.g.LJJJJJL;
                if (function02 != null) {
                    abstractC1390720mBXInvoke = function02.invoke();
                }
                C1369740ldh.LJ(effectResourceStickerView, str, abstractC1390720mBXInvoke);
                return;
            }
            EffectResourceStickerView effectResourceStickerView2 = this.a;
            StickerIconLoadListener.LIZ.getClass();
            C779970Ubw c779970Ubw = new C779970Ubw();
            C1826750xWo c1826750xWo = new C1826750xWo(this.b, getLoadIconCallback());
            Function0<AbstractC1390720mBX> function03 = this.g.LJJJJJL;
            if (function03 != null) {
                abstractC1390720mBXInvoke = function03.invoke();
            }
            C1369740ldh.LIZLLL(effectResourceStickerView2, str, c779970Ubw, c1826750xWo, abstractC1390720mBXInvoke);
        }
    }

    public final void q2(boolean z) {
        int adapterPosition;
        String name;
        Effect data = getData();
        if (data == null || -1 == (adapterPosition = getAdapterPosition())) {
            return;
        }
        Map<String, List<Integer>> subTitleIndexList = this.b.getSubTitleIndexList();
        EffectCategoryModel currentCategoryModel = this.b.getCurrentCategoryModel();
        Integer num = null;
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        List<Integer> list = subTitleIndexList.get(name);
        int iIntValue = 0;
        if (list != null) {
            ListIterator<Integer> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Integer numPrevious = listIterator.previous();
                if (adapterPosition > numPrevious.intValue()) {
                    num = numPrevious;
                    break;
                }
            }
            Integer num2 = num;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
        }
        int i = adapterPosition - iIntValue;
        if (!z && !Intrinsics.areEqual(this.b.getCurrentEffect(), data)) {
            DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
            if (dynamicStickerIconHelper.judgeEffectShowingDynamicIcon(1, hashCode(), data.getId())) {
                dynamicStickerIconHelper.removeShowDynamicIconEffectId(1, hashCode(), data.getId());
                p2(data);
            }
        }
        this.c.requestSelectSticker(o2(i, data));
    }

    public static void r2(C1826840xWx c1826840xWx, View view) {
        c1826840xWx.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c1826840xWx.q2(false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1826840xWx.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.defaultpanel.vie.EffectDynamicIconStickerViewHolder", "com_ss_android_ugc_aweme_sticker_panel_defaultpanel_viewholder_EffectDynamicIconStickerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0RWV, com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final /* bridge */ /* synthetic */ void bindStateActual(Effect effect, CommonDataState commonDataState, Integer num) {
        bindStateActual(effect, commonDataState, num);
    }

    @Override // X.C1826850xWy
    public final void l2(int i, int i2, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC696770REq interfaceC696770REq = this.d;
        if (interfaceC696770REq != null && interfaceC696770REq.LLJLIL(i, i2, effect)) {
            if (C0RQX.LJJIIJZLJL(effect) && i2 == 1) {
                this.b.LJIIZILJ();
                if (this.b.LJIIJ() || this.b.LJII()) {
                    return;
                }
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0xVW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.itemView.getParent() != null) {
                        this.a.q2(true);
                    }
                }
            });
        }
    }

    @Override // X.C0RWV
    /* renamed from: h2 */
    public final void bindStateActual(Effect data, CommonDataState state, Integer num) {
        AbstractC1390720mBX abstractC1390720mBXInvoke;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        super.bindStateActual(data, state, num);
        DynamicStickerIconHelper dynamicStickerIconHelper = DynamicStickerIconHelper.LIZ;
        String url = dynamicStickerIconHelper.getDynamicIcon(data, this.g.LJJIJIL);
        if (url != null && url.length() != 0) {
            if (!dynamicStickerIconHelper.judgeEffectShowingDynamicIcon(1, hashCode(), data.getId())) {
                EffectResourceStickerView effectResourceStickerView = this.a;
                Function0<AbstractC1390720mBX> function0 = this.g.LJJJJJL;
                if (function0 != null) {
                    abstractC1390720mBXInvoke = function0.invoke();
                } else {
                    abstractC1390720mBXInvoke = null;
                }
                Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
                Intrinsics.checkNotNullParameter(url, "url");
                AVFrescoHelper.bindGifImage(effectResourceStickerView.getDynamicView(), url, abstractC1390720mBXInvoke);
                dynamicStickerIconHelper.setShowDynamicIconEffectId(1, hashCode(), data.getId());
                return;
            }
            return;
        }
        p2(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826840xWx(View itemView, EffectResourceStickerView stickerImageView, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL<Effect> viewModel, C1827240xXb stickerViewHolderConfigure) {
        super(itemView, stickerImageView, stickerDataManager, tagHandler, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(stickerViewHolderConfigure, "stickerViewHolderConfigure");
        this.g = stickerViewHolderConfigure;
    }
}
