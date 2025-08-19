package X;

import com.ss.android.ugc.aweme.ml.impl.double_back.SmartBackExitConfig;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1346, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1346 extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int C = 0;
    public float A;
    public int B;
    public boolean e;
    public SmartBackExitConfig f;
    public int g;
    public long h;
    public int i;
    public boolean j;
    public long k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public long f4059m;
    public long n;
    public long o;
    public float p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4060t;
    public long u;
    public long v;
    public long w;
    public final List<Long> x;
    public final List<Boolean> y;
    public List<Long> z;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        if (this.f != null) {
            return !r0.getDisable();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        smartOutputData.LIZLLL(Long.valueOf(this.v), "final_gap_time");
        return smartOutputData;
    }

    public AnonymousClass1346() {
        super("smart_back_exit_service");
        this.g = 1;
        this.h = 1000L;
        this.i = 5;
        this.j = true;
        this.k = 2000L;
        this.l = 1.0f;
        this.n = 500L;
        this.o = 1500L;
        this.p = 0.5f;
        this.q = 1000L;
        this.s = 500L;
        this.u = 100L;
        this.v = 1000L;
        this.w = 1000L;
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(int r15) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1346.LJIILJJIL(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[LOOP:0: B:30:0x008c->B:32:0x0096, LOOP_END] */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r11, X.C19948512ue r12) {
        /*
            r10 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "click_back_quit"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L78
            r4 = 0
            if (r12 == 0) goto L9f
            java.lang.String r0 = "is_quit"
            java.lang.Boolean r0 = r12.LIZLLL(r0)
            if (r0 == 0) goto L9f
            boolean r9 = r0.booleanValue()
        L1c:
            java.lang.String r0 = "time_gap"
            long r7 = r12.LJII(r0)
        L22:
            long r2 = java.lang.System.currentTimeMillis()
            java.util.List<java.lang.Long> r1 = r10.x
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            java.util.List<java.lang.Boolean> r1 = r10.y
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            java.util.List<java.lang.Long> r0 = r10.x
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            r0 = 30
            if (r1 <= r0) goto L56
            java.util.List<java.lang.Long> r0 = r10.x
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r4)
            java.util.List<java.lang.Boolean> r0 = r10.y
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.remove(r4)
        L56:
            boolean r0 = r10.f4060t
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L72
            if (r9 != 0) goto L9c
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto L72
            r1 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L72
            int r0 = r10.B
            int r0 = r0 + 1
            r10.B = r0
            r10.LJIILJJIL(r3)
        L72:
            boolean r0 = r10.j
            if (r0 == 0) goto L79
            if (r9 != 0) goto L79
        L78:
            return
        L79:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 < 0) goto L78
            long r1 = r10.k
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 > 0) goto L78
            java.util.List<java.lang.Long> r1 = r10.z
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            r1.add(r0)
        L8c:
            java.util.List<java.lang.Long> r0 = r10.z
            int r1 = r0.size()
            int r0 = r10.i
            if (r1 <= r0) goto La6
            java.util.List<java.lang.Long> r0 = r10.z
            r0.remove(r4)
            goto L8c
        L9c:
            r10.B = r4
            goto L72
        L9f:
            r9 = 0
            if (r12 != 0) goto L1c
            r7 = -1
            goto L22
        La6:
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.util.List<java.lang.Long> r0 = r10.z
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "his_back_gap"
            X.C199926134f.LJIILIIL(r0, r1)
            r10.LJIILJJIL(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1346.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
