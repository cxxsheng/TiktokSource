package X;

import android.app.Activity;
import com.bytedance.bdturing.BdTuringConfig;

/* renamed from: X.0WJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC825440WJn {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LJFF;
    public boolean LJII;
    public long LJIIJJI;
    public String LJIILIIL;
    public boolean LIZJ = true;
    public boolean LIZLLL = true;
    public String LJ = "";
    public String LJI = "";
    public int LJIIIIZZ = -1;
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIL = "";

    public abstract void LIZ(StringBuilder sb);

    public boolean LIZIZ() {
        return true;
    }

    public abstract int LIZLLL();

    public abstract String LJFF();

    public abstract int LJI();

    public abstract String LJIIIIZZ();

    public void LJIIIZ() {
        this.LIZ = true;
    }

    public boolean LJ() {
        return this.LIZ;
    }

    public static Activity LIZJ() {
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            return bdTuringConfig.getTopActivity();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII() {
        /*
            r6 = this;
            java.lang.String r5 = r6.LJIILIIL
            java.lang.String r1 = r6.LJFF()
            android.app.Activity r4 = LIZJ()
            java.lang.String r0 = "serviceType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r5 == 0) goto Lca
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto Lca
        L17:
            X.0WKi r0 = X.C825650WKi.LIZ
            java.lang.String r3 = X.C825650WKi.LIZLLL(r1)
            java.lang.String r0 = "twice_verify"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = 0
            if (r1 == 0) goto L3f
            X.0WJu r1 = X.C825510WJu.LIZ()
            X.0WJo r1 = r1.LIZ
            if (r1 == 0) goto Lc7
            java.lang.String r3 = r1.host()
        L32:
            X.0WJu r1 = X.C825510WJu.LIZ()
            X.0WJo r1 = r1.LIZ
            if (r1 == 0) goto Lc4
            r1.k2()
            java.lang.String r5 = "https://www.douyin.com/verifycenter/authentication"
        L3f:
            boolean r1 = X.C0WBP.LIZ()
            if (r1 == 0) goto L96
            X.0WKk r1 = X.C0WBQ.LIZ
            com.bytedance.bdturing.BdTuringConfig r2 = r1.LIZ
            if (r2 == 0) goto Lc1
            r1 = 2
            android.util.Pair r2 = r2.getTestConfig(r1)
            if (r2 == 0) goto Lc2
            java.lang.Object r1 = r2.first
            java.lang.String r1 = (java.lang.String) r1
        L56:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r5 = r2.first
            java.lang.String r5 = (java.lang.String) r5
        L63:
            java.lang.Object r0 = r2.second
            java.lang.String r0 = (java.lang.String) r0
        L67:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L74
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r3 = r2.second
            java.lang.String r3 = (java.lang.String) r3
        L74:
            if (r4 == 0) goto L96
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "url = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", verifyHost = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 1
            android.widget.Toast r0 = android.widget.Toast.makeText(r4, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L96:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r0 = 63
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            X.C0WJV.LIZ(r2, r3)
            X.C825590WKc.LIZ(r4, r2)
            r6.LIZ(r2)
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "queryBuilder.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lbe:
            if (r2 == 0) goto L67
            goto L63
        Lc1:
            r2 = r0
        Lc2:
            r1 = r0
            goto L56
        Lc4:
            r5 = r0
            goto L3f
        Lc7:
            r3 = r0
            goto L32
        Lca:
            X.0WKi r0 = X.C825650WKi.LIZ
            java.lang.String r0 = "url"
            java.lang.String r5 = X.C825650WKi.LIZJ(r1, r0)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC825440WJn.LJII():java.lang.String");
    }
}
