package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14F7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F7 {
    public static AnonymousClass0425 LIZ(C18Y5 styleContext, float f, float f2) {
        AwemeSplashInfo splashInfo;
        String backgroundArea;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(styleContext.LIZIZ);
        if (awemeRawAdLIZIZ == null || (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) == null || (backgroundArea = splashInfo.getBackgroundArea()) == null || backgroundArea.length() == 0) {
            return null;
        }
        try {
            objCreateFailure = new JSONObject(backgroundArea);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.co.mas.h.TopViewSdkBackCoverWrapper", "getBackCoverView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C18YA c18yaLIZ = C18Y9.LIZ((JSONObject) objCreateFailure);
        if (c18yaLIZ == null) {
            return null;
        }
        C21345618Yp c21345618Yp = new C21345618Yp(new C14F8(f, f2));
        Context context = styleContext.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return c21345618Yp.LIZ(context, c18yaLIZ);
    }
}
