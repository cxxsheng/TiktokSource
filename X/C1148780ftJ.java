package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148780ftJ {
    public static final HashMap<Class<?>, InterfaceC1148790ftK<?>> LIZ = new HashMap<>();

    public static void LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1148580fsz c1148580fsz = new C1148580fsz();
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZJ(String eventName, Map extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(extra);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ(Map map, Set set, Class cls) {
        LogCommon logCommon;
        InterfaceC1148790ftK<?> interfaceC1148790ftK = LIZ.get(cls);
        if (interfaceC1148790ftK != null) {
            interfaceC1148790ftK.filter(map);
            return;
        }
        if (Intrinsics.areEqual(cls, IRoom.class)) {
            logCommon = LogCommon.ROOM;
        } else {
            if (Intrinsics.areEqual(cls, C274780Aj3.class)) {
                logCommon = LogCommon.PAGE_SOURCE_LOG;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unidentified filter class ");
            sb.append(cls);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (logCommon != null) {
            set.add(logCommon);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unidentified filter class ");
        sb2.append(cls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static void LIZLLL(String eventName, Map map, Class... logClasses) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logClasses, "logClasses");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Class cls : logClasses) {
            LIZ(linkedHashMap, linkedHashSet, cls);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            c20936016pX.LIZIZ((LogCommon) it.next());
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
