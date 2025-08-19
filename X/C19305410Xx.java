package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.experiment.PandaExceptionProtect;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.10Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19305410Xx {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(C10TV c10tv) {
        if (c10tv != null && c10tv.LJJIJIIJI() != null) {
            if (C098S.LIZIZ(Boolean.valueOf(c10tv.LJJJLL()))) {
                return "my_profile";
            }
            String simpleName = null;
            if (C098S.LIZIZ(Boolean.valueOf(c10tv.LJJJLIIL()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("my_profile_in_");
                FragmentActivity fragmentActivityLJJIJIIJI = c10tv.LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI != null) {
                    simpleName = fragmentActivityLJJIJIIJI.getClass().getSimpleName();
                }
                sb.append(simpleName);
                return StringBuilderCache.release(sb);
            }
            if (c10tv.LJJIJIIJI() instanceof IMainActivity) {
                return "user_profile";
            }
            if (c10tv.LJJIJIIJI() instanceof UserProfileActivity) {
                return "user_profile_in_single_page";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("user_profile_in_");
            FragmentActivity fragmentActivityLJJIJIIJI2 = c10tv.LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI2 != null) {
                simpleName = fragmentActivityLJJIJIIJI2.getClass().getSimpleName();
            }
            sb2.append(simpleName);
            return StringBuilderCache.release(sb2);
        }
        return "UNKNOWN";
    }

    @JvmStatic
    public static final void LIZIZ(Throwable th, C10TV c10tv, boolean z, User user, Aweme aweme) {
        String strLJJIJIL;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("my_profile", z);
            jSONObject.put("using_uid", AccountProxyService.userService().getCurUserId());
            jSONObject.put("using_did", DeviceidManager.INSTANCE.tryGetDeviceId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, AppContextManager.INSTANCE.getUpdateVersionCode());
            jSONObject.put("exeption_type", th.getClass().getSimpleName());
            if (aweme != null) {
                jSONObject.put("aweme_id", aweme.getAid());
                jSONObject.put("aweme_author_id", aweme.getAuthorUid());
                jSONObject.put("AWEME_log_id", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            }
            if (user != null) {
                jSONObject.put("target_uid", user.getUid());
                jSONObject.put("user_log_id", C1972707hK.LIZ.LJI(user.getUid()));
            }
            if (c10tv == null || (strLJJIJIL = c10tv.LJJIJIL()) == null) {
                strLJJIJIL = "Router";
            }
            jSONObject.put("panda_name", strLJJIJIL);
            if (th.getStackTrace() != null && th.getStackTrace().length > 0 && th.getStackTrace()[0] != null) {
                jSONObject.put("line_number", th.getStackTrace()[0].getLineNumber());
                jSONObject.put("method", th.getStackTrace()[0].getMethodName());
            }
            ApmAgent.monitorEvent("panda_monitor_error", jSONObject, null, null);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.pan.co.pan36", "leri", "java/lang/Throwable", ProfileManager.VERSION);
            if (th2 instanceof Exception) {
                CrashlyticsWrapper.logException(th2);
            } else {
                PandaLog.LIZIZ("logErrorInfo", th2.toString());
            }
        }
        if (th instanceof Exception) {
            CrashlyticsWrapper.catchException((Exception) th);
        } else {
            CrashlyticsWrapper.catchException(new RuntimeException(th));
        }
        if (((Boolean) PandaExceptionProtect.LIZ.getValue()).booleanValue()) {
            Ensure.reportCustomJavaCrash(ThreadMethodProxy.currentThread(), th);
        } else {
            if (th instanceof RuntimeException) {
                throw th;
            }
            throw new RuntimeException(th);
        }
    }
}
