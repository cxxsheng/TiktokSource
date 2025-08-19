package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642790sk6 implements C07VH {
    public final InterfaceC1642330sjM a;
    public final String b;
    public final String c;
    public final int d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1642790sk6(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = "livesdk_gift_transaction_param_error";
        this.c = "ttlive_gift_transaction_param_error";
        this.d = 1;
    }

    public final void LIZ(String errorParam, long j, SendGiftSource sendGiftFrom, Object problemInfo) {
        Intrinsics.checkNotNullParameter(errorParam, "errorParam");
        Intrinsics.checkNotNullParameter(sendGiftFrom, "sendGiftFrom");
        Intrinsics.checkNotNullParameter(problemInfo, "problemInfo");
        long id = this.a.k6().getId();
        String idString = this.a.m51().getIdString();
        String str = this.b;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("error_param", errorParam);
        c1148680ft9.LIZ("room_id", String.valueOf(id));
        c1148680ft9.LIZ("user_id", idString);
        c1148680ft9.LIZ("gift_id", String.valueOf(j));
        c1148680ft9.LIZ("send_gift_source", sendGiftFrom.getSourceName());
        c1148680ft9.LIZ(errorParam, problemInfo.toString());
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            String str2 = this.c;
            C1640980shB c1640980shB = new C1640980shB();
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            c1641780siT.LIZ(EventModule.LIVE_GIFT);
            c1641780siT.LIZJ(this.d);
            new C406200FpX(c1640980shB.LIZ).LIZ("error_param", errorParam);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
            c406200FpX.LIZ("room_id", Long.valueOf(id));
            c406200FpX.LIZ("user_id", idString);
            c406200FpX.LIZ("gift_id", String.valueOf(j));
            c406200FpX.LIZ("send_gift_source", sendGiftFrom.getSourceName());
            c406200FpX.LIZ(errorParam, problemInfo.toString());
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi(str2, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
