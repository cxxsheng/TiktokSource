package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566600qlD {
    @JvmStatic
    public static final boolean LIZ(Context context, String str) {
        boolean z;
        if (str == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("caijing_disable_router_match");
            String queryParameter2 = uri.getQueryParameter("live_schema_support_activity_penetrate");
            if (Intrinsics.areEqual(uri.getAuthority(), "webcast_redirect") && C965560b7n.LIZ().LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            if (!Intrinsics.areEqual(ProfileManager.VERSION, queryParameter) && !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter2) && !z) {
                LiveOuterService.LLLLLLIL().LJJIJLIJ();
                if (C819710Vyw.LIZ.LIZ() && LiveOuterService.LLLLLLIL().getLive().handleSchema(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) {
                    return true;
                }
            } else {
                LiveOuterService.LLLLLLIL().LJJIJLIJ();
                if (C819710Vyw.LIZ.LIZ()) {
                    ILive live = LiveOuterService.LLLLLLIL().getLive();
                    if (context == null) {
                        context = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    if (live.handleSchema(context, Uri.parse(str))) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ut.liv670", "hsc", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(th);
        }
        if (!C0BA6.LIZ(str)) {
            return false;
        }
        LiveOuterService.LLLLLLIL().getLive().openLiveRecordBySchema(str);
        return true;
    }
}
