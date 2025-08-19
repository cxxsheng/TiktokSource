package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance_protection_common_api.teen_mode.exit.ITeenModeExitService;
import kotlin.Pair;

/* renamed from: X.02fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C690302fy implements ITeenModeExitService {
    public static final C690302fy LIZ = new C690302fy();
    public static String LIZIZ;
    public static String LIZJ;

    @Override // com.ss.android.ugc.aweme.compliance_protection_common_api.teen_mode.exit.ITeenModeExitService
    public final Pair<String, String> getLastExitInfo() {
        String str = LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        Pair<String, String> pair = new Pair<>(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastExitInfo, ");
        sb.append(pair);
        ALog.i("TeenModeExitRecorder", StringBuilderCache.release(sb));
        if (pair.getFirst().length() == 0 && pair.getSecond().length() == 0) {
            ALog.w("TeenModeExitRecorder", Log.getStackTraceString(new Exception("getLastExitInfo both empty?")));
        }
        return pair;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_common_api.teen_mode.exit.ITeenModeExitService
    public final void saveLastExitFaceToken(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveLastExitFaceToken, faceToken:");
        sb.append(str);
        ALog.i("TeenModeExitRecorder", StringBuilderCache.release(sb));
        LIZJ = str;
        LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.compliance_protection_common_api.teen_mode.exit.ITeenModeExitService
    public final void saveLastCheckedPassword(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveLastCheckedPassword, encryptPassword:");
        sb.append(str);
        sb.append(", isLogin:");
        sb.append(AccountProxyService.userService().isLogin());
        ALog.i("TeenModeExitRecorder", StringBuilderCache.release(sb));
        LIZIZ = str;
        LIZJ = null;
    }
}
