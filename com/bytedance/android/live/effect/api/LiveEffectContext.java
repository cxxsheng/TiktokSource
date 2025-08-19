package com.bytedance.android.live.effect.api;

import X.C1407610mcm;
import X.C1431860nFt;
import X.C1433790nJ0;
import X.C1434340nJt;
import X.C1435400nLb;
import X.C1435420nLd;
import X.C1436040nMd;
import X.C1436560nNT;
import X.C1765670vwI;
import X.InterfaceC1407620mcn;
import X.InterfaceC1432320nGd;
import X.InterfaceC1433310nIE;
import X.InterfaceC1433380nIL;
import X.InterfaceC1435410nLc;
import X.InterfaceC212618182j;
import X.InterfaceC937260aO9;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.network.CommodityNoFilterApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveEffectContext {
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C1431860nFt.LJIIIIZZ, "beauty", C1431860nFt.LIZ, C1431860nFt.LJIIJ, "livebody", C1431860nFt.LIZJ});
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public Boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @JvmStatic
    public static final LiveEffectContext LJIIIZ(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        return C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type);
    }

    public final ILiveEffectComposerManager LIZ() {
        return LIZJ().LIZJ();
    }

    public final InterfaceC1435410nLc LIZJ() {
        return (InterfaceC1435410nLc) this.LJ.getValue();
    }

    public final EffectManager LIZLLL() {
        return (EffectManager) this.LIZLLL.getValue();
    }

    public final boolean LJ() {
        return LIZJ().LIZLLL();
    }

    public final String LJFF() {
        return LIZJ().LIZ();
    }

    public final InterfaceC1433380nIL LJII() {
        return LIZJ().hostService();
    }

    public final InterfaceC1433310nIE LIZIZ() {
        LiveEffectContextFactoryDelegate$Type type = this.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        EnumMap enumMap = (EnumMap) C1435420nLd.LIZIZ;
        if (!enumMap.containsKey(type) || enumMap.get(type) == null) {
            enumMap.put((EnumMap) type, (LiveEffectContextFactoryDelegate$Type) new C1433790nJ0(type));
        }
        Object obj = enumMap.get(type);
        Intrinsics.checkNotNull(obj);
        return (InterfaceC1433310nIE) obj;
    }

    public final void LJIIIIZZ(InterfaceC1433380nIL service) {
        Intrinsics.checkNotNullParameter(service, "service");
        LIZJ().LIZIZ(service);
    }

    public final ResourceFinder LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InterfaceC937260aO9 interfaceC937260aO9 = (InterfaceC937260aO9) ServiceManager.LIZIZ.get(ResourceFinder.class);
            if (interfaceC937260aO9 != null) {
                ResourceFinder resourceFinderLIZ = interfaceC937260aO9.LIZ();
                if (resourceFinderLIZ != null) {
                    return resourceFinderLIZ;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.api.liv623", "gres2fin5", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZLLL();
        return new C1765670vwI();
    }

    public LiveEffectContext(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZJ = true;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 464));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 462));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 463));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(272));
    }

    public final void LJIIJ(final boolean z, final boolean z2, C1407610mcm callback) {
        int i;
        boolean z3;
        Object next;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ALogger.d("COMMODITY_NO_FILTER", new InterfaceC212618182j() { // from class: X.0Fqz
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify commodity no filter status, hasCommodity: ");
                sb.append(z);
                sb.append(", isNoFilterEnable: ");
                sb.append(z2);
                return StringBuilderCache.release(sb);
            }
        });
        Boolean bool = this.LIZIZ;
        if (bool != null && Intrinsics.areEqual(bool, Boolean.valueOf(z2))) {
            callback.LIZ.onSuccess();
        } else {
            this.LIZIZ = Boolean.valueOf(z2);
            InterfaceC1432320nGd.LJJJIL.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, Boolean.valueOf(z2));
            CommodityNoFilterApi commodityNoFilterApi = (CommodityNoFilterApi) LiveClient.get().getService(CommodityNoFilterApi.class);
            if (z2) {
                i = 2;
            } else {
                i = 1;
            }
            commodityNoFilterApi.updateSetting(4, i).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((InterfaceC1407620mcn) callback, 790), 353), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, callback, 92), 353));
        }
        C1436040nMd c1436040nMd = C1436040nMd.LIZ;
        Boolean boolLIZIZ = c1436040nMd.getValue().LIZIZ();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool2)) {
            C1436560nNT<Boolean> c1436560nNT = InterfaceC1432320nGd.LJJJJI;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            if (z2 && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, Boolean.valueOf(z3));
            if (!Intrinsics.areEqual(c1436040nMd.getValue().LIZ(), bool2) && z2 && z) {
                String effectId = LIZIZ().LJIIIZ().LIZ();
                if (!Intrinsics.areEqual(effectId, "") && LIZ().LLLZLL(effectId, "Foundation_ALL") != null) {
                    C1434340nJt c1434340nJtLIZIZ = LIZIZ().LIZIZ();
                    c1434340nJtLIZIZ.getClass();
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                    Iterator it = ((CopyOnWriteArrayList) c1434340nJtLIZIZ.LIZJ).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Sticker) next).getEffectId(), effectId)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Sticker sticker = (Sticker) next;
                    if (sticker != null) {
                        LIZ().LLLZIL(C1431860nFt.LJIIIIZZ, sticker, "Foundation_ALL", 0.8f, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                    }
                }
            }
            ALogger.d("COMMODITY_NO_FILTER", new InterfaceC212618182j() { // from class: X.0Fr0
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    boolean z4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set value for commodity no filter mode: ");
                    if (z2 && z) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sb.append(z4);
                    return StringBuilderCache.release(sb);
                }
            });
            LIZ().LLLZ("LiveEffectContext_setNoFilterValue");
        }
        LJII().LIZ(true);
    }
}
