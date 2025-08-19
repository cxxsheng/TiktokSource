package X;

import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833420Wfx implements TimonSystem {
    public static final C833420Wfx LIZJ = new C833420Wfx();
    public static final List<AbstractC833410Wfw> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC833390Wfu() { // from class: X.0iQ3
        @Override // com.bytedance.timon.pipeline.TimonSystem
        public final String name() {
            return "FastPassSystem";
        }

        @Override // X.AbstractC833410Wfw, com.bytedance.timon.pipeline.TimonSystem
        public final boolean postInvoke(TimonEntity timonEntity) {
            C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
            if (!c1245740iPhLIZ.LJFF()) {
                return false;
            }
            C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
            if (c0itfLIZLLL != null) {
                C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                if (heliosEnvImpl.LJIIL.LJIJ().contains(Integer.valueOf(c1246130iQK.LIZ())) || HeliosEnvImpl.get().LJIIZILJ(c1246130iQK.LIZ())) {
                    return false;
                }
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
        }

        @Override // X.AbstractC833410Wfw, com.bytedance.timon.pipeline.TimonSystem
        public final boolean preInvoke(TimonEntity timonEntity) {
            C1245740iPh c1245740iPhLIZ = C1245740iPh.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(c1245740iPhLIZ, "HeliosEnv.get()");
            if (!c1245740iPhLIZ.LJFF()) {
                return false;
            }
            C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
            if (c0itfLIZLLL != null) {
                C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                if (heliosEnvImpl.LJIIL.LJIJ().contains(Integer.valueOf(c1246130iQK.LIZ())) || HeliosEnvImpl.get().LJIIZILJ(c1246130iQK.LIZ())) {
                    return false;
                }
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
        }
    });
    public static final Set<String> LIZIZ = new LinkedHashSet();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "FastPassSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return LIZIZ(timonEntity);
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return LIZIZ(timonEntity);
    }

    public static boolean LIZIZ(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            int iLIZ = ((C1246130iQK) c0itfLIZLLL).LIZ();
            List<AbstractC833410Wfw> list = LIZ;
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (AbstractC833410Wfw abstractC833410Wfw : list) {
                    if ((abstractC833410Wfw.LIZ().contains(-100) && !abstractC833410Wfw.preInvoke(timonEntity)) || (abstractC833410Wfw.LIZ().contains(Integer.valueOf(iLIZ)) && !abstractC833410Wfw.preInvoke(timonEntity))) {
                        z = true;
                        break;
                    }
                }
            }
            return !z;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }

    @JvmStatic
    public static final void LIZ(PermissionStatusSystem permissionStatusSystem, boolean z) {
        if (TMEnv.LIZ && LIZIZ.contains("PermissionStatus")) {
            StringBuilder sb = new StringBuilder("duplicate system added, please check ");
            List<AbstractC833410Wfw> list = LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC833410Wfw) it.next()).name());
            }
            sb.append(arrayList);
            throw new IllegalArgumentException(sb.toString());
        }
        LIZIZ.add("PermissionStatus");
        if (z) {
            LIZ.add(0, permissionStatusSystem);
        } else {
            LIZ.add(permissionStatusSystem);
        }
    }
}
