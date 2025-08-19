package com.bytedance.android.live.effect.api;

import X.C1434610nKK;
import X.C1435470nLi;
import X.C1435480nLj;
import X.InterfaceC1433810nJ2;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.LiveStickerDownloadHelper;
import com.bytedance.android.live.effect.sticker.presenter.LiveCommonInteractStickerManager;
import com.bytedance.android.live.effect.sticker.presenter.LiveStickerDataManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveEffectBaseService implements InterfaceC1433810nJ2 {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC1433810nJ2
    public final LiveStickerDataManager LIZ() {
        return (LiveStickerDataManager) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1433810nJ2
    public final C1435480nLj LIZIZ() {
        return (C1435480nLj) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1433810nJ2
    public final LiveCommonInteractStickerManager LIZJ() {
        return (LiveCommonInteractStickerManager) this.LJ.getValue();
    }

    @Override // X.InterfaceC1433810nJ2
    public final C1434610nKK LIZLLL() {
        return (C1434610nKK) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1433810nJ2
    public final C1435470nLi LJ() {
        return (C1435470nLi) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1433810nJ2
    public final LiveStickerDownloadHelper LJFF() {
        return (LiveStickerDownloadHelper) this.LIZJ.getValue();
    }

    public LiveEffectBaseService(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(type, 461));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(type, 459));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(type, 460));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(type, 458));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(271));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(270));
    }

    @Override // X.InterfaceC1433810nJ2
    public final void release(boolean z) {
        LiveCommonInteractStickerManager liveCommonInteractStickerManager = (LiveCommonInteractStickerManager) this.LJ.getValue();
        liveCommonInteractStickerManager.LIZ.clear();
        ((LinkedHashMap) liveCommonInteractStickerManager.LIZIZ).clear();
        ((ArrayList) liveCommonInteractStickerManager.LIZLLL).clear();
        liveCommonInteractStickerManager.LIZJ = null;
        liveCommonInteractStickerManager.LJ = false;
        liveCommonInteractStickerManager.LJI = 0L;
        liveCommonInteractStickerManager.LJII = "";
        C1435480nLj c1435480nLj = (C1435480nLj) this.LIZ.getValue();
        ((ArrayList) c1435480nLj.LIZJ).clear();
        ((ArrayList) c1435480nLj.LIZIZ).clear();
        ((HashMap) c1435480nLj.LJII).clear();
        ((ArrayList) c1435480nLj.LJ).clear();
        ((HashMap) c1435480nLj.LJFF).clear();
        ((HashMap) c1435480nLj.LJI).clear();
        LiveStickerDataManager liveStickerDataManager = (LiveStickerDataManager) this.LIZIZ.getValue();
        if (!z) {
            ((LinkedHashMap) liveStickerDataManager.LIZIZ).clear();
            ((LinkedHashMap) liveStickerDataManager.LJII).clear();
        }
        ((LinkedHashMap) liveStickerDataManager.LJ).clear();
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            ((LinkedHashMap) liveStickerDataManager.LJIIIIZZ).clear();
            ((LinkedHashMap) liveStickerDataManager.LJIIIZ).clear();
        }
        ((LinkedHashMap) liveStickerDataManager.LJFF).clear();
        if (!z) {
            ((ArrayList) liveStickerDataManager.LJIIJ).clear();
            ((LinkedHashMap) liveStickerDataManager.LIZJ).clear();
            ((LinkedHashMap) liveStickerDataManager.LIZLLL).clear();
            ((LinkedHashMap) liveStickerDataManager.LJI).clear();
        }
        ((LiveStickerDownloadHelper) this.LIZJ.getValue()).release();
        C1435470nLi c1435470nLi = (C1435470nLi) this.LJFF.getValue();
        if (!z) {
            c1435470nLi.LIZLLL = false;
            c1435470nLi.LIZJ = false;
            c1435470nLi.LIZIZ = false;
            ((LinkedHashMap) c1435470nLi.LJ).clear();
            ((LinkedHashMap) c1435470nLi.LJFF).clear();
            c1435470nLi.LJI = false;
            ((ArrayList) c1435470nLi.LJIIIZ).clear();
        }
        c1435470nLi.LJIIIIZZ = false;
    }
}
