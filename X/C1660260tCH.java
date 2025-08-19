package X;

import com.bytedance.android.chainlog.ChainLogLevel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660260tCH {
    public static C1664430tJ0 LIZ(InterfaceC1660280tCJ buildHChainLog, String what) {
        ChainLogLevel level = ChainLogLevel.DEBUG;
        Intrinsics.checkNotNullParameter(buildHChainLog, "$this$buildHChainLog");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(level, "level");
        String where = ((InterfaceC1660310tCM) buildHChainLog).getTag();
        Intrinsics.checkNotNullParameter(where, "where");
        InterfaceC1664450tJ2 interfaceC1664450tJ2 = C1660270tCI.LIZ;
        if (interfaceC1664450tJ2 == null) {
            interfaceC1664450tJ2 = C1660270tCI.LIZIZ;
        }
        C1664430tJ0 c1664430tJ0LIZ = C1657840t8N.LIZ(level, where, what, interfaceC1664450tJ2);
        C1657430t7i c1657430t7iLJJII = buildHChainLog.LJJII();
        if (c1657430t7iLJJII != null) {
            C1661370tE4.LIZ(c1657430t7iLJJII, c1664430tJ0LIZ);
        }
        return c1664430tJ0LIZ;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0t7e, X.0t7i, java.lang.Object] */
    public static final C1657430t7i LIZIZ(final String module, InterfaceC1661380tE5 interfaceC1661380tE5, final Function1<? super C1664430tJ0, Unit> function1) {
        Intrinsics.checkNotNullParameter(module, "module");
        ?? r2 = new AbstractC1657390t7e(module, function1) { // from class: X.0t7i
            public final String LIZIZ;
            public final Function1<C1664430tJ0, Unit> LIZJ;

            @Override // X.InterfaceC1661390tE6
            public final String getModule() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1661380tE5
            public final void LIZ(C1664430tJ0 builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                Function1<C1664430tJ0, Unit> function12 = this.LIZJ;
                if (function12 != null) {
                    function12.invoke(builder);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(module, "module");
                this.LIZIZ = module;
                this.LIZJ = function1;
            }
        };
        InterfaceC1661380tE5 parentNode = interfaceC1661380tE5;
        while (true) {
            if (parentNode != null) {
                if (Intrinsics.areEqual(parentNode, (Object) r2)) {
                    if (C1660320tCN.LIZ) {
                        throw new IllegalStateException("ChainLogNode check circular failed!");
                    }
                } else {
                    parentNode = parentNode.getParentNode();
                }
            } else {
                r2.LIZ = interfaceC1661380tE5;
                break;
            }
        }
        return r2;
    }
}
