package com.bytedance.android.live.effect.api;

import X.C0GD3;
import X.C1431610nFU;
import X.C1431890nFw;
import X.C1433580nIf;
import X.C1435520nLn;
import X.C1435700nM5;
import X.C638600OuV;
import X.InterfaceC1428290nA8;
import X.InterfaceC1433650nIm;
import X.InterfaceC1435890nMO;
import X.InterfaceC1435920nMR;
import X.InterfaceC671050QDs;
import android.view.SurfaceView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public interface ILiveEffectComposerManager {
    void LJJJZ();

    void LJJL();

    void LJJLI(SurfaceView surfaceView);

    void LJJLIIIIJ();

    void LJJLIIIJ();

    void LLJILLL(C638600OuV c638600OuV, EffectInstanceType effectInstanceType, String str);

    void LLJJIJIIJIL(InterfaceC671050QDs interfaceC671050QDs);

    void LLLLJ(InterfaceC671050QDs interfaceC671050QDs);

    void LLLLJI(String str, List<? extends Effect> list, Function1<? super Effect, Boolean> function1);

    List<C1435700nM5> LLLLL();

    void LLLLLIL(C638600OuV c638600OuV, EffectInstanceType effectInstanceType);

    void LLLLLILLIL(String str, C1431890nFw c1431890nFw);

    void LLLLLJIL(String str, InterfaceC1435920nMR interfaceC1435920nMR);

    void LLLLLJLJLL();

    void LLLLLL(InterfaceC1433650nIm interfaceC1433650nIm);

    void LLLLLLIL(String str, C1431890nFw c1431890nFw);

    Disposable LLLLLLJ(String str, String str2, C0GD3 c0gd3);

    void LLLLLLL(String str, String str2, HashMap<String, String> map);

    boolean LLLLLLLLL(Sticker sticker);

    void LLLLLLLLLL(String str, HashMap map, boolean z, String str2);

    void LLLLLLLZIL(String str, Sticker sticker, String str2, float f, EffectInstanceType effectInstanceType);

    void LLLLLLZ(String str);

    void LLLLLLZZ();

    void LLLLLZ(String str, Sticker sticker, Sticker sticker2, String str2, HashMap<String, String> map, C1431610nFU c1431610nFU, EffectInstanceType effectInstanceType);

    List<C1435700nM5> LLLLLZIL();

    void LLLLLZL(String str, Sticker sticker, Sticker sticker2);

    void LLLLZ(EffectInstanceType effectInstanceType);

    void LLLLZI();

    void LLLLZIL(C1433580nIf c1433580nIf);

    void LLLLZLL(InterfaceC1435890nMO interfaceC1435890nMO);

    void LLLLZLLIL(String str, String str2);

    void LLLLZLLLI(String str, String str2);

    void LLLZ(String str);

    void LLLZI(C1435520nLn c1435520nLn);

    Sticker LLLZIIL();

    void LLLZIL(String str, Sticker sticker, String str2, float f, EffectInstanceType effectInstanceType, HashMap<String, String> map);

    void LLLZL(String str);

    Float LLLZLL(String str, String str2);

    void LLLZLZ(InterfaceC1428290nA8 interfaceC1428290nA8);

    Pair<Boolean, Boolean> LLLZZ();

    void LLLZZIL(String str, Sticker sticker, String str2, HashMap<String, String> map, C1431610nFU c1431610nFU, EffectInstanceType effectInstanceType);

    void LLZ(InterfaceC1433650nIm interfaceC1433650nIm);

    Map<Long, String> LLZIL(String str);

    boolean LLZILL();

    int LLZL(String str);

    void LLZLI(InterfaceC1435890nMO interfaceC1435890nMO);

    void addCurrentSticker(String str, Sticker sticker, String str2);

    List<Sticker> getCurrentSticker(String str);

    Map<String, Map<String, Sticker>> getCurrentSticker();

    void refresh(boolean z, String str);

    void release(boolean z);

    void removeCurrentPanelSticker(String str, String str2);

    void removeCurrentSticker(String str, Sticker sticker, String str2);

    int setStickerPaths(String[] strArr, int[] iArr, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class EffectInstanceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EffectInstanceType[] $VALUES;
        public static final EffectInstanceType DEFAULT;
        public static final EffectInstanceType RENDER_FILTER;
        public static final EffectInstanceType SPECIAL;

        public static EnumEntries<EffectInstanceType> getEntries() {
            return $ENTRIES;
        }

        public static EffectInstanceType[] values() {
            return (EffectInstanceType[]) $VALUES.clone();
        }

        static {
            EffectInstanceType effectInstanceType = new EffectInstanceType("DEFAULT", 0);
            DEFAULT = effectInstanceType;
            EffectInstanceType effectInstanceType2 = new EffectInstanceType("SPECIAL", 1);
            SPECIAL = effectInstanceType2;
            EffectInstanceType effectInstanceType3 = new EffectInstanceType("RENDER_FILTER", 2);
            RENDER_FILTER = effectInstanceType3;
            EffectInstanceType[] effectInstanceTypeArr = {effectInstanceType, effectInstanceType2, effectInstanceType3};
            $VALUES = effectInstanceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(effectInstanceTypeArr);
        }

        public static EffectInstanceType valueOf(String str) {
            return (EffectInstanceType) Enum.valueOf(EffectInstanceType.class, str);
        }

        public EffectInstanceType(String str, int i) {
        }
    }
}
