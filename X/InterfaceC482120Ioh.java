package X;

import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;

/* renamed from: X.0Ioh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC482120Ioh {
    void metaExpired();

    void miniAppDownloadInstallFail(ErrorCode errorCode, String str);

    void miniAppDownloadInstallProgress(int i);

    void miniAppInstallSuccess();

    void mismatchHost();

    void noPermission();

    void notOnline();

    void offline();

    void onDOMReady();

    void onEnvironmentReady();

    void onFirstContentfulPaint(long j);

    void onFirstScreenPaint(long j);

    void onProgressChanged(int i);

    void onStartLaunch(boolean z);

    void onUpdateMiniAppLaunchConfig();

    void postError(String str);

    void requestAppInfoFail(ErrorCode errorCode, String str);

    void requestAppInfoSuccess(IAppInfo iAppInfo);

    void showNotSupportView();
}
