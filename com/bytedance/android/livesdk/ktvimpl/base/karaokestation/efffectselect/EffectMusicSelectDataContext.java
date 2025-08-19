package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.efffectselect;

import X.C1627510sLS;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1702506eq;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class EffectMusicSelectDataContext extends C1627510sLS {
    public static final Companion f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public static final class Companion {
        @JvmStatic
        public static EffectMusicSelectDataContext LIZJ() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(EffectMusicSelectDataContext$Companion$getDataContext$1.INSTANCE);
            if (c1627510sLSLJFF instanceof EffectMusicSelectDataContext) {
                return (EffectMusicSelectDataContext) c1627510sLSLJFF;
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655010Pfs LIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            EffectMusicSelectDataContext effectMusicSelectDataContextLIZJ = LIZJ();
            if (effectMusicSelectDataContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) effectMusicSelectDataContextLIZJ.c.LIZ(effectMusicSelectDataContextLIZJ, EffectMusicSelectDataContext.g[1])) != null) {
                return (InterfaceC655010Pfs) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC271390Ada LIZIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            EffectMusicSelectDataContext effectMusicSelectDataContextLIZJ = LIZJ();
            if (effectMusicSelectDataContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) effectMusicSelectDataContextLIZJ.b.LIZ(effectMusicSelectDataContextLIZJ, EffectMusicSelectDataContext.g[0])) != null) {
                return (InterfaceC271390Ada) interfaceC1702506eq.getValue();
            }
            return null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EffectMusicSelectDataContext.class, "commonOrderSongViewModel", "getCommonOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EffectMusicSelectDataContext.class, "businessOrderSongViewModel", "getBusinessOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EffectMusicSelectDataContext.class, "commonSearchViewModel", "getCommonSearchViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EffectMusicSelectDataContext.class, "ktvDressViewModel", "getKtvDressViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new Companion();
    }
}
