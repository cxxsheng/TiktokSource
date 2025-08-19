package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07NN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NN {
    public static final C07PA LIZJ(IRoom iRoom) {
        if (iRoom == null) {
            return C07PC.LJII();
        }
        return LIZ(iRoom.getRoomId(), iRoom);
    }

    public static final C07PA LIZIZ(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        ScopeManager.LIZ.getClass();
        C07PA c07pa = (C07PA) ScopeManager.LJFF(scope, C07PA.class);
        if (c07pa == null) {
            return C07PC.LJI(null);
        }
        return c07pa;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5 A[PHI: r4
      0x00e5: PHI (r4v4 X.05s7) = (r4v1 X.05s7), (r4v6 X.05s7) binds: [B:40:0x00e3, B:27:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C07PA LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07NN.LIZLLL(com.bytedance.ies.sdk.widgets.DataCenter):X.07PA");
    }

    public static final C07PA LIZ(long j, IRoom iRoom) {
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1530005s7 interfaceC1530005s72;
        LinkedHashMap<String, IPaidScope> linkedHashMap = C07PC.LIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, IPaidScope> entry : linkedHashMap.entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) String.valueOf(j), false, 2, (Object) null)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull(MapsKt___MapsKt.toList(linkedHashMap2));
        if (pair != null && (interfaceC1530005s72 = (InterfaceC1530005s7) pair.getSecond()) != null) {
            ScopeManager.LIZ.getClass();
            C07PA c07pa = (C07PA) ScopeManager.LJFF(interfaceC1530005s72, C07PA.class);
            if (c07pa != null) {
                return c07pa;
            }
        }
        Map<String, IPaidScope> map = C07PC.LIZIZ;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry2.getKey(), (CharSequence) String.valueOf(j), false, 2, (Object) null)) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(linkedHashMap3);
        if (entryLIZIZ != null && (interfaceC1530005s7 = (InterfaceC1530005s7) entryLIZIZ.getValue()) != null) {
            ScopeManager.LIZ.getClass();
            C07PA c07pa2 = (C07PA) ScopeManager.LJFF(interfaceC1530005s7, C07PA.class);
            if (c07pa2 != null) {
                return c07pa2;
            }
        }
        if (!C07NO.LIZ.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPaidManagerService by id:");
            sb.append(j);
            sb.append(" return default service");
            ALogger.d("PaidScopeUtil", StringBuilderCache.release(sb));
        }
        return C07PC.LJI(iRoom);
    }
}
