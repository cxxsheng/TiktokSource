package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852340XOz {
    public static final C852340XOz LIZ = new C852340XOz();
    public static Keva LIZIZ;
    public static volatile String LIZJ;
    public static volatile Pair<C0XP2, C0XP2> LIZLLL;
    public static volatile boolean LJ;

    public static Keva LIZLLL() {
        Keva keva = LIZIZ;
        if (keva == null) {
            Keva repo = Keva.getRepo("profile_side_bar");
            LIZIZ = repo;
            Intrinsics.checkNotNullExpressionValue(repo, "also(...)");
            return repo;
        }
        return keva;
    }

    public static String LJFF() {
        String string = LIZLLL().getString(LIZJ(LJI()), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJI() {
        if (AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "0";
    }

    public final Pair<C0XP2, C0XP2> LIZIZ() {
        String strLJI = LJI();
        Integer numValueOf = null;
        if (!LJ) {
            synchronized (this) {
                if (!LJ) {
                    LIZJ = LIZLLL().getString(LJ(strLJI), "");
                    if (TextUtils.isEmpty(LIZJ) && !Intrinsics.areEqual(strLJI, "0")) {
                        LIZJ = LIZLLL().getString(LJ("0"), "");
                        C0XP7 c0xp7 = C0XP7.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initCacheData, use default data:");
                        sb.append(TextUtils.isEmpty(LIZJ));
                        String msg = StringBuilderCache.release(sb);
                        c0xp7.getClass();
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ALog.isInitSuccess();
                        ((C0XP8) c0xp7.LIZ.getValue()).e("ProfileSideBarLocalDataManager", msg, null);
                    }
                    LJ = true;
                } else {
                    C0XP7.LIZIZ.LIZJ("ProfileSideBarLocalDataManager", "initCacheData, hasInitData = true, inner synchronized");
                }
            }
        }
        C0XP7 c0xp72 = C0XP7.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheSideBarDataStr length = ");
        String str = LIZJ;
        if (str != null) {
            numValueOf = Integer.valueOf(str.length());
        }
        sb2.append(numValueOf);
        c0xp72.LIZJ("ProfileSideBarLocalDataManager", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(LIZJ) && LIZLLL != null) {
            Pair<C0XP2, C0XP2> pair = LIZLLL;
            if (pair == null) {
                String str2 = LIZJ;
                if (str2 == null) {
                    str2 = "";
                }
                return LIZ(str2);
            }
            return pair;
        }
        String str3 = LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        LIZLLL = LIZ(str3);
        return LIZLLL;
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_sidebar_hash");
        return StringBuilderCache.release(sb);
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_side_bar");
        return StringBuilderCache.release(sb);
    }

    public static void LJII(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZLLL().storeString(LJ(LJI()), info);
        C0XP7 c0xp7 = C0XP7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveData, ");
        sb.append(LJ(LJI()));
        sb.append(", info length:");
        sb.append(info.length());
        c0xp7.LIZJ("ProfileSideBarLocalDataManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C852340XOz.LIZ(java.lang.String):kotlin.Pair");
    }
}
