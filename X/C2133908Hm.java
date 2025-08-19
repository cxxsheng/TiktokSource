package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2133908Hm {
    public static final /* synthetic */ int LIZ = 0;

    public static C565760M0t LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        String string = Keva.getRepo("clue_call_evaluation").getString(LIZIZ(uid), null);
        if (!LIZJ(string)) {
            return null;
        }
        return LIZLLL(string);
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUser().getUid());
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String str) {
        C565760M0t c565760M0tLIZLLL = LIZLLL(str);
        if (c565760M0tLIZLLL == null || (System.currentTimeMillis() / 1000) - c565760M0tLIZLLL.LIZJ() >= 86400) {
            return false;
        }
        return true;
    }

    public static C565760M0t LIZLLL(String str) {
        try {
            return (C565760M0t) GsonUtil.fromJson(str, C565760M0t.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.clu.clu1", "tclucaleva1bea1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.d("clue_call_evaluation", O.C("toClueCallEvaluationBean error: ", e.getMessage()));
            return null;
        }
    }
}
