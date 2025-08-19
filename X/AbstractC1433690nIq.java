package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1433690nIq {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final List<Sticker> LJ;

    public abstract void LIZJ();

    public final ILiveEffectComposerManager LIZIZ() {
        return (ILiveEffectComposerManager) this.LIZJ.getValue();
    }

    public AbstractC1433690nIq(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = "live_camera_move";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, LivePhotoEditExperiments.DEFAULT));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 501));
        this.LJ = new ArrayList();
    }

    public final void LIZ(boolean z, String trace, Sticker sticker) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (sticker == null) {
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZIZ = LIZIZ();
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            LIZJ();
            sb.append("LiveCameraMovementHelper");
            sb.append(trace);
            sb.append("_changeSelectSticker_stickerIsNull");
            iLiveEffectComposerManagerLIZIZ.removeCurrentPanelSticker(str, StringBuilderCache.release(sb));
            return;
        }
        Iterator<T> it = LIZIZ().getCurrentSticker(this.LIZIZ).iterator();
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
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZIZ2 = LIZIZ();
        String str2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        LIZJ();
        sb2.append("LiveCameraMovementHelper");
        sb2.append(trace);
        sb2.append("_changeSelectSticker");
        iLiveEffectComposerManagerLIZIZ2.removeCurrentPanelSticker(str2, StringBuilderCache.release(sb2));
        HashMap<String, String> map = new HashMap<>();
        if (z) {
            map.put("is_restore", "");
        }
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZIZ3 = LIZIZ();
        String str3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        LIZJ();
        sb3.append("LiveCameraMovementHelper");
        sb3.append(trace);
        sb3.append("_changeSelectSticker");
        iLiveEffectComposerManagerLIZIZ3.LLLZZIL(str3, sticker, StringBuilderCache.release(sb3), map, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        for (C1434790nKc c1434790nKc : sticker.getComposerConfigList()) {
            String strLJFF = c1434790nKc.LJFF();
            Float fLLLZLL = LIZIZ().LLLZLL(sticker.getEffectId(), strLJFF);
            if (fLLLZLL != null) {
                fLIZJ = fLLLZLL.floatValue();
            } else {
                fLIZJ = C1434810nKe.LIZJ(c1434790nKc.LIZ(), sticker);
            }
            LIZIZ().LLLZIL(this.LIZIZ, sticker, strLJFF, fLIZJ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, map);
        }
    }

    public static void LIZLLL(final AbstractC1433690nIq abstractC1433690nIq, final C1433740nIv c1433740nIv, boolean z, int i) {
        final boolean z2 = z;
        if ((i & 1) != 0) {
            c1433740nIv = null;
        }
        boolean z3 = false;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        abstractC1433690nIq.getClass();
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nIt
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1433770nIy interfaceC1433770nIy = c1433740nIv;
                if (interfaceC1433770nIy != null) {
                    interfaceC1433770nIy.onFail();
                }
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ((ArrayList) abstractC1433690nIq.LJ).clear();
                    List<Sticker> list = abstractC1433690nIq.LJ;
                    List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allCategoryEffects, 10));
                    Iterator<T> it = allCategoryEffects.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C1434660nKP.LIZIZ((Effect) it.next()));
                    }
                    ((ArrayList) list).addAll(arrayList);
                    if (z2) {
                        final AbstractC1433690nIq abstractC1433690nIq2 = abstractC1433690nIq;
                        abstractC1433690nIq2.LIZIZ().LLLLLJIL(abstractC1433690nIq2.LIZIZ, new InterfaceC1435920nMR() { // from class: X.0nIu
                            @Override // X.InterfaceC1435920nMR
                            public final void LIZ(List<String> list2) {
                                Object next;
                                Intrinsics.checkNotNullParameter(list2, "list");
                                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
                                Iterator it2 = ((ArrayList) abstractC1433690nIq2.LJ).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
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
                                    final AbstractC1433690nIq abstractC1433690nIq3 = abstractC1433690nIq2;
                                    Object value = abstractC1433690nIq3.LIZLLL.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                    if (((InterfaceC1433100nHt) value).LIZ(sticker.getEffect())) {
                                        abstractC1433690nIq3.LIZ(true, "restore_", sticker);
                                        return;
                                    }
                                    Object value2 = abstractC1433690nIq3.LIZLLL.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                    ((InterfaceC1433100nHt) value2).LIZJ(abstractC1433690nIq3.LIZIZ, sticker, new C1433110nHu() { // from class: X.0nIw
                                        @Override // X.InterfaceC1436370nNA
                                        public final void LIZLLL(Sticker sticker2) {
                                            Intrinsics.checkNotNullParameter(sticker2, "sticker");
                                            abstractC1433690nIq3.LIZ(true, "restore_download_success_", sticker2);
                                        }
                                    });
                                }
                            }
                        });
                    }
                    InterfaceC1433770nIy interfaceC1433770nIy = c1433740nIv;
                    if (interfaceC1433770nIy != null) {
                        interfaceC1433770nIy.onSuccess(abstractC1433690nIq.LJ);
                        return;
                    }
                    return;
                }
                InterfaceC1433770nIy interfaceC1433770nIy2 = c1433740nIv;
                if (interfaceC1433770nIy2 != null) {
                    interfaceC1433770nIy2.onFail();
                }
            }
        };
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(abstractC1433690nIq.LIZ).LIZIZ().LJIIJ().LIZIZ(abstractC1433690nIq.LIZIZ, interfaceC1436350nN8, z2, z3, false, C1435400nLb.LIZ(abstractC1433690nIq.LIZ).LIZIZ().LJIIL().LIZ());
    }
}
