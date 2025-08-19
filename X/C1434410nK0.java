package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434410nK0 {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final List<Sticker> LIZIZ;
    public final List<InterfaceC1434390nJy> LIZJ;

    public C1434410nK0(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    public final void LIZ(Sticker sticker) {
        Object next;
        String strLJFF;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.LIZ).LIZ();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Sticker) next).getResourceId(), sticker.getResourceId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Sticker sticker2 = (Sticker) next;
        if (sticker2 != null) {
            String effectId = sticker2.getEffectId();
            C1434790nKc smallItemConfig = sticker2.getSmallItemConfig();
            if (smallItemConfig == null || (strLJFF = smallItemConfig.LJFF()) == null) {
                strLJFF = "";
            }
            if (iLiveEffectComposerManagerLIZ.LLLZLL(effectId, strLJFF) == null) {
                iLiveEffectComposerManagerLIZ.LLLZZIL("livebody", sticker2, "LiveBodyBeautyHelper_addSticker", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            }
        }
    }

    public final void LIZIZ(final InterfaceC1433880nJ9 interfaceC1433880nJ9) {
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nK2
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1433880nJ9 interfaceC1433880nJ92 = interfaceC1433880nJ9;
                if (interfaceC1433880nJ92 != null) {
                    interfaceC1433880nJ92.onError();
                }
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(final EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C1434410nK0 c1434410nK0 = this;
                    final InterfaceC1433880nJ9 interfaceC1433880nJ92 = interfaceC1433880nJ9;
                    normalExecutor.submit(new Runnable() { // from class: X.0nK1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1434410nK0 c1434410nK02 = c1434410nK0;
                            List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                            final InterfaceC1433880nJ9 interfaceC1433880nJ93 = interfaceC1433880nJ92;
                            ((ArrayList) c1434410nK02.LIZIZ).clear();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allCategoryEffects, 10));
                            Iterator<T> it = allCategoryEffects.iterator();
                            while (it.hasNext()) {
                                Sticker stickerLIZIZ = C1434660nKP.LIZIZ((Effect) it.next());
                                Intrinsics.checkNotNull(stickerLIZIZ);
                                C1434410nK0.LIZJ(c1434410nK02, stickerLIZIZ);
                                arrayList.add(stickerLIZIZ);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                Sticker sticker = (Sticker) next;
                                if (!Lists.isEmpty(sticker.getComposerConfigList()) || !CollectionUtils.isEmpty(sticker.getSubStickers())) {
                                    arrayList2.add(next);
                                }
                            }
                            final List list = CollectionsKt___CollectionsKt.toList(arrayList2);
                            if (Lists.isEmpty(list)) {
                                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nK4
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1433880nJ9 interfaceC1433880nJ94 = interfaceC1433880nJ93;
                                        if (interfaceC1433880nJ94 != null) {
                                            interfaceC1433880nJ94.onError();
                                        }
                                    }
                                });
                            } else {
                                ((ArrayList) c1434410nK02.LIZIZ).addAll(list);
                                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJr
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1433880nJ9 interfaceC1433880nJ94 = interfaceC1433880nJ93;
                                        if (interfaceC1433880nJ94 != null) {
                                            interfaceC1433880nJ94.onSuccess(list);
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                InterfaceC1433880nJ9 interfaceC1433880nJ93 = interfaceC1433880nJ9;
                if (interfaceC1433880nJ93 != null) {
                    interfaceC1433880nJ93.onError();
                }
            }
        };
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIJ().LIZIZ("livebody", interfaceC1436350nN8, true, true, false, true);
        } else {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().G4("livebody", interfaceC1436350nN8, true, true);
        }
    }

    public static void LIZJ(final C1434410nK0 c1434410nK0, Sticker sticker) {
        c1434410nK0.getClass();
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        final boolean zAreEqual = Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(c1434410nK0.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            c1434410nK0.LIZ(sticker);
            Iterator it = ((ArrayList) c1434410nK0.LIZJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1434390nJy) it.next()).LIZIZ(sticker);
            }
            return;
        }
        final InterfaceC1434390nJy interfaceC1434390nJy = null;
        C1435400nLb.LIZ(c1434410nK0.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nK3
            public final /* synthetic */ boolean d = true;

            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker2) {
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker2, String str) {
                if (Intrinsics.areEqual("livebody", str)) {
                    if (sticker2 != null && this.d) {
                        c1434410nK0.LIZ(sticker2);
                    }
                    C1434410nK0.LIZLLL(interfaceC1434390nJy, sticker2, zAreEqual);
                    List<InterfaceC1434390nJy> list2 = c1434410nK0.LIZJ;
                    boolean z = zAreEqual;
                    Iterator<InterfaceC1434390nJy> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434410nK0.LIZLLL(it2.next(), sticker2, z);
                    }
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                if (Intrinsics.areEqual("livebody", str)) {
                    C1434410nK0.LIZLLL(interfaceC1434390nJy, null, zAreEqual);
                    List<InterfaceC1434390nJy> list2 = c1434410nK0.LIZJ;
                    boolean z = zAreEqual;
                    Iterator<InterfaceC1434390nJy> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434410nK0.LIZLLL(it2.next(), null, z);
                    }
                }
            }
        }, sticker, "livebody");
    }

    public static final void LIZLLL(final InterfaceC1434390nJy interfaceC1434390nJy, final Sticker sticker, boolean z) {
        if (z) {
            if (sticker != null) {
                if (interfaceC1434390nJy != null) {
                    interfaceC1434390nJy.LIZIZ(sticker);
                    return;
                }
                return;
            } else {
                if (interfaceC1434390nJy == null) {
                    return;
                }
                interfaceC1434390nJy.onError();
                return;
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Sticker sticker2 = sticker;
                if (sticker2 != null) {
                    InterfaceC1434390nJy interfaceC1434390nJy2 = interfaceC1434390nJy;
                    if (interfaceC1434390nJy2 != null) {
                        interfaceC1434390nJy2.LIZIZ(sticker2);
                        return;
                    }
                    return;
                }
                InterfaceC1434390nJy interfaceC1434390nJy3 = interfaceC1434390nJy;
                if (interfaceC1434390nJy3 == null) {
                    return;
                }
                interfaceC1434390nJy3.onError();
            }
        });
    }
}
