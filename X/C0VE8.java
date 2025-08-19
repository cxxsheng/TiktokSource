package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0VE8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0VED a;
    public final /* synthetic */ C0VEK b;

    public C0VE8(C0VED c0ved, C0VEK c0vek) {
        this.a = c0ved;
        this.b = c0vek;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r12 = this;
            X.0VED r9 = r12.a
            X.0VEK r0 = r12.b
            kotlin.jvm.functions.Function1<X.0VE7, kotlin.Unit> r8 = r0.LIZJ
            java.lang.String r0 = "accountInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = 0
            java.lang.String r1 = r9.LJII     // Catch: org.json.JSONException -> L1c
            java.lang.Class<com.ss.android.ugc.aweme.account.shared.AccountExtraData> r0 = com.ss.android.ugc.aweme.account.shared.AccountExtraData.class
            java.lang.Object r6 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: org.json.JSONException -> L1c
            com.ss.android.ugc.aweme.account.shared.AccountExtraData r6 = (com.ss.android.ugc.aweme.account.shared.AccountExtraData) r6     // Catch: org.json.JSONException -> L1c
            goto L29
        L1c:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ac.sha28.rea1.acc34"
            java.lang.String r0 = "prqres"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r6 = r7
        L29:
            if (r6 == 0) goto Lb3
            java.lang.Boolean r0 = r6.isVcd()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6f
            java.lang.Boolean r0 = r6.isTeen()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6f
            java.lang.Boolean r0 = r6.isDangerCountryPhone()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6f
            java.lang.Boolean r0 = r6.isRemovingAccount()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6f
            long r10 = r6.getLastActiveTime()
            r1 = 0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb3
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r10
            r0 = 60
            long r2 = (long) r0
            r0 = 86400000(0x5265c00, double:4.2687272E-316)
            long r2 = r2 * r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lb3
        L6f:
            r0 = 0
        L70:
            if (r0 != 0) goto L83
            java.lang.String r2 = "Account states invalid"
        L74:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Lb5
            X.0VE7 r0 = new X.0VE7
            r0.<init>(r9, r7, r6)
            r8.invoke(r0)
            return
        L83:
            java.lang.String r0 = r9.LIZ
            if (r0 == 0) goto Lb0
            int r0 = r0.length()
            if (r0 == 0) goto Lb0
            java.lang.String r0 = r9.LIZLLL
            if (r0 == 0) goto Lad
            int r0 = r0.length()
            if (r0 == 0) goto Lad
            java.lang.String r0 = r9.LJI
            if (r0 == 0) goto Laa
            int r0 = r0.length()
            if (r0 == 0) goto Laa
            int r0 = r9.LJFF
            if (r0 != 0) goto La8
            java.lang.String r2 = "isLogin is 0"
            goto L74
        La8:
            r2 = r7
            goto L74
        Laa:
            java.lang.String r2 = "fromInstallId is empty"
            goto L74
        Lad:
            java.lang.String r2 = "userSession is empty"
            goto L74
        Lb0:
            java.lang.String r2 = "secUserId is empty"
            goto L74
        Lb3:
            r0 = 1
            goto L70
        Lb5:
            X.0VE7 r1 = new X.0VE7
            r0 = 4
            r1.<init>(r2, r0)
            r8.invoke(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VE8.run():void");
    }
}
