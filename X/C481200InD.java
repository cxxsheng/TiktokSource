package X;

import android.app.Application;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.bdp.serviceapi.defaults.download.BdpDownloadFileTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0InD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481200InD {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(final String url, String saveDir, String saveFileName, final InterfaceC481230InG interfaceC481230InG) {
        boolean z;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(saveFileName, "saveFileName");
        if (saveFileName.length() == 0) {
            saveFileName = BdpDownloadFileTask.genFileName(url);
            Intrinsics.checkNotNullExpressionValue(saveFileName, "genFileName(url)");
        }
        if (saveDir.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && saveFileName.length() != 0) {
            final String absolutePath = new File(saveDir, saveFileName).getAbsolutePath();
            if (absolutePath == null) {
                absolutePath = "";
            }
            if (absolutePath.length() == 0) {
                if (interfaceC481230InG != null) {
                    interfaceC481230InG.onDownloadError(url, "file path is invalid");
                }
                return -1;
            }
            BdpRequestType bdpRequestType = BdpRequestType.OK;
            BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.unity_pkg);
            builder.url(url);
            builder.requestLibType(bdpRequestType);
            builder.targetFile(new File(saveDir, saveFileName));
            builder.enableHttp2(false);
            builder.httpDns(false);
            builder.progressInterval(500L);
            BdpDownloadRequest bdpDownloadRequestBuild = builder.build();
            BdpNetworkManager.Companion companion = BdpNetworkManager.Companion;
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            return companion.with(application).queueDownload(bdpDownloadRequestBuild, new BdpDownloadCallback() { // from class: X.0InF
                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public final void onStart(int i) {
                    InterfaceC481230InG interfaceC481230InG2 = interfaceC481230InG;
                    if (interfaceC481230InG2 != null) {
                        interfaceC481230InG2.onDownloadStart(url, absolutePath);
                    }
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public final void onCancel(int i, BdpDownloadRequest request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    InterfaceC481230InG interfaceC481230InG2 = interfaceC481230InG;
                    if (interfaceC481230InG2 != null) {
                        interfaceC481230InG2.onDownloadError(url, "download onCancel");
                    }
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public final void onProgress(int i, long j, long j2) {
                    int i2;
                    if (j2 > 0) {
                        i2 = (int) ((100 * j) / j2);
                    } else {
                        i2 = 0;
                    }
                    InterfaceC481230InG interfaceC481230InG2 = interfaceC481230InG;
                    if (interfaceC481230InG2 != null) {
                        interfaceC481230InG2.onDownloadProgress(url, i2, j, j2);
                    }
                }

                @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                public final void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                    String message;
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.isSuccessful()) {
                        InterfaceC481230InG interfaceC481230InG2 = interfaceC481230InG;
                        if (interfaceC481230InG2 != null) {
                            interfaceC481230InG2.onDownloadSuccess(url, absolutePath);
                            return;
                        }
                        return;
                    }
                    InterfaceC481230InG interfaceC481230InG3 = interfaceC481230InG;
                    if (interfaceC481230InG3 == null) {
                        return;
                    }
                    String str = url;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download fail: ");
                    Throwable throwable = response.getThrowable();
                    if (throwable != null) {
                        message = throwable.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    interfaceC481230InG3.onDownloadError(str, StringBuilderCache.release(sb));
                }
            });
        }
        if (interfaceC481230InG != null) {
            interfaceC481230InG.onDownloadError(url, "file path is invalid");
        }
        return -1;
    }
}
