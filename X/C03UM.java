package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, String str) {
        int iLIZJ;
        if (i <= 0) {
            return false;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repo_name_big_award_red_pack");
            sb.append(AccountProxyService.userService().getCurUserId());
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
            C03UN c03un = (C03UN) GsonUtil.fromJson(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString(str, ""), C03UN.class);
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            if (c03un == null) {
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(str, GsonUtil.toJson(new C03UN(timeInMillis, 1)));
                return true;
            }
            if (timeInMillis == c03un.LIZ() && c03un.LIZJ() >= i) {
                return false;
            }
            if (timeInMillis == c03un.LIZ()) {
                iLIZJ = c03un.LIZJ() + 1;
            } else {
                iLIZJ = 1;
            }
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(str, GsonUtil.toJson(new C03UN(timeInMillis, iLIZJ)));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.rep3.big20", "tsbigawadaifre", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
