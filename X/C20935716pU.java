package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20935716pU {
    public final IRoom LIZ;

    public C20935716pU(IRoom iRoom) {
        this.LIZ = iRoom;
    }

    public static void LIZJ(String choice) {
        String str;
        Intrinsics.checkNotNullParameter(choice, "choice");
        HashMap map = new HashMap();
        map.put("pop_type", "pk_room");
        map.put("pop_choice", choice);
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && c20905416kbLJJJJL.LJFF()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_oncemore", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_end_choice", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ(String type) {
        String strLIZLLL;
        long jLJFF;
        InterfaceC20946916rI interfaceC20946916rILJJIL;
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put("request_page", type);
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        C20982116wy c20982116wyLIZIZ = null;
        if (c20903316kGLJJJJIZL != null) {
            strLIZLLL = c20903316kGLJJJJIZL.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            jLJFF = 0;
        }
        map.put("pk_description", "routine");
        map.put("pk_activity_type", "");
        map.put("match_type", "single");
        map.put("anchor_connect_status", "0");
        map.put("source", "restart");
        map.put("room_status", "live");
        map.put("is_reinvite", ProfileManager.VERSION);
        if (C20901916k2.LJJIL() != null && (interfaceC20946916rILJJIL = C20901916k2.LJJIL()) != null && interfaceC20946916rILJJIL.LIZIZ() != null) {
            InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL2 != null) {
                c20982116wyLIZIZ = interfaceC20946916rILJJIL2.LIZIZ();
            }
            Intrinsics.checkNotNull(c20982116wyLIZIZ);
            c20982116wyLIZIZ.LIZ(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
        c20935816pV.LJ(strLIZLLL);
        c20935816pV.LIZLLL(jLJFF);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r4) {
        /*
            java.lang.String r1 = "window"
            java.lang.String r0 = "choice"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "pop_type"
            r2.put(r0, r1)
            java.lang.String r0 = "pop_choice"
            r2.put(r0, r4)
            X.16kb r0 = X.C20901916k2.LJJJJL()
            if (r0 == 0) goto Le7
            boolean r1 = r0.LJFF()
            r0 = 1
            if (r1 != r0) goto Le7
            java.lang.String r1 = "1"
        L25:
            java.lang.String r0 = "is_oncemore"
            r2.put(r0, r1)
            X.16kG r0 = X.C20901916k2.LJJJJIZL()
            r3 = 0
            if (r0 == 0) goto Le4
            java.lang.String r0 = r0.LIZLLL()
        L35:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "right_user_id"
            r2.put(r0, r1)
            X.16lg r1 = X.C20901916k2.LJJJJ()
            if (r1 == 0) goto Le0
            X.16oe r0 = r1.Ov0()
            r0.getClass()
            boolean r0 = r0 instanceof X.C20959516tK
            if (r0 == 0) goto Ld1
            java.lang.String r1 = "time_out"
        L51:
            java.lang.String r0 = "end_type"
            r2.put(r0, r1)
            X.16kG r0 = X.C20901916k2.LJJJJIZL()
            if (r0 == 0) goto L64
            int r0 = r0.LIZ()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L64:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "pk_time"
            r2.put(r0, r1)
            long r3 = java.lang.System.currentTimeMillis()
            X.16kb r0 = X.C20901916k2.LJJJJL()
            if (r0 == 0) goto Lce
            long r0 = r0.LJIIIZ()
        L7b:
            long r3 = r3 - r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 / r0
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "connection_time"
            r2.put(r0, r1)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.PAGE_SOURCE_LOG
            r2.LIZIZ(r0)
            X.C20903916kM.LIZIZ(r2)
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto Leb
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_end_choice"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        Lce:
            r0 = 0
            goto L7b
        Ld1:
            X.16oe r0 = r1.Ov0()
            r0.getClass()
            boolean r0 = r0 instanceof X.C20959416tJ
            if (r0 == 0) goto Le0
            java.lang.String r1 = "disconnect"
            goto L51
        Le0:
            java.lang.String r1 = "in_advance"
            goto L51
        Le4:
            r0 = r3
            goto L35
        Le7:
            java.lang.String r1 = "0"
            goto L25
        Leb:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20935716pU.LIZIZ(java.lang.String):void");
    }
}
