package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.preinflate.LiveNitaViewInfo;
import com.ss.android.ugc.aweme.live.util.LiveNitaViewManager;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934250aJI {
    @JvmStatic
    public static final View LIZ(String logTag, LiveNitaViewInfo nitaViewInfo, Activity activity) throws Throwable {
        boolean zBooleanValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ILiveOuterService iLiveOuterService;
        C1295040jhD c1295040jhDLLJJJJ;
        Boolean bool;
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(nitaViewInfo, "nitaViewInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ServiceManager serviceManager = ServiceManager.get();
        boolean z = false;
        if (serviceManager != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (c1295040jhDLLJJJJ = iLiveOuterService.LLJJJJ()) != null && (bool = (Boolean) c1295040jhDLLJJJJ.LIZ("live_sdk_view_nita", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryNitaInflate get setting duration: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        C1EWD.LIZJ(4, "LB-LiveInflateUtil", StringBuilderCache.release(sb));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (zBooleanValue) {
            try {
                Lazy lazy = LiveNitaViewManager.LIZ;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = LiveNitaViewManager.LIZIZ(nitaViewInfo.getResId(), activity, nitaViewInfo.getTag(), false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryNitaInflate getting ");
                sb2.append(nitaViewInfo.getTag());
                sb2.append(" succeed via Nita");
                StringBuilderCache.release(sb2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.LiveInflateUtil", "tryNitaInflate", "java/lang/Exception", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), nitaViewInfo.getResId(), null, false);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), nitaViewInfo.getResId(), null, false);
        }
        z = true;
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("NitaInflate: enabled: ");
        sb3.append(zBooleanValue);
        sb3.append(", getNitaViewSuccess: ");
        sb3.append(z);
        sb3.append(", duration: ");
        sb3.append(jCurrentTimeMillis3);
        sb3.append("ms");
        C1EWD.LIZJ(4, logTag, StringBuilderCache.release(sb3));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
