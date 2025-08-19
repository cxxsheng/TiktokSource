package X;

import X.InterfaceC377530EkO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable;
import com.ss.android.ugc.aweme.localize.storage.LocalizeConflictStrategy;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ekf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377700Ekf<V extends InterfaceC377530EkO> implements InterfaceC378580Em5<V> {
    public final Class<V> LIZ;

    public final InterfaceC377620EkX<V> LJI() {
        return C376900EjN.LIZ(this.LIZ).LIZLLL();
    }

    public C377700Ekf(Class<V> entityClass) {
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        this.LIZ = entityClass;
    }

    public final C378090ElI<Unit> LJFF(C377860Ekv c377860Ekv) {
        List<String> listLIZIZ;
        List<String> list;
        List<String> list2;
        String str = c377860Ekv.LIZ;
        C377740Ekj c377740EkjLIZ = OutAbilityKt.LIZIZ().LIZ();
        if (str.length() != 0 || c377740EkjLIZ.LIZ()) {
            String strLIZ = C376910EjO.LIZ(this.LIZ);
            Map<String, List<String>> mapLIZJ = c377740EkjLIZ.LIZJ();
            if (mapLIZJ == null) {
                mapLIZJ = MapsKt__MapsKt.emptyMap();
            }
            if ((strLIZ.length() <= 0 || (((list = mapLIZJ.get(strLIZ)) == null || !list.contains("all")) && ((list2 = mapLIZJ.get(strLIZ)) == null || !list2.contains(str)))) && ((listLIZIZ = c377740EkjLIZ.LIZIZ()) == null || !listLIZIZ.contains(str))) {
                return null;
            }
        }
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(C376910EjO.LIZ(this.LIZ));
        C377000EjX c377000EjX = C377000EjX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept write ");
        sb.append(C376910EjO.LIZ(this.LIZ));
        sb.append(" from:");
        sb.append(c377860Ekv.LIZ);
        interfaceC377340Ek5LIZLLL.LIZ(c377000EjX, StringBuilderCache.release(sb));
        return C377370Ek8.LIZ(new LocalizeException("disable write", 8));
    }

    @Override // X.InterfaceC378580Em5
    public final LocalizeRunnable LIZLLL(C377860Ekv param, C376670Ej0 condition) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return new LocalizeRunnable(new ALambdaS282S0300000_8((C377700Ekf) this, (C377700Ekf<InterfaceC377530EkO>) param, (C377860Ekv) condition, (AbstractC376660Eiz) 45));
    }

    @Override // X.InterfaceC378580Em5
    public final LocalizeRunnable LIZ(C377860Ekv param, List items, LocalizeConflictStrategy strategy) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new LocalizeRunnable(new ALambdaS129S0400000_8((C377700Ekf) this, (C377700Ekf<InterfaceC377530EkO>) param, (C377860Ekv) strategy, (LocalizeConflictStrategy) items, (List<InterfaceC377530EkO>) 7));
    }

    @Override // X.InterfaceC378580Em5
    public final LocalizeRunnable LIZIZ(C377860Ekv param, AbstractC377830Eks condition, C377910El0 columnValue) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(columnValue, "columnValue");
        return new LocalizeRunnable(new ALambdaS129S0400000_8((C377700Ekf) this, (C377700Ekf<InterfaceC377530EkO>) param, (C377860Ekv) columnValue, (C377910El0) condition, (AbstractC377830Eks) 9));
    }

    @Override // X.InterfaceC378580Em5
    public final LocalizeRunnable LIZJ(C377860Ekv param, C376310EiQ condition, Function1 modifier) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        return new LocalizeRunnable(new ALambdaS129S0400000_8((C377700Ekf) this, (C377700Ekf<InterfaceC377530EkO>) param, (C377860Ekv) condition, (AbstractC377830Eks) modifier, (Function1<InterfaceC377530EkO, Unit>) 6));
    }

    @Override // X.InterfaceC378580Em5
    public final LocalizeRunnable LJ(C377860Ekv param, List items, InterfaceC377890Eky handler) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new LocalizeRunnable(new ALambdaS129S0400000_8((C377700Ekf) this, (C377700Ekf<InterfaceC377530EkO>) param, (C377860Ekv) items, (List<InterfaceC377530EkO>) handler, (InterfaceC377890Eky<InterfaceC377530EkO>) 8));
    }
}
