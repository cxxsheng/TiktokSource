package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.pizza_impl.db.PzDBHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheHelper;
import com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789990wZW {
    public final String LIZ;
    public PzDBHelper LIZIZ;

    public static String LJFF() {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (TextUtils.isEmpty(curSecUserId)) {
            curSecUserId = "0";
        }
        Intrinsics.checkNotNull(curSecUserId);
        return curSecUserId;
    }

    public C1789990wZW(String domainName) {
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        this.LIZ = domainName;
        this.LIZIZ = new PzDBHelper(domainName, LJFF(), AppContextManager.INSTANCE.getApplicationContext());
        C1790560waR c1790560waR = C1790560waR.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db init secUid:");
        sb.append(LJFF());
        c1790560waR.LIZJ("Domain", StringBuilderCache.release(sb));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0wZc
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PzDomainDbUtils";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        C1790560waR c1790560waR2 = C1790560waR.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("db change to secUid:");
                        this.a.getClass();
                        sb2.append(C1789990wZW.LJFF());
                        c1790560waR2.LIZJ("Domain", StringBuilderCache.release(sb2));
                        this.a.LIZIZ = new PzDBHelper(this.a.LIZ, C1789990wZW.LJFF(), AppContextManager.INSTANCE.getApplicationContext());
                    }
                }
            }
        });
    }

    public final void LIZIZ(long j) throws Throwable {
        boolean z;
        C1789640wYx c1789640wYx;
        int i;
        long jCurrentTimeMillis;
        int i2;
        int i3;
        boolean z2;
        Long lLIZ;
        PzDBHelper pzDBHelper = this.LIZIZ;
        pzDBHelper.getClass();
        boolean z3 = false;
        if (pzDBHelper.LJ() != null) {
            z = true;
        } else {
            z = false;
        }
        String str = pzDBHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter (");
        sb.append("consume");
        sb.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Map<String, String> map = null;
        if (z) {
            c1789640wYx = new C1789640wYx(null);
        } else {
            c1789640wYx = null;
        }
        int i4 = 2;
        try {
            lLIZ = C1789690wZ2.LIZ();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pz", "con15", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th2) {
                th = th2;
                i = 0;
            }
            try {
                C1789680wZ1.LIZ("consume", th);
                C1789630wYw.LIZLLL(th);
                if (c1789640wYx == null) {
                    i4 = 0;
                } else if (c1789640wYx.LIZ) {
                    i4 = 2;
                } else {
                    i4 = 1;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                        i3 = 1;
                    } else {
                        i3 = 1;
                    }
                } else {
                    i2 = 1;
                }
            } catch (Throwable th3) {
                th = th3;
                i = 1;
                if (c1789640wYx == null) {
                    i4 = 0;
                } else if (!c1789640wYx.LIZ) {
                    i4 = 1;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                    }
                    PzMobHelper.LIZIZ(i, i4, jCurrentTimeMillis3, "consume", str, map, false);
                    throw th;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis3, i4, "consume", false);
                throw th;
            }
        }
        if (lLIZ != null) {
            long jLongValue = lLIZ.longValue();
            int iLJIL = pzDBHelper.LJFF().LJIL(j, jLongValue);
            if (pzDBHelper.LJ() != null) {
                PzDBCacheHelper.LIZJ(iLJIL, j, jLongValue, c1789640wYx);
            }
            if (c1789640wYx == null) {
                i4 = 0;
            } else if (!c1789640wYx.LIZ) {
                i4 = 1;
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (PzDBMonitorMobAB.LIZ()) {
                if (c1789640wYx != null) {
                    map = c1789640wYx.LIZIZ;
                }
                i3 = 0;
                PzMobHelper.LIZIZ(i3, i4, jCurrentTimeMillis, "consume", str, map, z3);
                return;
            }
            i2 = 0;
            z2 = false;
            C1789630wYw.LJI(i2, jCurrentTimeMillis, i4, "consume", z2);
        }
        if (c1789640wYx == null) {
            i4 = 0;
        } else if (c1789640wYx.LIZ) {
            i4 = 2;
        } else {
            i4 = 1;
        }
        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (PzDBMonitorMobAB.LIZ()) {
            if (c1789640wYx != null) {
                map = c1789640wYx.LIZIZ;
            }
            i3 = 0;
            z3 = false;
            PzMobHelper.LIZIZ(i3, i4, jCurrentTimeMillis, "consume", str, map, z3);
            return;
        }
        i2 = 0;
        z2 = false;
        C1789630wYw.LJI(i2, jCurrentTimeMillis, i4, "consume", z2);
    }

    public final void LJI(long j) throws Throwable {
        boolean z;
        C1789640wYx c1789640wYx;
        int i;
        long jCurrentTimeMillis;
        int i2;
        int i3;
        boolean z2;
        Long lLIZ;
        PzDBHelper pzDBHelper = this.LIZIZ;
        pzDBHelper.getClass();
        boolean z3 = false;
        if (pzDBHelper.LJ() != null) {
            z = true;
        } else {
            z = false;
        }
        String str = pzDBHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter (");
        sb.append("hide");
        sb.append(')');
        C1789680wZ1.LIZIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Map<String, String> map = null;
        if (z) {
            c1789640wYx = new C1789640wYx(null);
        } else {
            c1789640wYx = null;
        }
        int i4 = 2;
        try {
            lLIZ = C1789690wZ2.LIZ();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pz", "hi", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th2) {
                th = th2;
                i = 0;
            }
            try {
                C1789680wZ1.LIZ("hide", th);
                C1789630wYw.LIZLLL(th);
                if (c1789640wYx == null) {
                    i4 = 0;
                } else if (c1789640wYx.LIZ) {
                    i4 = 2;
                } else {
                    i4 = 1;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                        i3 = 1;
                    } else {
                        i3 = 1;
                    }
                } else {
                    i2 = 1;
                }
            } catch (Throwable th3) {
                th = th3;
                i = 1;
                if (c1789640wYx == null) {
                    i4 = 0;
                } else if (!c1789640wYx.LIZ) {
                    i4 = 1;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                    }
                    PzMobHelper.LIZIZ(i, i4, jCurrentTimeMillis3, "hide", str, map, false);
                    throw th;
                }
                C1789630wYw.LJI(i, jCurrentTimeMillis3, i4, "hide", false);
                throw th;
            }
        }
        if (lLIZ != null) {
            long jLongValue = lLIZ.longValue();
            int iLJJ = pzDBHelper.LJFF().LJJ(j, jLongValue);
            if (pzDBHelper.LJ() != null) {
                PzDBCacheHelper.LJII(iLJJ, j, jLongValue, c1789640wYx);
            }
            if (c1789640wYx == null) {
                i4 = 0;
            } else if (!c1789640wYx.LIZ) {
                i4 = 1;
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (PzDBMonitorMobAB.LIZ()) {
                if (c1789640wYx != null) {
                    map = c1789640wYx.LIZIZ;
                }
                i3 = 0;
                PzMobHelper.LIZIZ(i3, i4, jCurrentTimeMillis, "hide", str, map, z3);
                return;
            }
            i2 = 0;
            z2 = false;
            C1789630wYw.LJI(i2, jCurrentTimeMillis, i4, "hide", z2);
        }
        if (c1789640wYx == null) {
            i4 = 0;
        } else if (c1789640wYx.LIZ) {
            i4 = 2;
        } else {
            i4 = 1;
        }
        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (PzDBMonitorMobAB.LIZ()) {
            if (c1789640wYx != null) {
                map = c1789640wYx.LIZIZ;
            }
            i3 = 0;
            z3 = false;
            PzMobHelper.LIZIZ(i3, i4, jCurrentTimeMillis, "hide", str, map, z3);
            return;
        }
        i2 = 0;
        z2 = false;
        C1789630wYw.LJI(i2, jCurrentTimeMillis, i4, "hide", z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
    
        if (com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ() != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper.LIZIZ(0, 0, r15, "findComponentList", r12, null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
    
        X.C1789630wYw.LJI(0, r15, 0, "findComponentList", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0074, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0046, code lost:
    
        if (com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ() != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1787700wVp> LIZJ(java.lang.String r22, boolean r23) throws java.lang.Throwable {
        /*
            r21 = this;
            java.lang.String r0 = "componentId"
            r3 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = r21
            com.ss.android.ugc.aweme.pizza_impl.db.PzDBHelper r4 = r0.LIZIZ
            r4.getClass()
            java.lang.String r11 = "findComponentList"
            r7 = 1
            java.lang.String r12 = r4.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Enter ("
            r1.append(r0)
            r1.append(r11)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1789680wZ1.LIZIZ(r0)
            long r5 = java.lang.System.currentTimeMillis()
            if (r23 == 0) goto L49
            X.0wZI r2 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L75
            java.lang.String r1 = r4.LIZ     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L75
            java.util.List r1 = r2.LJI(r1, r0, r3)     // Catch: java.lang.Throwable -> L75
            long r15 = java.lang.System.currentTimeMillis()
            long r15 = r15 - r5
            boolean r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ()
            if (r0 == 0) goto L6c
            goto L5e
        L49:
            X.0wZI r1 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L75
            java.lang.String r0 = r4.LIZ     // Catch: java.lang.Throwable -> L75
            java.util.List r1 = r1.LIZJ(r0, r3)     // Catch: java.lang.Throwable -> L75
            long r15 = java.lang.System.currentTimeMillis()
            long r15 = r15 - r5
            boolean r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ()
            if (r0 == 0) goto L6c
        L5e:
            r19 = 0
            r13 = 0
            r14 = r13
            r17 = r11
            r18 = r12
            r20 = r7
            com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper.LIZIZ(r13, r14, r15, r17, r18, r19, r20)
            return r1
        L6c:
            r2 = 0
            r3 = r15
            r5 = r2
            r6 = r11
            r7 = r7
            X.C1789630wYw.LJI(r2, r3, r5, r6, r7)
            return r1
        L75:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.piz.db.pz"
            java.lang.String r2 = "findComponentList"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La6
            r13 = 1
            X.C1789680wZ1.LIZ(r11, r4)     // Catch: java.lang.Throwable -> La4
            X.C1789630wYw.LIZLLL(r4)     // Catch: java.lang.Throwable -> La4
            r8 = 0
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r5
            boolean r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ()
            if (r0 == 0) goto L9b
            r13 = 0
            r14 = r7
            com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper.LIZIZ(r7, r8, r9, r11, r12, r13, r14)
        L99:
            r1 = 0
            return r1
        L9b:
            r0 = r7
            r1 = r9
            r3 = r8
            r4 = r11
            r5 = r7
            X.C1789630wYw.LJI(r0, r1, r3, r4, r5)
            goto L99
        La4:
            r1 = move-exception
            goto La8
        La6:
            r1 = move-exception
            r13 = 0
        La8:
            r14 = 0
            long r15 = java.lang.System.currentTimeMillis()
            long r15 = r15 - r5
            boolean r0 = com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ()
            if (r0 == 0) goto Lc0
            r19 = 0
            r17 = r11
            r18 = r12
            r20 = r7
            com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper.LIZIZ(r13, r14, r15, r17, r18, r19, r20)
            throw r1
        Lc0:
            r2 = r13
            r3 = r15
            r5 = r14
            r6 = r11
            r7 = r7
            X.C1789630wYw.LJI(r2, r3, r5, r6, r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1789990wZW.LIZJ(java.lang.String, boolean):java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [long] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void LIZ(int i, long j) throws Throwable {
        boolean z;
        C1789640wYx c1789640wYx;
        int i2;
        int i3;
        long jCurrentTimeMillis;
        int i4;
        int i5;
        long j2;
        long j3;
        long j4;
        long jLongValue;
        PzDBHelper pzDBHelper = this.LIZIZ;
        String str = this.LIZ;
        pzDBHelper.getClass();
        if (pzDBHelper.LJ() != null) {
            z = true;
        } else {
            z = false;
        }
        String str2 = pzDBHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter (");
        sb.append("clearJournal");
        sb.append(')');
        ?? Release = StringBuilderCache.release(sb);
        C1789680wZ1.LIZIZ(Release);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Map<String, String> map = null;
        if (z) {
            c1789640wYx = new C1789640wYx(null);
        } else {
            c1789640wYx = null;
        }
        int i6 = 2;
        try {
            Release = j;
            C1789630wYw.LJFF(pzDBHelper.LJFF().LJIJJLI());
            Long lLIZ = C1789690wZ2.LIZ();
            if (lLIZ != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            long j5 = jLongValue - Release;
            pzDBHelper.LJFF().LJIIIZ(i, j5, str);
            if (pzDBHelper.LJ() != null) {
                PzDBCacheHelper.LIZIZ(str, j5, i, c1789640wYx);
            }
            if (c1789640wYx == null) {
                i3 = 0;
            } else if (c1789640wYx.LIZ) {
                i3 = 2;
            } else {
                i3 = 1;
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.db.pz", "clejou", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th2) {
                th = th2;
                i2 = 0;
            }
            try {
                C1789680wZ1.LIZ("clearJournal", th);
                C1789630wYw.LIZLLL(th);
                if (c1789640wYx == null) {
                    i3 = 0;
                } else if (c1789640wYx.LIZ) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                    }
                    i5 = 1;
                    j2 = Release;
                } else {
                    i4 = 1;
                    j4 = Release;
                }
            } catch (Throwable th3) {
                th = th3;
                i2 = 1;
                if (c1789640wYx == null) {
                    i6 = 0;
                } else if (!c1789640wYx.LIZ) {
                    i6 = 1;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (PzDBMonitorMobAB.LIZ()) {
                    if (c1789640wYx != null) {
                        map = c1789640wYx.LIZIZ;
                    }
                    PzMobHelper.LIZIZ(i2, i6, jCurrentTimeMillis3, "clearJournal", str2, map, false);
                    throw th;
                }
                C1789630wYw.LJI(i2, jCurrentTimeMillis3, i6, "clearJournal", false);
                throw th;
            }
        }
        if (!PzDBMonitorMobAB.LIZ()) {
            i4 = 0;
            j4 = Release;
            C1789630wYw.LJI(i4, jCurrentTimeMillis, i3, "clearJournal", false);
            j3 = j4;
            C1790560waR c1790560waR = C1790560waR.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearJournal:");
            sb2.append(this.LIZ);
            sb2.append(", maxCount:");
            sb2.append(i);
            sb2.append(", maxTime:");
            sb2.append(j3);
            c1790560waR.LIZJ("Database", StringBuilderCache.release(sb2));
        }
        if (c1789640wYx != null) {
            map = c1789640wYx.LIZIZ;
        }
        i5 = 0;
        j2 = Release;
        PzMobHelper.LIZIZ(i5, i3, jCurrentTimeMillis, "clearJournal", str2, map, false);
        j3 = j2;
        C1790560waR c1790560waR2 = C1790560waR.LIZ;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("clearJournal:");
        sb22.append(this.LIZ);
        sb22.append(", maxCount:");
        sb22.append(i);
        sb22.append(", maxTime:");
        sb22.append(j3);
        c1790560waR2.LIZJ("Database", StringBuilderCache.release(sb22));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0121 A[PHI: r11 r17 r18
      0x0121: PHI (r11v4 java.util.List) = (r11v3 java.util.List), (r11v5 java.util.List) binds: [B:43:0x00c3, B:67:0x011f] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r17v6 int) = (r17v4 int), (r17v8 int) binds: [B:43:0x00c3, B:67:0x011f] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r18v3 long) = (r18v2 long), (r18v6 long) binds: [B:43:0x00c3, B:67:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJ(int r26, long r27, java.lang.String r29, boolean r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1789990wZW.LJ(int, long, java.lang.String, boolean):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01e1 A[PHI: r5 r10 r17 r32
      0x01e1: PHI (r5v7 boolean) = (r5v32 boolean), (r5v26 boolean) binds: [B:75:0x0194, B:99:0x01df] A[DONT_GENERATE, DONT_INLINE]
      0x01e1: PHI (r10v9 int) = (r10v18 int), (r10v19 int) binds: [B:75:0x0194, B:99:0x01df] A[DONT_GENERATE, DONT_INLINE]
      0x01e1: PHI (r17v5 long) = (r17v0 long), (r17v6 long) binds: [B:75:0x0194, B:99:0x01df] A[DONT_GENERATE, DONT_INLINE]
      0x01e1: PHI (r32v8 long) = (r32v5 long), (r32v10 long) binds: [B:75:0x0194, B:99:0x01df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8 A[Catch: all -> 0x00fb, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00fb, blocks: (B:28:0x00ce, B:30:0x00d6, B:35:0x00e8), top: B:135:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c7  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r36v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJII(java.lang.String r39, java.lang.String r40, java.util.List<java.lang.String> r41, java.util.List<java.lang.String> r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1789990wZW.LJII(java.lang.String, java.lang.String, java.util.List, java.util.List):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0117 A[PHI: r6 r23 r26
      0x0117: PHI (r6v8 java.util.List) = (r6v17 java.util.List), (r6v18 java.util.List) binds: [B:53:0x0115, B:39:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r23v11 int) = (r23v8 int), (r23v14 int) binds: [B:53:0x0115, B:39:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r26v5 long) = (r26v3 long), (r26v8 long) binds: [B:53:0x0115, B:39:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZLLL(X.C1789990wZW r26, java.util.List r27, java.util.List r28, long r29, boolean r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1789990wZW.LIZLLL(X.0wZW, java.util.List, java.util.List, long, boolean):java.util.List");
    }
}
