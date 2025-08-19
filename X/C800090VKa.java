package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800090VKa {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null && (currentActivity = ActivityStack.getTopActivity()) == null) {
            EnsureManager.ensureNotReachHere("activity is null, please contact to @zhuyufeng.2305");
            AccountLog.LIZJ("AccountActivityUtils", "current activity is null");
        }
        return currentActivity;
    }

    public static BaseAccountFlowActivity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof BaseAccountFlowActivity) {
            return (BaseAccountFlowActivity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof BaseAccountFlowActivity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity");
                return (BaseAccountFlowActivity) baseContext;
            }
        }
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ instanceof BaseAccountFlowActivity) {
            return (BaseAccountFlowActivity) activityLIZIZ;
        }
        return null;
    }
}
