package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "webview_redirect_applink_ab")
/* renamed from: X.021l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5634021l {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Uri uri) {
        Object objCreateFailure;
        if (uri != null && Intrinsics.areEqual("webview", uri.getHost())) {
            String queryParameter = uri.getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter) && Intrinsics.areEqual("v.douyin.com", Uri.parse(queryParameter).getHost())) {
                boolean zBooleanValue = false;
                try {
                    objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "webview_redirect_applink_ab", 31744, false));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.ex.web58", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Boolean bool = (Boolean) objCreateFailure;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                if (zBooleanValue) {
                    return Uri.parse(queryParameter);
                }
            }
        }
        return null;
    }
}
