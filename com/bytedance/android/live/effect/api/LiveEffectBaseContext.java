package com.bytedance.android.live.effect.api;

import X.C1435430nLe;
import X.C1621630sBy;
import X.C638680Oud;
import X.InterfaceC1433380nIL;
import X.InterfaceC1433810nJ2;
import X.InterfaceC1435410nLc;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveEffectBaseContext implements InterfaceC1435410nLc {
    public static final List<Host> LJFF = CollectionsKt__CollectionsJVMKt.listOf(new Host("https://effect.snssdk.com"));
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Lazy LIZIZ;
    public InterfaceC1433380nIL LIZJ;
    public String LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1435410nLc
    public final boolean LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1435410nLc
    public final ILiveEffectComposerManager LIZJ() {
        return C1435430nLe.LIZJ(this.LIZ);
    }

    @Override // X.InterfaceC1435410nLc
    public final InterfaceC1433810nJ2 LJ() {
        return C1435430nLe.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC1435410nLc
    public final EffectManager getEffectManager() {
        return (EffectManager) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1435410nLc
    public final InterfaceC1433380nIL hostService() {
        if (this.LIZJ == null) {
            this.LIZJ = new C638680Oud();
        }
        InterfaceC1433380nIL interfaceC1433380nIL = this.LIZJ;
        Intrinsics.checkNotNull(interfaceC1433380nIL);
        return interfaceC1433380nIL;
    }

    @Override // X.InterfaceC1435410nLc
    public final String LIZ() {
        if (this.LIZLLL == null) {
            File dir = C1621630sBy.LJI().getDir("ttlive_effect_model", 0);
            Intrinsics.checkNotNullExpressionValue(dir, "getDir(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dir.getAbsolutePath());
            sb.append(File.separator);
            this.LIZLLL = StringBuilderCache.release(sb);
        }
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1435410nLc
    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    public LiveEffectBaseContext(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS881S0100000_50(this, 63));
    }

    @Override // X.InterfaceC1435410nLc
    public final void LIZIZ(InterfaceC1433380nIL service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZJ = service;
        if (LiveEffectSettings.LIVE_EFFECT_ENABLE_BEAUTY_OUTER_TEST.getValue().booleanValue()) {
            LJ().LJ().LJIIJ(this.LIZ);
        }
    }
}
