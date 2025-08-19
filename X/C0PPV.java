package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPV {
    public final void LIZ(final C648750PPy lyricsDownloadInfo, final C0PPX callback) {
        Intrinsics.checkNotNullParameter(lyricsDownloadInfo, "lyricsDownloadInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable.create(new ObservableOnSubscribe() { // from class: X.0PPU
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> it) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
                Intrinsics.checkNotNullParameter(it, "it");
                C0PPV c0ppv = this.LIZ;
                final C648750PPy c648750PPy = lyricsDownloadInfo;
                final C0PPX c0ppx = callback;
                c0ppv.getClass();
                String str = c648750PPy.LIZLLL;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                downloadTaskWith.url(c648750PPy.LIZ);
                downloadTaskWith.name(C648540PPd.LJ(str));
                downloadTaskWith.savePath(C648540PPd.LJII(str));
                downloadTaskWith.autoRemoveCallback(true);
                downloadTaskWith.monitorScene("musicpack_lyrics");
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv29", "dowta", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set cache life time max fail : ");
                    sb.append(e.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C0PPV.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                }
                downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0PPW
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        C648750PPy c648750PPy2 = c648750PPy;
                        long j = c648750PPy2.LIZIZ;
                        String url = c648750PPy2.LIZ;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        Intrinsics.checkNotNullParameter(url, "url");
                        InterfaceC649400PSl interfaceC649400PSl = C649390PSk.LIZ;
                        if (interfaceC649400PSl != null) {
                            interfaceC649400PSl.LIZ(j, jCurrentTimeMillis2, url);
                        }
                        c0ppx.LIZ(c648750PPy);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException e2) {
                        Intrinsics.checkNotNullParameter(e2, "e");
                        super.onFailed(downloadInfo, e2);
                        C648750PPy c648750PPy2 = c648750PPy;
                        long j = c648750PPy2.LIZIZ;
                        String url = c648750PPy2.LIZ;
                        int errorCode = e2.getErrorCode();
                        String errorMessage = e2.getErrorMessage();
                        Intrinsics.checkNotNullExpressionValue(errorMessage, "getErrorMessage(...)");
                        Intrinsics.checkNotNullParameter(url, "url");
                        InterfaceC649400PSl interfaceC649400PSl = C649390PSk.LIZ;
                        if (interfaceC649400PSl != null) {
                            interfaceC649400PSl.LJFF(errorCode, j, url, errorMessage);
                        }
                        C0PPX c0ppx2 = c0ppx;
                        long j2 = c648750PPy.LIZIZ;
                        int errorCode2 = e2.getErrorCode();
                        String errorMessage2 = e2.getErrorMessage();
                        if (errorMessage2 == null) {
                            errorMessage2 = "";
                        }
                        c0ppx2.LIZIZ(errorCode2, j2, errorMessage2);
                    }
                });
                downloadTaskWith.download();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
    }
}
