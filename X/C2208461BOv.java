package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataSourceDefault;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.HomeTabDataVerify;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208461BOv {
    public static final C2208461BOv LIZ;
    public static C1BOO LIZIZ;
    public static String LIZJ;
    public static int LIZLLL;
    public static String LJ;
    public static int LJFF;
    public static C1BOO LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static final AtomicInteger LJIIIZ;

    public static InterfaceC2208311BOg LIZIZ() {
        if (LIZLLL == 2) {
            return C1BOW.LIZ;
        }
        return HomeTabDataSourceDefault.LIZ;
    }

    public static boolean LJI() {
        if (LJI != null && LJFF >= 0) {
            return true;
        }
        return false;
    }

    public static long LIZ() {
        C1918630zv0 c1918630zv0LIZLLL;
        Long lLIZ;
        C1BOO c1boo = LIZIZ;
        if (c1boo != null && (c1918630zv0LIZLLL = c1boo.LIZLLL()) != null && (lLIZ = c1918630zv0LIZLLL.LIZ()) != null) {
            return lLIZ.longValue();
        }
        return -1L;
    }

    public static int LIZJ() {
        C1918630zv0 c1918630zv0LIZLLL;
        Integer numLJ;
        C1BOO c1boo = LJI;
        if ((c1boo != null || (c1boo = LIZIZ) != null) && (c1918630zv0LIZLLL = c1boo.LIZLLL()) != null && (numLJ = c1918630zv0LIZLLL.LJ()) != null) {
            return numLJ.intValue();
        }
        return 0;
    }

    static {
        C2208461BOv c2208461BOv = new C2208461BOv();
        LIZ = c2208461BOv;
        LJFF = -1;
        LJIIIZ = new AtomicInteger(0);
        c2208461BOv.LJIIIIZZ(null, true);
        LIZLLL = LJFF;
        LIZJ = LJII;
        C1BOO c1boo = LJI;
        if (c1boo == null) {
            c1boo = new C1BOO(null, null, null, null, null, null);
        }
        LIZIZ = c1boo;
        LJ = LJIIIIZZ;
        LJI = null;
        LJII = null;
        LJFF = -1;
        LJIIIIZZ = null;
    }

    public static void LJIIIZ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        Integer numValueOf = null;
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            MutableLiveData<Integer> mutableLiveData = C0M4G.LIZ(fragmentActivity).s;
            Integer value = mutableLiveData.getValue();
            if (value != null) {
                numValueOf = Integer.valueOf(value.intValue() + 1);
            }
            mutableLiveData.setValue(numValueOf);
        }
    }

    public static boolean LJII() {
        if (LJI()) {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabDataSource", "hasNewData, hot switch.");
            C1BOO c1boo = LJI;
            Intrinsics.checkNotNull(c1boo);
            LIZIZ = c1boo;
            String str = LJII;
            if (str == null) {
                str = "";
            }
            LIZJ = str;
            LIZLLL = LJFF;
            String str2 = LJIIIIZZ;
            if (str2 == null) {
                str2 = "0";
            }
            LJ = str2;
            LJIIIZ.incrementAndGet();
            C1BOW c1bow = C1BOW.LIZ;
            C1BOO data = LJI;
            Intrinsics.checkNotNull(data);
            c1bow.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            c1bow.refresh();
            C1BOW.LIZIZ = data;
            c1bow.LJIJJLI(null, null);
            LJI = null;
            LJII = null;
            LJFF = -1;
            LJIIIIZZ = null;
            LJIIIZ();
            return true;
        }
        C806920VeJ.LIZIZ.LJIIIIZZ("HomeTabDataSource", "has not new data, abort hot switch.");
        return false;
    }

    public static String LIZLLL(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return LIZIZ().LIZ(parentTabId);
    }

    public final synchronized boolean LJIIJ(Function2<? super C1BOO, ? super Integer, Boolean> function2) {
        LJIIIIZZ(function2, false);
        return LJI();
    }

    public static C1BOO LJFF(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        try {
            String strLIZLLL = C2208331BOi.LIZLLL(uid);
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getOriginLocalData, read ");
            sb.append(uid);
            sb.append(" data from keva: ");
            sb.append(strLIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ.getClass();
                PLog.LJFF("HomeTabDataSource", strRelease);
            }
            C1BOO c1booLIZIZ = C2208331BOi.LIZIZ(strLIZLLL);
            if (c1booLIZIZ == null) {
                c1booLIZIZ = new C1BOO(null, null, null, null, null, null);
            }
            if (HomeTabDataVerify.LIZ(c1booLIZIZ, true) == HomeTabDataVerifyResult.SUCCESS) {
                return c1booLIZIZ;
            }
            c806920VeJ.LJIIIIZZ("HomeTabDataSource", "getOriginLocalData, verify failed");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.hom18", "gorilocd", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C806920VeJ.LIZIZ.LIZIZ("HomeTabDataSource", "getOriginLocalData, parse failed.", thM1869exceptionOrNullimpl);
            }
            return null;
        }
    }

    public static String LJ(String parentTabId, boolean z) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return LIZIZ().LJII(parentTabId, z);
    }

    public final synchronized void LJIIJJI(C1BOO data, String traceInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        LJI = data;
        LJII = traceInfo;
        LJFF = 2;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        LJIIIIZZ = curUserId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126 A[Catch: all -> 0x0338, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023c A[Catch: all -> 0x0338, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0268 A[Catch: all -> 0x0338, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b7 A[Catch: all -> 0x0338, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e3 A[Catch: all -> 0x0338, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0333 A[Catch: all -> 0x0338, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x000d, B:7:0x0025, B:42:0x011e, B:44:0x0126, B:46:0x014d, B:47:0x0153, B:49:0x0162, B:86:0x02af, B:50:0x016b, B:52:0x0179, B:53:0x0181, B:55:0x018f, B:57:0x019a, B:59:0x01a0, B:61:0x01a9, B:64:0x01da, B:66:0x01e0, B:68:0x01ee, B:70:0x01f8, B:75:0x0205, B:76:0x021e, B:78:0x023c, B:79:0x023f, B:81:0x0268, B:74:0x0201, B:83:0x0279, B:84:0x02a1, B:87:0x02b1, B:89:0x02b7, B:91:0x02c4, B:93:0x02d9, B:92:0x02cf, B:94:0x02dd, B:96:0x02e3, B:97:0x02ef, B:99:0x0333, B:41:0x010c), top: B:109:0x000d }] */
    /* JADX WARN: Type inference failed for: r0v76, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIIIIZZ(kotlin.jvm.functions.Function2 r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2208461BOv.LJIIIIZZ(kotlin.jvm.functions.Function2, boolean):void");
    }
}
