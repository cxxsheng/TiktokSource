package com.bytedance.android.live.soloktv.karaokestation;

import X.C1627510sLS;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1702506eq;
import X.InterfaceC270890Acm;
import X.InterfaceC271390Ada;
import X.InterfaceC655600Pgp;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class SoloKtvOrderSongDataContext extends C1627510sLS {
    public static final Companion e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public static final class Companion {
        @JvmStatic
        public static SoloKtvOrderSongDataContext LIZLLL() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(SoloKtvOrderSongDataContext$Companion$getDataContext$1.INSTANCE);
            if (c1627510sLSLJFF instanceof SoloKtvOrderSongDataContext) {
                return (SoloKtvOrderSongDataContext) c1627510sLSLJFF;
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC270890Acm LIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            SoloKtvOrderSongDataContext soloKtvOrderSongDataContextLIZLLL = LIZLLL();
            if (soloKtvOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) soloKtvOrderSongDataContextLIZLLL.c.LIZ(soloKtvOrderSongDataContextLIZLLL, SoloKtvOrderSongDataContext.f[1])) != null) {
                return (InterfaceC270890Acm) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC271390Ada LIZIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            SoloKtvOrderSongDataContext soloKtvOrderSongDataContextLIZLLL = LIZLLL();
            if (soloKtvOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) soloKtvOrderSongDataContextLIZLLL.b.LIZ(soloKtvOrderSongDataContextLIZLLL, SoloKtvOrderSongDataContext.f[0])) != null) {
                return (InterfaceC271390Ada) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655600Pgp LIZJ() {
            InterfaceC1702506eq interfaceC1702506eq;
            SoloKtvOrderSongDataContext soloKtvOrderSongDataContextLIZLLL = LIZLLL();
            if (soloKtvOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) soloKtvOrderSongDataContextLIZLLL.d.LIZ(soloKtvOrderSongDataContextLIZLLL, SoloKtvOrderSongDataContext.f[2])) != null) {
                return (InterfaceC655600Pgp) interfaceC1702506eq.getValue();
            }
            return null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SoloKtvOrderSongDataContext.class, "commonOrderSongViewModel", "getCommonOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SoloKtvOrderSongDataContext.class, "businessOrderSongViewModel", "getBusinessOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SoloKtvOrderSongDataContext.class, "commonSearchViewModel", "getCommonSearchViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        e = new Companion();
    }
}
