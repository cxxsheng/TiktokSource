package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809200x4V {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, String selectOption) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(selectOption, "selectOption");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectOption:");
        sb.append(selectOption);
        AppBrandLogger.d("LaunchAppEventUtil", "reportDownloadPopUp", StringBuilderCache.release(sb));
        C473260IaP c473260IaP = new C473260IaP("micro_app_call_app_download_pop_up", appContext, null, null);
        c473260IaP.LIZ.kv("select_option", selectOption);
        c473260IaP.LIZ();
    }

    public static void LIZJ(BdpAppContext baseAppContext, String selectOption) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        Intrinsics.checkNotNullParameter(selectOption, "selectOption");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectOption:");
        sb.append(selectOption);
        AppBrandLogger.d("LaunchAppEventUtil", "reportLaunchPopUp", StringBuilderCache.release(sb));
        C473260IaP c473260IaP = new C473260IaP("micro_app_call_app_pop_up", baseAppContext, null, null);
        c473260IaP.LIZ.kv("select_option", selectOption);
        c473260IaP.LIZ();
    }

    public static void LIZIZ(BdpAppContext appContext, String resultType, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultType:");
        sb.append(resultType);
        sb.append("errMsg:");
        sb.append(str);
        AppBrandLogger.d("LaunchAppEventUtil", "reportDownloadResult", StringBuilderCache.release(sb));
        C473260IaP c473260IaP = new C473260IaP("micro_app_call_app_download_result", appContext, null, null);
        c473260IaP.LIZ.kv("result_type", resultType);
        c473260IaP.LIZ.kv("error_msg", str);
        c473260IaP.LIZ();
    }

    public static void LIZLLL(BdpAppContext appContext, String resultType, String errMsg) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultType:");
        sb.append(resultType);
        sb.append("errMsg:");
        sb.append(errMsg);
        AppBrandLogger.d("LaunchAppEventUtil", "reportLaunchResult", StringBuilderCache.release(sb));
        C473260IaP c473260IaP = new C473260IaP("micro_app_call_app_result", appContext, null, null);
        c473260IaP.LIZ.kv("result_type", resultType);
        c473260IaP.LIZ.kv("error_msg", errMsg);
        c473260IaP.LIZ();
    }
}
