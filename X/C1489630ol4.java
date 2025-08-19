package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ol4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489630ol4 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Uri originUri, String h5Url) {
        Object objCreateFailure;
        List<String> listLJJIJL;
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(h5Url, "h5Url");
        try {
            Uri uri = Uri.parse(h5Url);
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi == null || (listLJJIJL = c16pi.LJJIJL()) == null) {
                listLJJIJL = C16PJ.LIZJ;
            }
            Uri.Builder builderBuildUpon = Uri.parse("aweme://webview/").buildUpon();
            Uri.Builder builderBuildUpon2 = uri.buildUpon();
            Set<String> queryParameterNames = originUri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str : queryParameterNames) {
                    if (!uri.getQueryParameterNames().contains(str) && listLJJIJL.contains(str)) {
                        builderBuildUpon2.appendQueryParameter(str, originUri.getQueryParameter(str));
                    }
                }
            }
            objCreateFailure = builderBuildUpon.appendQueryParameter("url", builderBuildUpon2.build().toString()).toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.goo58", "geh5dow2ur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }
}
