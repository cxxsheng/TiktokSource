package X;

import Y.ACallableS128S0200000_35;
import Y.ACallableS422S0100000_35;
import Y.ACallableS64S0300000_35;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.freeflowcard.data.database.FreeFlowDatabase;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AppStartMode;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AutoPlaySetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;

/* renamed from: X.0wTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786450wTo {
    public static C1786450wTo LIZJ;
    public final FreeFlowDatabase LIZ;
    public AutoPlaySetting LIZIZ;

    public static C1786450wTo LJ() {
        if (LIZJ == null) {
            synchronized (C1786450wTo.class) {
                if (LIZJ == null) {
                    LIZJ = new C1786450wTo();
                }
            }
        }
        return LIZJ;
    }

    public final boolean LJFF() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return false;
        }
        return curUser.isFlowcardMember();
    }

    public C1786450wTo() {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(AppContextManager.INSTANCE.getApplicationContext(), FreeFlowDatabase.class, "free_flow");
        builderDatabaseBuilder.allowMainThreadQueries();
        this.LIZ = (FreeFlowDatabase) builderDatabaseBuilder.build();
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0wTj
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "FreeFlowDataHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                this.a.getClass();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                C1786450wTo c1786450wTo = this.a;
                c1786450wTo.getClass();
                Task.callInBackground(new ACallableS422S0100000_35(c1786450wTo, 18));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User user, User user2) {
                C1786450wTo c1786450wTo = this.a;
                c1786450wTo.getClass();
                Task.callInBackground(new ACallableS422S0100000_35(c1786450wTo, 18));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User user2) {
                C1786450wTo c1786450wTo = this.a;
                c1786450wTo.getClass();
                c1786450wTo.getClass();
                Task.call(new ACallableS64S0300000_35(c1786450wTo, user2, user, 2), ThreadPoolHelper.getIOExecutor());
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "free_flow"
            java.io.File r2 = r1.getDatabasePath(r0)
            boolean r1 = r2.exists()
            r0 = 0
            if (r1 != 0) goto L14
            r2 = r0
        L14:
            r11 = 0
            if (r2 != 0) goto L18
            return r11
        L18:
            android.os.StatFs r7 = new android.os.StatFs     // Catch: java.lang.IllegalArgumentException -> L98
            java.lang.String r0 = r2.getPath()     // Catch: java.lang.IllegalArgumentException -> L98
            r7.<init>(r0)     // Catch: java.lang.IllegalArgumentException -> L98
            r0 = 1
            if (r7 == 0) goto La4
            r2 = 104013(0x1964d, float:1.45753E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7)
            if (r1 != 0) goto L93
            java.lang.Object[] r8 = new java.lang.Object[r11]
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r7, r8)
            if (r1 != 0) goto L93
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r1 = "()J"
            r10.<init>(r11, r1)
            r1 = -765135901(0xffffffffd264f3e3, float:-2.45836071E11)
            r10.setHashTokenValue(r1)
            r10.psm = r0
            r4 = 104013(0x1964d, float:1.45753E-40)
            java.lang.String r5 = "android/os/StatFs"
            java.lang.String r6 = "getAvailableBytes"
            java.lang.String r9 = "long"
            com.bytedance.helios.statichook.api.Result r2 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = r2.isIntercept()
            if (r1 == 0) goto L79
            java.lang.String r5 = "android/os/StatFs"
            java.lang.String r6 = "getAvailableBytes"
            java.lang.Object r9 = r2.getReturnValue()
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r2.getReturnValue()
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
        L71:
            r4 = 1048576(0x100000, double:5.180654E-318)
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 < 0) goto La4
            return r0
        L79:
            long r1 = r7.getAvailableBytes()
            java.lang.String r14 = "android/os/StatFs"
            java.lang.String r15 = "getAvailableBytes"
            java.lang.Long r18 = java.lang.Long.valueOf(r1)
            r12 = r3
            r13 = r4
            r16 = r7
            r17 = r8
            r19 = r10
            r20 = r0
            r12.postInvoke(r13, r14, r15, r16, r17, r18, r19, r20)
            goto L71
        L93:
            long r1 = r7.getAvailableBytes()
            goto L71
        L98:
            r4 = move-exception
            java.lang.String r3 = "java/lang/IllegalArgumentException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fre1.fre2"
            java.lang.String r0 = "gdiravasi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1786450wTo.LIZIZ():boolean");
    }

    public final Task LIZ(int i) {
        if (LIZIZ()) {
            if (i != 1 && i != 0) {
                return null;
            }
            AppStartMode appStartMode = new AppStartMode();
            appStartMode.mode = i;
            appStartMode.time = System.currentTimeMillis();
            if (this.LIZ == null) {
                return null;
            }
            return Task.callInBackground(new ACallableS128S0200000_35(appStartMode, this, 10));
        }
        return null;
    }

    public final void LJI(AutoPlaySetting autoPlaySetting) {
        if (!LIZIZ()) {
            return;
        }
        try {
            this.LIZ.LIZLLL().LIZIZ();
            this.LIZ.LIZLLL().LIZ(autoPlaySetting);
            this.LIZIZ = autoPlaySetting;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre2", "uautplset", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final List<AppStartMode> LIZJ(long j, long j2) {
        try {
            return this.LIZ.LIZJ().LIZJ(j, j2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre2", "gappstmod1bet1ran", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final List LIZLLL(long j, long j2) {
        try {
            return this.LIZ.LIZJ().LIZLLL(j, j2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.fre2", "gappstmod1bet1ranwmod1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
