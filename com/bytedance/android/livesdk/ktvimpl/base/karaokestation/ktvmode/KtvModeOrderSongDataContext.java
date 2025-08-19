package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode;

import X.C1627510sLS;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class KtvModeOrderSongDataContext extends C1627510sLS {
    public static final Companion f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public static final class Companion {
        @JvmStatic
        public static KtvModeOrderSongDataContext LIZLLL() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(KtvModeOrderSongDataContext$Companion$getDataContext$1.INSTANCE);
            if (c1627510sLSLJFF instanceof KtvModeOrderSongDataContext) {
                return (KtvModeOrderSongDataContext) c1627510sLSLJFF;
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655010Pfs LIZ() {
            InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1;
            KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk1 = ktvModeOrderSongDataContextLIZLLL.Zk1()) != null) {
                return interfaceC1702406epZk1.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC271390Ada LIZIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvModeOrderSongDataContextLIZLLL.b.LIZ(ktvModeOrderSongDataContextLIZLLL, KtvModeOrderSongDataContext.g[0])) != null) {
                return (InterfaceC271390Ada) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655600Pgp LIZJ() {
            InterfaceC1702506eq interfaceC1702506eq;
            KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvModeOrderSongDataContextLIZLLL.d.LIZ(ktvModeOrderSongDataContextLIZLLL, KtvModeOrderSongDataContext.g[2])) != null) {
                return (InterfaceC655600Pgp) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC659110PmU LJ() {
            InterfaceC1702506eq interfaceC1702506eq;
            KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvModeOrderSongDataContextLIZLLL.e.LIZ(ktvModeOrderSongDataContextLIZLLL, KtvModeOrderSongDataContext.g[3])) != null) {
                return (InterfaceC659110PmU) interfaceC1702506eq.getValue();
            }
            return null;
        }
    }

    public final InterfaceC1702406ep<InterfaceC655010Pfs> Zk1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KtvModeOrderSongDataContext.class, "commonOrderSongViewModel", "getCommonOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(KtvModeOrderSongDataContext.class, "businessOrderSongViewModel", "getBusinessOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(KtvModeOrderSongDataContext.class, "commonSearchViewModel", "getCommonSearchViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(KtvModeOrderSongDataContext.class, "ktvDressViewModel", "getKtvDressViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new Companion();
    }
}
