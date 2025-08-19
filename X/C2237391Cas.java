package X;

import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237391Cas {
    public String LIZ;
    public String LIZIZ;
    public C1695330u6q LIZJ;
    public Aweme LIZLLL;
    public String LJ;
    public String LJFF;

    public final void LJII() {
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, false);
        c2237421CavLIZIZ.getClass();
        if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJIIIIZZ == 0) {
            c2237421CavLIZIZ.LJIIIIZZ = System.currentTimeMillis();
        }
    }

    public final void LJIIJ() {
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, false);
        c2237421CavLIZIZ.getClass();
        if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJIIIZ == 0) {
            c2237421CavLIZIZ.LJIIIZ = System.currentTimeMillis();
        }
    }

    public final void LJI(int i) {
        if (i == 1) {
            C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, false);
            c2237421CavLIZIZ.getClass();
            if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJIIJJI == 0) {
                c2237421CavLIZIZ.LJIIJJI = System.currentTimeMillis();
            }
            C2237401Cat.LJ(this.LIZJ, this.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(org.json.JSONObject r5, com.ss.android.ugc.aweme.payment.util.AdChargeMonitor.SuccessType r6) {
        /*
            r4 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = -1
            if (r6 == 0) goto L2f
            int[] r1 = X.C1AA8.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L2f
            r0 = 1
            if (r1 == r0) goto L2c
            r0 = 2
            if (r1 == r0) goto L2f
            r0 = 3
            if (r1 == r0) goto L29
            r0 = 4
            if (r1 != r0) goto L32
            java.lang.String r3 = "iaa_ad_close"
        L20:
            java.lang.String r2 = r4.LIZ
            r1 = 0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZLLL
            X.C1697090u9g.LJIILLIIL(r2, r3, r5, r1, r0)
            return
        L29:
            java.lang.String r3 = "iaa_ad_complete"
            goto L20
        L2c:
            java.lang.String r3 = "iaa_ad_success"
            goto L20
        L2f:
            java.lang.String r3 = "iaa_ad_show"
            goto L20
        L32:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2237391Cas.LIZJ(org.json.JSONObject, com.ss.android.ugc.aweme.payment.util.AdChargeMonitor$SuccessType):void");
    }

    public final void LJFF(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, z);
        c2237421CavLIZIZ.getClass();
        if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJI == 0) {
            c2237421CavLIZIZ.LJI = System.currentTimeMillis();
        }
        C2237401Cat.LIZLLL(this.LIZ, this.LIZJ, z);
    }

    public final void LJIIIIZZ(int i, String str) {
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, false);
        if (str == null) {
            str = "";
        }
        c2237421CavLIZIZ.getClass();
        if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJIIJ == 0) {
            c2237421CavLIZIZ.LJIIJ = System.currentTimeMillis();
            c2237421CavLIZIZ.LJIIL = i;
            c2237421CavLIZIZ.LJIILIIL = str;
        }
        C2237401Cat.LJ(this.LIZJ, this.LIZ);
    }

    public final void LIZ(Map logMap, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("parent_content_id", this.LJFF);
            jSONObject.put("aweme_id", this.LJ);
            jSONObject.put("enter_from", this.LIZ);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_preload", i);
            ExtensionsKt.putAll(jSONObject, logMap);
            C1697090u9g.LJIILLIIL(this.LIZ, "iaa_ad_load_start", jSONObject, false, this.LIZLLL);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.mon.PlayletADMonitor", "doMonitorAdLoadStartStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIIIZ(Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (z) {
            C2237421Cav c2237421CavLIZ = C2237401Cat.LIZ(this.LIZ, this.LJ, logMap, false);
            String str = this.LIZIZ;
            if (str == null) {
                str = "";
            }
            c2237421CavLIZ.getClass();
            C2237421Cav c2237421Cav = C2237401Cat.LIZIZ;
            if (!Intrinsics.areEqual(c2237421CavLIZ, c2237421Cav)) {
                c2237421CavLIZ.LIZ = str;
            }
            if (!Intrinsics.areEqual(c2237421CavLIZ, c2237421Cav)) {
                c2237421CavLIZ.LJ = true;
            }
            if (!Intrinsics.areEqual(c2237421CavLIZ, c2237421Cav) && c2237421CavLIZ.LJFF == 0) {
                c2237421CavLIZ.LJFF = System.currentTimeMillis();
                return;
            }
            return;
        }
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, false);
        c2237421CavLIZIZ.getClass();
        if (Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ)) {
            return;
        }
        c2237421CavLIZIZ.LJ = false;
    }

    public final void LIZIZ(int i, Boolean bool, Map<String, String> logMap) {
        int i2;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("parent_content_id", this.LJFF);
            jSONObject.put("aweme_id", this.LJ);
            jSONObject.put("enter_from", this.LIZ);
            if (bool != null) {
                if (bool.booleanValue()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("with_preload", i2);
            }
            jSONObject.put("status", i);
            ExtensionsKt.putAll(jSONObject, logMap);
            C1697090u9g.LJIILLIIL(this.LIZ, "iaa_ad_show_start", jSONObject, false, this.LIZLLL);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.mon.PlayletADMonitor", "doMonitorAdShowStartStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZLLL(String str, String str2, C1695330u6q c1695330u6q, String str3) {
        Object obj;
        Aweme aweme;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1695330u6q;
        String str4 = null;
        if (c1695330u6q != null) {
            obj = c1695330u6q.LJIL;
        } else {
            obj = null;
        }
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        this.LIZLLL = aweme;
        if (c1695330u6q != null) {
            str4 = c1695330u6q.LIZ;
        }
        this.LJ = str4;
        this.LJFF = str3;
    }

    public final void LJ(int i, String str, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C2237421Cav c2237421CavLIZIZ = C2237401Cat.LIZIZ(this.LIZ, this.LJ, z);
        if (str == null) {
            str = "";
        }
        c2237421CavLIZIZ.getClass();
        if (!Intrinsics.areEqual(c2237421CavLIZIZ, C2237401Cat.LIZIZ) && c2237421CavLIZIZ.LJII == 0) {
            c2237421CavLIZIZ.LJII = System.currentTimeMillis();
            c2237421CavLIZIZ.LJIIL = i;
            c2237421CavLIZIZ.LJIILIIL = str;
        }
        C2237401Cat.LIZLLL(this.LIZ, this.LIZJ, z);
    }
}
