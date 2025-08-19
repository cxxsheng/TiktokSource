package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent;

import X.C1627510sLS;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class KtvComponentOrderSongDataContext extends C1627510sLS {
    public static final Companion f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public static final class Companion {
        @JvmStatic
        public static KtvComponentOrderSongDataContext LIZLLL() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(KtvComponentOrderSongDataContext$Companion$getDataContext$1.INSTANCE);
            if (c1627510sLSLJFF instanceof KtvComponentOrderSongDataContext) {
                return (KtvComponentOrderSongDataContext) c1627510sLSLJFF;
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655010Pfs LIZ() {
            InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1;
            KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk1 = ktvComponentOrderSongDataContextLIZLLL.Zk1()) != null) {
                return interfaceC1702406epZk1.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC271390Ada LIZIZ() {
            InterfaceC1702506eq interfaceC1702506eq;
            KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvComponentOrderSongDataContextLIZLLL.b.LIZ(ktvComponentOrderSongDataContextLIZLLL, KtvComponentOrderSongDataContext.g[0])) != null) {
                return (InterfaceC271390Ada) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @JvmStatic
        public static InterfaceC655600Pgp LIZJ() {
            InterfaceC1702506eq interfaceC1702506eq;
            KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = LIZLLL();
            if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) ktvComponentOrderSongDataContextLIZLLL.d.LIZ(ktvComponentOrderSongDataContextLIZLLL, KtvComponentOrderSongDataContext.g[2])) != null) {
                return (InterfaceC655600Pgp) interfaceC1702506eq.getValue();
            }
            return null;
        }
    }

    public final InterfaceC1702406ep<InterfaceC655010Pfs> Zk1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KtvComponentOrderSongDataContext.class, "commonOrderSongViewModel", "getCommonOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(KtvComponentOrderSongDataContext.class, "businessOrderSongViewModel", "getBusinessOrderSongViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(KtvComponentOrderSongDataContext.class, "commonSearchViewModel", "getCommonSearchViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(KtvComponentOrderSongDataContext.class, "ktvDressViewModel", "getKtvDressViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new Companion();
    }
}
