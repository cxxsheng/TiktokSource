package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11TB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TB {
    public static void LIZ(Context context, C11RP c11rp, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent != null && c11rp != null) {
            try {
                DownloadInfo downloadInfo = TTDownloader.inst(context).getDownloadInfo(c11rp.LJI);
                String installBizType = downloadInfo.getInstallBizType();
                if (!TextUtils.isEmpty(installBizType)) {
                    intent.putExtra("install_biz_type", installBizType);
                }
                String installCertId = downloadInfo.getInstallCertId();
                if (!TextUtils.isEmpty(installCertId)) {
                    intent.putExtra("install_cert_id", installCertId);
                }
                String installBizParamsJson = downloadInfo.getInstallBizParamsJson();
                if (!TextUtils.isEmpty(installBizParamsJson)) {
                    intent.putExtra("install_biz_params_json", installBizParamsJson);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.ins8.IInstallAppHandlerAdapter$Companion", "fillRoutOutCertDataToIntent", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
