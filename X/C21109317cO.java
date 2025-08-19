package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* renamed from: X.17cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21109317cO<STATE extends MVIState<?>> {
    public final Set<BaseMVIDataStore<?>> LIZ;
    public final Map<Object, C21109417cP<?>> LIZIZ;
    public final C1651970syu<STATE> LIZJ;

    public final C21109417cP LIZIZ(InterfaceC21118217dp interfaceC21118217dp) {
        if (interfaceC21118217dp != null) {
            C21117117de c21117117de = (C21117117de) interfaceC21118217dp;
            C21109417cP<?> c21109417cP = this.LIZIZ.get(interfaceC21118217dp);
            if (!(c21109417cP instanceof C21109417cP)) {
                c21109417cP = null;
            }
            C21109417cP<?> c21109417cP2 = c21109417cP;
            if (c21109417cP2 == null) {
                return new C21109417cP(null, c21117117de.LIZ(), false);
            }
            return c21109417cP2;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.MVIDataPropertyImpl<DATA_STORE, T>");
    }

    public final void LIZ(InterfaceC21118217dp interfaceC21118217dp) {
        Set<BaseMVIDataStore<?>> set = this.LIZ;
        if (interfaceC21118217dp != null) {
            C21117117de c21117117de = (C21117117de) interfaceC21118217dp;
            if (set.contains(c21117117de.b)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Selecting property ");
            sb.append(interfaceC21118217dp);
            sb.append(" is not permitted: owner ");
            sb.append(c21117117de.b);
            sb.append(" is not in dataStores ");
            sb.append(this.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.MVIDataPropertyImpl<*, *>");
    }

    public final void LJ(InterfaceC21118217dp interfaceC21118217dp, Function2 function2) {
        Map<Object, C21109417cP<?>> map = this.LIZIZ;
        LIZ(interfaceC21118217dp);
        if (map.containsKey(interfaceC21118217dp)) {
            function2.invoke(this.LIZJ, LIZIZ(interfaceC21118217dp));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21109317cO(Set<? extends BaseMVIDataStore<?>> set, Map<Object, ? extends C21109417cP<?>> map, C1651970syu<STATE> c1651970syu) {
        this.LIZ = set;
        this.LIZIZ = map;
        this.LIZJ = c1651970syu;
    }

    public final void LIZLLL(InterfaceC21118217dp interfaceC21118217dp, InterfaceC21118217dp interfaceC21118217dp2, Function3 function3) {
        Map<Object, C21109417cP<?>> map = this.LIZIZ;
        LIZ(interfaceC21118217dp);
        if (!map.containsKey(interfaceC21118217dp)) {
            Map<Object, C21109417cP<?>> map2 = this.LIZIZ;
            LIZ(interfaceC21118217dp2);
            if (!map2.containsKey(interfaceC21118217dp2)) {
                return;
            }
        }
        function3.invoke(this.LIZJ, LIZIZ(interfaceC21118217dp), LIZIZ(interfaceC21118217dp2));
    }

    public final void LIZJ(InterfaceC21118217dp interfaceC21118217dp, InterfaceC21118217dp interfaceC21118217dp2, InterfaceC21118217dp interfaceC21118217dp3, Function4 function4) {
        Map<Object, C21109417cP<?>> map = this.LIZIZ;
        LIZ(interfaceC21118217dp);
        if (!map.containsKey(interfaceC21118217dp)) {
            Map<Object, C21109417cP<?>> map2 = this.LIZIZ;
            LIZ(interfaceC21118217dp2);
            if (!map2.containsKey(interfaceC21118217dp2)) {
                Map<Object, C21109417cP<?>> map3 = this.LIZIZ;
                LIZ(interfaceC21118217dp3);
                if (!map3.containsKey(interfaceC21118217dp3)) {
                    return;
                }
            }
        }
        function4.invoke(this.LIZJ, LIZIZ(interfaceC21118217dp), LIZIZ(interfaceC21118217dp2), LIZIZ(interfaceC21118217dp3));
    }
}
