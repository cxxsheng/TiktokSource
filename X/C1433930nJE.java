package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433930nJE implements InterfaceC1434040nJP {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final ArrayList<Sticker> LIZIZ;
    public final ArrayList<InterfaceC1434000nJL> LIZJ;

    @Override // X.InterfaceC1434040nJP
    public final ArrayList<Sticker> LJIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1434040nJP
    public final Sticker LJIIIZ() {
        List<String> list = LiveEffectContext.LJII;
        return (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(C1431860nFt.LJIIJ));
    }

    @Override // X.InterfaceC1434040nJP
    public final boolean LIZ() {
        List<String> list = LiveEffectContext.LJII;
        Iterator<T> it = C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(C1431860nFt.LJIIJ).iterator();
        while (it.hasNext()) {
            if (((Sticker) it.next()).getStickerFeature() > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJI(C1434120nJX c1434120nJX) {
        LJFF(null);
    }

    public C1433930nJE(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new ArrayList<>();
    }

    @Override // X.InterfaceC1434040nJP
    public final void LIZLLL(C1435170nLE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZJ.contains(callback)) {
            this.LIZJ.remove(callback);
        }
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJ(C1435170nLE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZJ.contains(callback)) {
            this.LIZJ.add(callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(boolean r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L10
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.effect.api.LiveEffectContext.LJII
            com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type r0 = r1.LIZ
            com.bytedance.android.live.effect.api.LiveEffectContext r0 = X.C1435400nLb.LIZ(r0)
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L15
        L10:
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.Sticker> r0 = r1.LIZIZ
            r0.clear()
        L15:
            java.util.ArrayList<X.0nJL> r0 = r1.LIZJ
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1433930nJE.LJIILIIL(boolean):void");
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJFF(final C1435090nL6 c1435090nL6) {
        System.currentTimeMillis();
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nJG
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1433980nJJ interfaceC1433980nJJ = c1435090nL6;
                if (interfaceC1433980nJJ != null) {
                    interfaceC1433980nJJ.onError();
                }
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(final EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C1433930nJE c1433930nJE = this;
                    final InterfaceC1433980nJJ interfaceC1433980nJJ = c1435090nL6;
                    normalExecutor.submit(new Runnable() { // from class: X.0nJD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final C1433930nJE c1433930nJE2 = c1433930nJE;
                            List<Effect> list = effectChannelResponse.getAllCategoryEffects();
                            final InterfaceC1433980nJJ interfaceC1433980nJJ2 = interfaceC1433980nJJ;
                            c1433930nJE2.getClass();
                            Intrinsics.checkNotNullParameter(list, "list");
                            c1433930nJE2.LIZIZ.clear();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (Effect effect : list) {
                                Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
                                Intrinsics.checkNotNull(stickerLIZIZ);
                                C1434680nKR.LIZJ(effect, stickerLIZIZ);
                                arrayList.add(stickerLIZIZ);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                Sticker sticker = (Sticker) next;
                                if (!Lists.isEmpty(sticker.getComposerConfigList()) || !CollectionUtils.isEmpty(sticker.getSubStickers())) {
                                    arrayList2.add(next);
                                }
                            }
                            final List list2 = CollectionsKt___CollectionsKt.toList(arrayList2);
                            if (Lists.isEmpty(list2)) {
                                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJK
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1433980nJJ interfaceC1433980nJJ3 = interfaceC1433980nJJ2;
                                        if (interfaceC1433980nJJ3 != null) {
                                            interfaceC1433980nJJ3.onError();
                                        }
                                    }
                                });
                                return;
                            }
                            c1433930nJE2.LIZIZ.addAll(list2);
                            List<String> list3 = LiveEffectContext.LJII;
                            C1435400nLb.LIZ(c1433930nJE2.LIZ).LIZ().LLLLLJIL(C1431860nFt.LJIIJ, new InterfaceC1435920nMR() { // from class: X.0nJC
                                @Override // X.InterfaceC1435920nMR
                                public final void LIZ(List<String> list4) {
                                    Sticker next2;
                                    Intrinsics.checkNotNullParameter(list4, "list");
                                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list4);
                                    Iterator<Sticker> it2 = c1433930nJE2.LIZIZ.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (Intrinsics.areEqual(next2.getResourceId(), objFirstOrNull)) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    Sticker sticker2 = next2;
                                    if (sticker2 != null) {
                                        final C1433930nJE c1433930nJE3 = c1433930nJE2;
                                        List<String> list5 = LiveEffectContext.LJII;
                                        if (C1435400nLb.LIZ(c1433930nJE3.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker2)) {
                                            c1433930nJE3.LIZJ(true, "restore_", sticker2);
                                            return;
                                        }
                                        C1435400nLb.LIZ(c1433930nJE3.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nJB
                                            @Override // X.InterfaceC1435540nLp
                                            public final void LLJJI(Sticker sticker3) {
                                            }

                                            @Override // X.InterfaceC1435540nLp
                                            public final void LJZI(Sticker sticker3, String str) {
                                                c1433930nJE3.LIZJ(true, "restore_download_success_", sticker3);
                                            }

                                            @Override // X.InterfaceC1435540nLp
                                            public final void LJJLIIIJILLIZJL(String str, Sticker sticker3, ExceptionResult exceptionResult) {
                                                c1433930nJE3.LIZJ(true, "restore_download_fail_", sticker3);
                                            }
                                        }, sticker2, C1431860nFt.LJIIJ);
                                    }
                                }
                            });
                            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJI
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1433980nJJ interfaceC1433980nJJ3 = interfaceC1433980nJJ2;
                                    if (interfaceC1433980nJJ3 != null) {
                                        interfaceC1433980nJJ3.onSuccess(list2);
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                InterfaceC1433980nJJ interfaceC1433980nJJ2 = c1435090nL6;
                if (interfaceC1433980nJJ2 != null) {
                    interfaceC1433980nJJ2.onError();
                }
            }
        };
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIJ().LIZIZ(C1431860nFt.LJIIJ, interfaceC1436350nN8, true, true, false, true);
        } else {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().G4(C1431860nFt.LJIIJ, interfaceC1436350nN8, true, true);
        }
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJIIJJI(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            Sticker stickerLJIIIZ = LJIIIZ();
            if (stickerLJIIIZ != null) {
                LIZJ(false, "updateLocalTagValue_", stickerLJIIIZ);
            }
            Iterator<InterfaceC1434000nJL> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(sticker);
            }
            return;
        }
        C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nJF
            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker2) {
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker2, String str) {
                if (StringUtils.equal(C1431860nFt.LJIIJ, str)) {
                    if (sticker2 == null) {
                        Iterator<InterfaceC1434000nJL> it2 = this.a.LIZJ.iterator();
                        while (it2.hasNext()) {
                            it2.next().onError();
                        }
                        return;
                    }
                    C1433930nJE c1433930nJE = this.a;
                    Sticker stickerLJIIIZ2 = c1433930nJE.LJIIIZ();
                    if (stickerLJIIIZ2 != null) {
                        c1433930nJE.LIZJ(false, "updateLocalTagValue_", stickerLJIIIZ2);
                    }
                    Iterator<InterfaceC1434000nJL> it3 = this.a.LIZJ.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZIZ(sticker2);
                    }
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                if (StringUtils.equal(C1431860nFt.LJIIJ, str)) {
                    Iterator<InterfaceC1434000nJL> it2 = this.a.LIZJ.iterator();
                    while (it2.hasNext()) {
                        it2.next().onError();
                    }
                }
            }
        }, sticker, C1431860nFt.LJIIJ);
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJIIJ(Effect effect, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null && !tags.isEmpty() && tags.contains("new")) {
            return;
        }
        iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
    }

    @Override // X.InterfaceC1434040nJP
    public final int LIZIZ(String effectId, C1434790nKc composerConfig) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        List<String> list = LiveEffectContext.LJII;
        Float fLLLZLL = C1435400nLb.LIZ(this.LIZ).LIZ().LLLZLL(effectId, composerConfig.LJFF());
        if (fLLLZLL == null) {
            return composerConfig.LIZ();
        }
        return C1434810nKe.LIZ(composerConfig, fLLLZLL.floatValue());
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJIIIIZZ(Sticker sticker, C1434790nKc composerConfig, int i) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.LIZ).LIZ().LLLZIL(C1431860nFt.LJIIJ, sticker, composerConfig.LJFF(), C1434810nKe.LIZLLL(composerConfig, i), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
    }

    @Override // X.InterfaceC1434040nJP
    public final void LIZJ(boolean z, String trace, Sticker sticker) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (sticker == null) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(this.LIZ).LIZ().removeCurrentPanelSticker(C1431860nFt.LJIIJ, "LiveMakeupsBeautyHelper_changeSelectMakeups_stickerIsNull");
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        Iterator<T> it = C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(C1431860nFt.LJIIJ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Sticker) next).getResourceId().equals(sticker.getResourceId())) {
                if (next != null) {
                    return;
                }
            }
        }
        List<String> list3 = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.LIZ).LIZ();
        String str = C1431860nFt.LJIIJ;
        iLiveEffectComposerManagerLIZ.removeCurrentPanelSticker(str, "LiveMakeupsBeautyHelper_changeSelectMakeups");
        HashMap<String, String> map = new HashMap<>();
        if (z) {
            map.put("is_restore", "");
        }
        C1435400nLb.LIZ(this.LIZ).LIZ().LLLZZIL(str, sticker, "LiveMakeupsBeautyHelper_changeSelectMakeups", map, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }

    @Override // X.InterfaceC1434040nJP
    public final void LJII(Sticker sticker, String stickerPanel, String page) {
        int stickerFeature;
        Intrinsics.checkNotNullParameter(stickerPanel, "stickerPanel");
        Intrinsics.checkNotNullParameter(page, "page");
        if (Intrinsics.areEqual(stickerPanel, C1431860nFt.LIZ)) {
            List<String> list = LiveEffectContext.LJII;
            Iterator<T> it = C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(C1431860nFt.LJIIJ).iterator();
            while (it.hasNext()) {
                if ((((Sticker) it.next()).getStickerFeature() & 1) > 0) {
                    C1436050nMe.LJIIIZ("effect_mutex_type_makeup_by_filter");
                    LIZJ(false, "makeupsRepelIfNeed_FILTER_", null);
                }
            }
            return;
        }
        String str = C1431860nFt.LIZJ;
        if (Intrinsics.areEqual(stickerPanel, str)) {
            List<String> list2 = LiveEffectContext.LJII;
            for (Sticker sticker2 : C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(C1431860nFt.LJIIJ)) {
                if (sticker != null) {
                    sticker.getStickerFeature();
                }
                sticker2.getStickerFeature();
            }
            return;
        }
        if (Intrinsics.areEqual(stickerPanel, C1431860nFt.LJIIJ)) {
            if (sticker != null && (sticker.getStickerFeature() & 1) > 0) {
                C1436050nMe.LJIIIZ("effect_mutex_type_filter_by_makeup");
                List<String> list3 = LiveEffectContext.LJII;
                LiveComposerFilterHelper.LIZ(C1435400nLb.LIZ(this.LIZ).LIZIZ().LJI(), null, "makeupsRepelIfNeed_MAKEUPS_", page, false, false, 56);
            }
            List<String> list4 = LiveEffectContext.LJII;
            for (Sticker sticker3 : C1435400nLb.LIZ(this.LIZ).LIZ().getCurrentSticker(str)) {
                if (sticker != null) {
                    stickerFeature = sticker.getStickerFeature();
                } else {
                    stickerFeature = 0;
                }
                if ((sticker3.getStickerFeature() & stickerFeature) > 0) {
                    return;
                }
            }
        }
    }
}
