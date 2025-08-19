package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.network.workflow.InspectorHolder;
import com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit;
import com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241860iJR {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static Map LIZ(NetTrafficEvent netTrafficEvent) {
        try {
            C1242330iKC c1242330iKC = InspectorHolder.LIZIZ;
            if (c1242330iKC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protector");
            }
            NetTrafficWorkUnit netTrafficWorkUnit = new NetTrafficWorkUnit(c1242330iKC, netTrafficEvent, "protection");
            Iterator<C1242330iKC> it = c1242330iKC.LIZ.iterator();
            while (it.hasNext() && !netTrafficWorkUnit.LIZLLL(it.next())) {
            }
            return netTrafficWorkUnit.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NetworkTrafficManager", "protectEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return MapsKt__MapsKt.emptyMap();
        }
    }
}
