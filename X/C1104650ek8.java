package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104650ek8 implements InterfaceC21684919n2 {
    public static String LIZLLL;
    public static final C1104650ek8 LIZ = new C1104650ek8();
    public static final Keva LIZIZ = Keva.getRepo("coin_share_task_exit_data_repo");
    public static final Keva LIZJ = Keva.getRepo("coin_month_share_task_record_data_repo");
    public static final int[] LJ = {365, 366};

    @Override // X.InterfaceC21684919n2
    public final boolean LIZIZ(C1104700ekD p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1104490ejs LIZLLL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1104650ek8.LIZLLL():X.0ejs");
    }

    public static int LIZJ(long j) {
        char c;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j * 1000));
        int i = calendar.get(1);
        int i2 = calendar.get(6);
        int i3 = 0;
        for (int i4 = 1997; i4 < i; i4++) {
            int[] iArr = LJ;
            if ((i4 % 4 != 0 || i4 % 100 == 0) && i4 % 400 != 0) {
                c = 0;
            } else {
                c = 1;
            }
            i3 += iArr[c];
        }
        return i3 + i2;
    }

    public static void LJ(boolean z) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        if (z) {
            if (LIZLLL != null && curUserId != null) {
                int iLIZJ = LIZJ(SpecActUtilImpl.LIZIZ().getServerTime());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZLLL);
                sb.append('-');
                sb.append(curUserId);
                sb.append('-');
                sb.append(iLIZJ);
                LIZIZ.storeBoolean(StringBuilderCache.release(sb), true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("markShareDone in task：");
                sb2.append(LIZLLL);
                sb2.append(',');
                sb2.append(curUserId);
                sb2.append(',');
                sb2.append(iLIZJ);
                ALog.i("CoinShareExitHelper", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (curUserId == null) {
            return;
        }
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        Keva keva = LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(curUserId);
        sb3.append('-');
        sb3.append(serverTime);
        keva.storeLong(StringBuilderCache.release(sb3), serverTime);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("markShareDone notin task:");
        sb4.append(serverTime);
        ALog.i("CoinShareExitHelper", StringBuilderCache.release(sb4));
    }

    @Override // X.InterfaceC21684919n2
    public final boolean LIZ(C1104700ekD p0, String p1) {
        Object obj;
        String curUserId;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Object obj2 = null;
        if (Intrinsics.areEqual("coin_share_task_show", p0.LIZ) || Intrinsics.areEqual("coin_share_video_bottom_btn", p0.LIZ)) {
            Map<String, Object> map = p0.LIZJ;
            if (map != null) {
                obj = map.get("task_id");
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(obj, "mole_share_video") && !Intrinsics.areEqual(obj, "atom_share_video")) {
                ALog.i("CoinShareExitHelper", "on video share task show not in task");
            } else {
                ALog.i("CoinShareExitHelper", "on video share task show in task");
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mark show:");
                sb.append(LIZLLL);
                sb.append(',');
                sb.append(curUserId);
                ALog.i("CoinShareExitHelper", StringBuilderCache.release(sb));
                if (LIZLLL != null && curUserId != null) {
                    int iLIZJ = LIZJ(SpecActUtilImpl.LIZIZ().getServerTime());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LIZLLL);
                    sb2.append('-');
                    sb2.append(curUserId);
                    sb2.append('-');
                    sb2.append(iLIZJ);
                    String strRelease = StringBuilderCache.release(sb2);
                    Keva keva = LIZIZ;
                    if (!keva.getBoolean(strRelease, false)) {
                        keva.storeBoolean(strRelease, false);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("mark show done:");
                        sb3.append(iLIZJ);
                        ALog.i("CoinShareExitHelper", StringBuilderCache.release(sb3));
                    }
                }
            }
        }
        if (Intrinsics.areEqual("share_video_success", p0.LIZ)) {
            Map<String, Object> map2 = p0.LIZJ;
            if (map2 != null) {
                obj2 = map2.get("task_id");
            }
            if (!Intrinsics.areEqual(obj2, "mole_share_video") && !Intrinsics.areEqual(obj2, "atom_share_video")) {
                ALog.i("CoinShareExitHelper", "on video share task finish not in task");
                LJ(false);
            } else {
                ALog.i("CoinShareExitHelper", "on video share task finish in task");
                LJ(true);
                return true;
            }
        }
        return true;
    }
}
