package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.175z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210164175z implements InterfaceC210114174b {
    public final InterfaceC20901816k1 LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public Long LIZLLL;
    public int LJ;
    public C210163175y LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final void LJ() {
        this.LIZLLL = Long.valueOf(System.currentTimeMillis());
        this.LJII = true;
    }

    @Override // X.InterfaceC210114174b
    public final long LIZ() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZJ;
        Long l = this.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        return j + (jCurrentTimeMillis - jLongValue);
    }

    public final void LIZJ() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZJ;
        Long l = this.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        this.LIZJ = j + RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - jLongValue, 0L);
        this.LIZLLL = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r12 = this;
            boolean r0 = r12.LJII
            if (r0 != 0) goto L5
            return
        L5:
            X.175y r0 = r12.LJFF
            r4 = 0
            if (r0 == 0) goto L6d
            int r8 = r0.LIZ
            int r9 = r0.LIZIZ
            java.lang.String r10 = r0.LIZJ
            if (r10 != 0) goto L14
        L12:
            java.lang.String r10 = ""
        L14:
            long r0 = r12.LIZJ
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            int r2 = r12.LJ
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r4)
            boolean r4 = r12.LJIIIIZZ
            X.0fsz r6 = new X.0fsz
            r6.<init>()
            X.16k1 r7 = r12.LIZ
            java.lang.String r11 = r12.LIZIZ
            X.AnonymousClass1760.LIZJ(r6, r7, r8, r9, r10, r11)
            X.0ft9 r3 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r2 = r6.LIZ
            r3.<init>(r2)
            java.lang.String r2 = "show_time"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LIZ(r2, r0)
            java.lang.String r1 = "refresh_times"
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r3.LIZ(r1, r0)
            if (r4 == 0) goto L6a
            java.lang.String r1 = "1"
        L4a:
            java.lang.String r0 = "is_switch"
            r3.LIZ(r0, r1)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto L70
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r6.LIZ
            java.util.List<java.lang.Object> r1 = r6.LIZIZ
            java.lang.String r0 = "livesdk_connection_invite_banner_close"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L6a:
            java.lang.String r1 = "0"
            goto L4a
        L6d:
            r8 = 0
            r9 = 0
            goto L12
        L70:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210164175z.LIZIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r11) {
        /*
            r10 = this;
            boolean r0 = r10.LJI
            if (r0 != 0) goto L49
            if (r11 <= 0) goto L49
            r0 = 1
            r10.LJI = r0
            X.175y r0 = r10.LJFF
            r7 = 0
            if (r0 == 0) goto L3f
            int r6 = r0.LIZ
            int r7 = r0.LIZIZ
            java.lang.String r8 = r0.LIZJ
            if (r8 != 0) goto L18
        L16:
            java.lang.String r8 = ""
        L18:
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.16k1 r5 = r10.LIZ
            java.lang.String r9 = r10.LIZIZ
            X.AnonymousClass1760.LIZJ(r4, r5, r6, r7, r8, r9)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto L41
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_connection_anchor_list_slide"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L3f:
            r6 = 0
            goto L16
        L41:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210164175z.LIZLLL(int):void");
    }

    public final void LJFF(C210163175y listExtraInfo) {
        String str;
        Intrinsics.checkNotNullParameter(listExtraInfo, "listExtraInfo");
        C210163175y c210163175y = this.LJFF;
        if (c210163175y != null) {
            str = c210163175y.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, listExtraInfo.LIZJ)) {
            this.LJI = false;
        }
        this.LJFF = listExtraInfo;
        if (listExtraInfo.LIZLLL) {
            this.LJ++;
            int i = listExtraInfo.LIZ;
            int i2 = listExtraInfo.LIZIZ;
            String str2 = listExtraInfo.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            AnonymousClass1760.LIZJ(c1148580fsz, this.LIZ, i, i2, str2, this.LIZIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite_banner_refresh", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public C210164175z(InterfaceC20901816k1 interfaceC20901816k1, String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = page;
        this.LJ = -1;
    }
}
