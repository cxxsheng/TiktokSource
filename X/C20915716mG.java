package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20915716mG {
    public final InterfaceC20901816k1 LIZ;

    public C20915716mG(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZ(X.C20926616o1 r8) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20915716mG.LIZ(X.16o1):java.util.Map");
    }

    public final void LIZIZ(String eventName, Map logMap) {
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162704Zy<IBattleAttachedInfo> interfaceC1162704ZyGn;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(logMap);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        IBattleAttachedInfo value = null;
        if (interfaceC20901816k1 != null && (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k1.LLLLLLZZ()) != null && (interfaceC1162704ZyGn = interfaceC20893416ifLLLLLLZZ.Gn()) != null) {
            value = interfaceC1162704ZyGn.getValue();
        }
        C20948816rb.LJI(c1148680ft9, value);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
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
