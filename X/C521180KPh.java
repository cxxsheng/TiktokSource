package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0KPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521180KPh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String watermarkPath, Effect effect, List urlPrefix, final Function1 onFinish) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(watermarkPath, "watermarkPath");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefix, "urlPrefix");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (!urlPrefix.isEmpty()) {
            if (!new File(watermarkPath).exists()) {
                if (!TextUtils.isEmpty(effect.getExtra())) {
                    try {
                        final String strOptString = new JSONObject(effect.getExtra()).optString("watermark_for_captured_image");
                        if (strOptString != null && strOptString.length() != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((String) urlPrefix.get(0));
                            sb.append(strOptString);
                            String strRelease = StringBuilderCache.release(sb);
                            DownloadTask downloadTaskWith = BaseDownloader.with(context);
                            downloadTaskWith.url(strRelease);
                            downloadTaskWith.ignoreDataVerify(true);
                            downloadTaskWith.savePath(new File(watermarkPath).getParent());
                            downloadTaskWith.monitorScene("photo_sticker_watermark_resource_1");
                            downloadTaskWith.name(new File(watermarkPath).getName());
                            downloadTaskWith.subThreadListener(new AbstractC431950Gpy() { // from class: X.0Gpx
                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    String str = strOptString;
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("uri", str);
                                        TerminalMonitor.monitorStatusRate("effect_watermark_download_rate", 0, jSONObject);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.sav15.SavePhotoStickerWatermarkFetcher$fetch$downloadTask$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    onFinish.invoke(Boolean.TRUE);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    String errorMessage;
                                    String str = strOptString;
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("uri", str);
                                        if (baseException != null) {
                                            errorMessage = baseException.getErrorMessage();
                                        } else {
                                            errorMessage = null;
                                        }
                                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, errorMessage);
                                        TerminalMonitor.monitorStatusRate("effect_watermark_download_rate", 1, jSONObject);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.ty.sav15.SavePhotoStickerWatermarkFetcher$fetch$downloadTask$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                    onFinish.invoke(Boolean.FALSE);
                                }
                            });
                            downloadTaskWith.download();
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.sav15.sav16", "gwat2urifsti", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                onFinish.invoke(Boolean.FALSE);
                return;
            }
            onFinish.invoke(Boolean.TRUE);
            return;
        }
        throw new IllegalArgumentException("url prefix cannot be empty");
    }
}
