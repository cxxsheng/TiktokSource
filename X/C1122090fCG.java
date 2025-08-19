package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122090fCG {
    public static final Float LIZ(DownloadInfo downloadInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(downloadInfo, "<this>");
        try {
            String strOptString = new JSONObject(downloadInfo.getExtra()).optString("fake_start_progress");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            objCreateFailure = Float.valueOf(Float.parseFloat(strOptString));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.u.app5.im.ut.dow40", "gfakstper8", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Float) objCreateFailure;
    }
}
