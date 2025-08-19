package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148750ftG {
    public static final void LIZIZ(C1148680ft9 c1148680ft9, String key, String value) {
        Intrinsics.checkNotNullParameter(c1148680ft9, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        c1148680ft9.LIZ(key, value);
    }

    public static final void LIZ(C21177617nP c21177617nP, String eventName, Function1 eventPropertyBuilder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventPropertyBuilder, "eventPropertyBuilder");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        if (c21177617nP != null) {
            new C1148680ft9(c1148580fsz.LIZ).LIZ("_exchange_session_id", c21177617nP.LJII);
        }
        eventPropertyBuilder.invoke(new C1148680ft9(c1148580fsz.LIZ));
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
