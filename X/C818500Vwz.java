package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818500Vwz {
    public static final View LIZ(Context context, Context context2, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context2, "context");
        StringBuilder sb = new StringBuilder("e1：");
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, true);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.uti.cas7", "inflay", "java/lang/Throwable", ProfileManager.VERSION);
            CastSourceUILog.INSTANCE.e("CastSourceUIExt", "inflateLayout failed, e: " + th);
            sb.append(th.getMessage());
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), i, viewGroup, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pro20.uti.cas7", "inflay", "java/lang/Throwable", ProfileManager.VERSION);
                CastSourceUILog.INSTANCE.e("CastSourceUIExt", "inflateLayout failed, e2: " + th2);
                sb.append("e2：");
                sb.append(th2.getMessage());
                throw new RuntimeException("CastSourceUIExt#inflateLayout context is not available! " + context + "，msg=" + ((Object) sb));
            }
        }
    }
}
