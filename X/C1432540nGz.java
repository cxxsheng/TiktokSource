package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432540nGz extends AbstractC1432810nHQ {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final Map<String, C960370azQ> d;
    public final C1432560nH1<String, List<Sticker>> e;
    public final C1432560nH1<String, StickerLoadingStatus> f;

    public final void Zk1(final String panel) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.f.LIZJ(panel, StickerLoadingStatus.Loading);
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(this.c).LIZIZ().LJIIJ();
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nH0
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                this.LIZ.f.LIZJ(panel, StickerLoadingStatus.Error);
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !effectChannelResponse.getAllCategoryEffects().isEmpty()) {
                    C1432560nH1<String, List<Sticker>> c1432560nH1 = this.LIZ.e;
                    String str = panel;
                    List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                    String str2 = panel;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allCategoryEffects, 10));
                    Iterator<T> it = allCategoryEffects.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C1434660nKP.LIZLLL((Effect) it.next(), str2));
                    }
                    c1432560nH1.LIZJ(str, arrayList);
                    this.LIZ.f.LIZJ(panel, StickerLoadingStatus.Normal);
                    return;
                }
                this.LIZ.f.LIZJ(panel, StickerLoadingStatus.Error);
            }
        };
        C960370azQ c960370azQ = this.d.get(panel);
        if (c960370azQ != null) {
            z = c960370azQ.LIZ;
        } else {
            z = false;
        }
        C960370azQ c960370azQ2 = this.d.get(panel);
        if (c960370azQ2 != null) {
            z2 = c960370azQ2.LIZIZ;
        } else {
            z2 = false;
        }
        interfaceC1432230nGULJIIJ.LIZIZ(panel, interfaceC1436350nN8, false, z, false, z2);
    }

    public C1432540nGz(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, Map<String, C960370azQ> panelConfigMap) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panelConfigMap, "panelConfigMap");
        this.c = type;
        this.d = panelConfigMap;
        this.e = new C1432560nH1<>();
        this.f = new C1432560nH1<>();
    }
}
