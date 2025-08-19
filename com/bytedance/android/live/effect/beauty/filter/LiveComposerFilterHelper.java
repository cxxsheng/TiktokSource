package com.bytedance.android.live.effect.beauty.filter;

import X.C1431860nFt;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1436690nNg;
import X.C1621630sBy;
import X.InterfaceC1433570nIe;
import X.InterfaceC1434000nJL;
import X.InterfaceC1434040nJP;
import X.InterfaceC1436350nN8;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveComposerFilterHelper {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Lazy LIZIZ;
    public final List<Sticker> LIZJ;
    public final List<InterfaceC1434000nJL> LIZLLL;
    public InterfaceC1433570nIe LJ;

    public final ILiveEffectComposerManager LIZLLL() {
        return (ILiveEffectComposerManager) this.LIZIZ.getValue();
    }

    public LiveComposerFilterHelper(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 489));
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
    }

    public final void LIZIZ(String page) {
        Sticker sticker;
        String strLJJIII;
        String resourceId;
        Intrinsics.checkNotNullParameter(page, "page");
        Sticker sticker2 = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) LIZLLL().getCurrentSticker(C1431860nFt.LIZ));
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                String resourceId2 = ((Sticker) it.next()).getResourceId();
                if (sticker2 == null || (resourceId = sticker2.getResourceId()) == null) {
                    resourceId = "";
                }
                if (Intrinsics.areEqual(resourceId2, resourceId)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i + 1;
        if (i2 >= ((ArrayList) this.LIZJ).size()) {
            i2 = 0;
        } else if (i2 < 0) {
            return;
        }
        if (i2 < ((ArrayList) this.LIZJ).size()) {
            if (i2 == 0) {
                sticker = null;
            } else {
                sticker = (Sticker) ((ArrayList) this.LIZJ).get(i2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveComposerFilterHelper");
            sb.append("_changeToNextFilter");
            LIZ(this, sticker, StringBuilderCache.release(sb), page, false, false, 40);
            InterfaceC1433570nIe interfaceC1433570nIe = this.LJ;
            if (interfaceC1433570nIe != null) {
                if (sticker == null || (strLJJIII = sticker.getName()) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11960b);
                }
                Intrinsics.checkNotNull(strLJJIII);
                interfaceC1433570nIe.showFilterName(strLJJIII, false);
            }
        }
    }

    public final void LIZJ(String page) {
        Sticker sticker;
        String strLJJIII;
        String resourceId;
        Intrinsics.checkNotNullParameter(page, "page");
        Sticker sticker2 = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) LIZLLL().getCurrentSticker(C1431860nFt.LIZ));
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                String resourceId2 = ((Sticker) it.next()).getResourceId();
                if (sticker2 == null || (resourceId = sticker2.getResourceId()) == null) {
                    resourceId = "";
                }
                if (Intrinsics.areEqual(resourceId2, resourceId)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int size = i - 1;
        if ((size >= 0 || ((ArrayList) this.LIZJ).size() - 1 >= 0) && size < ((ArrayList) this.LIZJ).size()) {
            if (size == 0) {
                sticker = null;
            } else {
                sticker = (Sticker) ((ArrayList) this.LIZJ).get(size);
            }
            Sticker sticker3 = (Sticker) ((ArrayList) this.LIZJ).get(size);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveComposerFilterHelper");
            sb.append("_changeToPreFilter");
            LIZ(this, sticker3, StringBuilderCache.release(sb), page, false, false, 56);
            InterfaceC1433570nIe interfaceC1433570nIe = this.LJ;
            if (interfaceC1433570nIe != null) {
                if (sticker == null || (strLJJIII = sticker.getName()) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11960b);
                }
                Intrinsics.checkNotNull(strLJJIII);
                interfaceC1433570nIe.showFilterName(strLJJIII, true);
            }
        }
    }

    public final int LJ(Sticker sticker, C1434790nKc composerConfig) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        Float fLLLZLL = LIZLLL().LLLZLL(sticker.getEffectId(), composerConfig.LJFF());
        if (fLLLZLL == null) {
            return composerConfig.LIZ();
        }
        return C1434810nKe.LIZ(composerConfig, fLLLZLL.floatValue());
    }

    public final void LJFF(final C1436690nNg c1436690nNg, final String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nJ3
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1433880nJ9 interfaceC1433880nJ9 = c1436690nNg;
                if (interfaceC1433880nJ9 != null) {
                    interfaceC1433880nJ9.onError();
                }
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(final EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final LiveComposerFilterHelper liveComposerFilterHelper = this;
                    final InterfaceC1433880nJ9 interfaceC1433880nJ9 = c1436690nNg;
                    final String str = page;
                    normalExecutor.submit(new Runnable() { // from class: X.0nJ6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final LiveComposerFilterHelper liveComposerFilterHelper2 = liveComposerFilterHelper;
                            List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                            final InterfaceC1433880nJ9 interfaceC1433880nJ92 = interfaceC1433880nJ9;
                            final String str2 = str;
                            ((ArrayList) liveComposerFilterHelper2.LIZJ).clear();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allCategoryEffects, 10));
                            for (Effect effect : allCategoryEffects) {
                                Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
                                Intrinsics.checkNotNull(stickerLIZIZ);
                                C1434680nKR.LIZJ(effect, stickerLIZIZ);
                                arrayList.add(stickerLIZIZ);
                            }
                            if (Lists.isEmpty(arrayList)) {
                                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJA
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC1433880nJ9 interfaceC1433880nJ93 = interfaceC1433880nJ92;
                                        if (interfaceC1433880nJ93 != null) {
                                            interfaceC1433880nJ93.onError();
                                        }
                                    }
                                });
                                return;
                            }
                            ((ArrayList) liveComposerFilterHelper2.LIZJ).add(new Sticker());
                            ((ArrayList) liveComposerFilterHelper2.LIZJ).addAll(arrayList);
                            liveComposerFilterHelper2.LIZLLL().LLLLLJIL(C1431860nFt.LIZ, new InterfaceC1435920nMR() { // from class: X.0nJ5
                                @Override // X.InterfaceC1435920nMR
                                public final void LIZ(List<String> list) {
                                    Object next;
                                    Intrinsics.checkNotNullParameter(list, "list");
                                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
                                    Iterator it = ((ArrayList) liveComposerFilterHelper2.LIZJ).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(((Sticker) next).getResourceId(), objFirstOrNull)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    Sticker sticker = (Sticker) next;
                                    if (sticker != null) {
                                        final LiveComposerFilterHelper liveComposerFilterHelper3 = liveComposerFilterHelper2;
                                        final String str3 = str2;
                                        List<String> list2 = LiveEffectContext.LJII;
                                        if (C1435400nLb.LIZ(liveComposerFilterHelper3.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                                            LiveComposerFilterHelper.LIZ(liveComposerFilterHelper3, sticker, "restore_", str3, false, true, 24);
                                            return;
                                        }
                                        C1435400nLb.LIZ(liveComposerFilterHelper3.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nJ7
                                            @Override // X.InterfaceC1435540nLp
                                            public final void LLJJI(Sticker sticker2) {
                                            }

                                            @Override // X.InterfaceC1435540nLp
                                            public final void LJZI(Sticker sticker2, String str4) {
                                                LiveComposerFilterHelper.LIZ(liveComposerFilterHelper3, sticker2, "restore_download_success_", str3, false, true, 24);
                                            }

                                            @Override // X.InterfaceC1435540nLp
                                            public final void LJJLIIIJILLIZJL(String str4, Sticker sticker2, ExceptionResult exceptionResult) {
                                                LiveComposerFilterHelper.LIZ(liveComposerFilterHelper3, null, "restore_download_fail_", str3, false, true, 24);
                                            }
                                        }, sticker, C1431860nFt.LIZ);
                                    }
                                }
                            });
                            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJ8
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1433880nJ9 interfaceC1433880nJ93 = interfaceC1433880nJ92;
                                    if (interfaceC1433880nJ93 != null) {
                                        interfaceC1433880nJ93.onSuccess(liveComposerFilterHelper2.LIZJ);
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                InterfaceC1433880nJ9 interfaceC1433880nJ92 = c1436690nNg;
                if (interfaceC1433880nJ92 != null) {
                    interfaceC1433880nJ92.onError();
                }
            }
        };
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIL().LIZ()) {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIJ().LIZIZ(C1431860nFt.LJIIJJI, interfaceC1436350nN8, true, true, false, true);
        } else {
            C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().G4(C1431860nFt.LJIIJJI, interfaceC1436350nN8, true, true);
        }
    }

    public static void LIZ(LiveComposerFilterHelper liveComposerFilterHelper, Sticker sticker, String trace, String eventPage, boolean z, boolean z2, int i) {
        boolean z3;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        liveComposerFilterHelper.getClass();
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        HashMap<String, String> map = new HashMap<>();
        if (z3) {
            map.put("is_filter_click", "");
        }
        if (z2) {
            map.put("is_restore", "");
        }
        if (sticker == null) {
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZLLL = liveComposerFilterHelper.LIZLLL();
            String str = C1431860nFt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveComposerFilterHelper");
            sb.append(trace);
            iLiveEffectComposerManagerLIZLLL.LLLLLLLLLL(str, map, z, StringBuilderCache.release(sb));
            return;
        }
        Iterator<T> it = liveComposerFilterHelper.LIZLLL().getCurrentSticker(C1431860nFt.LIZ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Sticker) next).getResourceId(), sticker.getResourceId())) {
                if (next != null) {
                    return;
                }
            }
        }
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(liveComposerFilterHelper.LIZ).LIZIZ().LJIIJJI();
        String str2 = C1431860nFt.LIZ;
        interfaceC1434040nJPLJIIJJI.LJII(sticker, str2, eventPage);
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZLLL2 = liveComposerFilterHelper.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveComposerFilterHelper");
        sb2.append(trace);
        iLiveEffectComposerManagerLIZLLL2.LLLLLLL(str2, StringBuilderCache.release(sb2), map);
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZLLL3 = liveComposerFilterHelper.LIZLLL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LiveComposerFilterHelper");
        sb3.append(trace);
        iLiveEffectComposerManagerLIZLLL3.LLLZZIL(str2, sticker, StringBuilderCache.release(sb3), map, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }
}
