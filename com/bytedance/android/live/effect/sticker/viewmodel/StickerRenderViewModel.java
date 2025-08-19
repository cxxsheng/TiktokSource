package com.bytedance.android.live.effect.sticker.viewmodel;

import X.AbstractC1432810nHQ;
import X.C1431610nFU;
import X.C1432260nGX;
import X.InterfaceC701040RVb;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StickerRenderViewModel extends AbstractC1432810nHQ {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final String e;
    public final InterfaceC701040RVb f;
    public final MutableLiveData<Sticker> g;
    public final Lazy h;

    public final void Zk1(Sticker sticker, boolean z, C1431610nFU c1431610nFU, Map<String, String> map) {
        String str;
        InterfaceC701040RVb interfaceC701040RVb;
        String str2;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (c1431610nFU != null) {
            c1431610nFU.LJII = System.currentTimeMillis();
        }
        HashMap<String, String> map2 = new HashMap<>();
        HashMap<String, String> map3 = new HashMap<>();
        String str3 = "";
        if (map == null || (str = map.get("effect_type")) == null) {
            str = "";
        }
        if (map != null && (str2 = map.get("sub_effect_type")) != null) {
            str3 = str2;
        }
        map3.put("effect_type", str);
        map3.put("sub_effect_type", str3);
        if (this.g.getValue() != null) {
            map2.put("block_update_effect_status_when_remove", ProfileManager.VERSION);
        }
        ((ILiveEffectComposerManager) this.h.getValue()).LLLLLLL(this.e, "ApplyStickerInterceptor", map2);
        Sticker value = this.g.getValue();
        if (value != null && (interfaceC701040RVb = this.f) != null) {
            interfaceC701040RVb.LIZLLL(value);
        }
        ((ILiveEffectComposerManager) this.h.getValue()).LLLZZIL(this.e, sticker, "ApplyStickerInterceptor", map3, c1431610nFU, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        InterfaceC701040RVb interfaceC701040RVb2 = this.f;
        if (interfaceC701040RVb2 != null) {
            interfaceC701040RVb2.LIZIZ(sticker);
        }
        this.g.setValue(sticker);
        C1432260nGX.LJIIIZ(sticker, str, this.c, this.d.getPage(), z, str3);
    }

    public StickerRenderViewModel(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, String panel, Sticker sticker, InterfaceC701040RVb interfaceC701040RVb) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.c = type;
        this.d = scene;
        this.e = panel;
        this.f = interfaceC701040RVb;
        this.g = new MutableLiveData<>(sticker);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 561));
    }
}
