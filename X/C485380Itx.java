package X;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.download.BdpDownloadCallback;
import com.bytedance.bdp.appbase.network.download.BdpDownloadRequest;
import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.tmatest.TmaTestActivity;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Itx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485380Itx {
    public static final C485380Itx LIZ = new C485380Itx();

    public static void LIZ(final TmaTestActivity context, Uri uri, C485400Itz callback) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Uri uri2 = Uri.parse(Uri.decode(uri.toString()));
        String queryParameter = uri2.getQueryParameter("action");
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != -1607782451) {
                if (iHashCode != -497857117) {
                    if (iHashCode == 94746185 && queryParameter.equals("clean")) {
                        String queryParameter2 = uri2.getQueryParameter(MiPushMessage.KEY_CONTENT);
                        if (queryParameter2 == null) {
                            callback.LIZ("clean");
                            return;
                        }
                        try {
                            if ((Integer.parseInt(queryParameter2) & 1) == 1) {
                                MiniAppBaseBundleManager.INSTANCE.clearAllBaseBundle(context);
                                callback.LIZIZ("clean");
                                return;
                            } else {
                                callback.LIZ("clean");
                                return;
                            }
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.tma.tma2", "cle1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            callback.LIZ("clean");
                            return;
                        }
                    }
                    return;
                }
                if (!queryParameter.equals("sdkUpdate")) {
                    return;
                }
                if (!DebugUtil.debug()) {
                    BdpPool.postMain(new ALambdaS842S0100000_11((Context) context, 471));
                    return;
                }
                String queryParameter3 = uri2.getQueryParameter("sdkUpdateVersion");
                String queryParameter4 = uri2.getQueryParameter("latestSDKUrl");
                if (queryParameter4 == null) {
                    return;
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sdkUpdateVersion ");
                    sb.append(queryParameter3);
                    sb.append(" latestSDKUrl ");
                    sb.append(queryParameter4);
                    BdpLogger.d("TmaTestMocker", StringBuilderCache.release(sb));
                }
                File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), "basebundle").getAbsolutePath(), "bundle.zip");
                BdpDownloadRequest.Builder builder = new BdpDownloadRequest.Builder(null, BdpFromSource.test);
                builder.url(queryParameter4);
                builder.targetFile(file);
                BdpNetworkManager.Companion.with(context).queueDownload(builder.build(), new BdpDownloadCallback() { // from class: X.0Ity
                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onCancel(int i, BdpDownloadRequest request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onProgress(int i, long j, long j2) {
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onStart(int i) {
                    }

                    @Override // com.bytedance.bdp.appbase.network.download.BdpDownloadCallback
                    public final void onFinish(int i, BdpDownloadRequest request, BdpDownloadResponse response) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (response.isSuccessful()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "更新基础库成功，重启生效", 0));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download base bundle failed, message: ");
                        sb2.append(response.getMessage());
                        BdpLogger.e("TmaTestMocker", StringBuilderCache.release(sb2), response.getThrowable());
                        Context context2 = context;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("更新基础库失败, msg: ");
                        sb3.append(response.getMessage());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb3), 1));
                    }
                });
                return;
            }
            if (!queryParameter.equals("mockSettings")) {
                return;
            }
            String queryParameter5 = uri2.getQueryParameter("url");
            if (queryParameter5 == null) {
                callback.LIZ("mockSettings");
                return;
            }
            try {
                BdpNetResponse bdpNetResponse = BdpNetworkManager.Companion.with(context).get(null, queryParameter5, BdpFromSource.merge);
                AppBrandLogger.i("mocker", bdpNetResponse);
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(bdpNetResponse.stringBody()).optJSONObject("data");
                if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("settings")) != null) {
                    C485420Iu1.LIZ = jSONObjectOptJSONObject;
                    callback.LIZIZ("mockSettings");
                } else {
                    callback.LIZ("mockSettings");
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.tma.tma2", "mocset1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.i("mocker", e2);
                callback.LIZ("mockSettings");
            }
        }
    }
}
