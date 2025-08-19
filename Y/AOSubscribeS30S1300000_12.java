package Y;

import X.C2226908hE;
import X.C539750KzS;
import X.C539770KzU;
import X.C539780KzV;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener;
import com.ss.android.ugc.aweme.social.StoryServiceImpl;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class AOSubscribeS30S1300000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS30S1300000_12 aOSubscribeS30S1300000_12, final ObservableEmitter emmiter) {
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        final int intValue = ABManager.getInstance().getIntValue(true, "social_share_video_enable_cover_as_background_color", 31744, 0);
        if (intValue != 0 && !TextUtils.isEmpty(aOSubscribeS30S1300000_12.s0)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((C2226908hE) aOSubscribeS30S1300000_12.l1);
            lightenImageRequestBuilderLoad.callerId("VideoViewHolder");
            final StoryServiceImpl storyServiceImpl = (StoryServiceImpl) aOSubscribeS30S1300000_12.l2;
            final BlackAreaDetectResultWrapper blackAreaDetectResultWrapper = (BlackAreaDetectResultWrapper) aOSubscribeS30S1300000_12.l3;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0L43
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "fresco");
                    emmiter.onNext(new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), null));
                    emmiter.onComplete();
                }

                /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCompleted(android.graphics.Bitmap r16) {
                    /*
                        Method dump skipped, instructions count: 288
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0L43.onCompleted(android.graphics.Bitmap):void");
                }
            });
            return;
        }
        emmiter.onNext(new Pair(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), null));
        emmiter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS30S1300000_12 aOSubscribeS30S1300000_12, ObservableEmitter emitter) throws Throwable {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C539770KzU c539770KzULIZ = ((C539780KzV) aOSubscribeS30S1300000_12.l2).LIZIZ.LIZ(C539750KzS.LIZ((Bundle) aOSubscribeS30S1300000_12.l1, aOSubscribeS30S1300000_12.s0));
        if (c539770KzULIZ != null) {
            long j = c539770KzULIZ.LIZIZ;
            InputStream inputStream = c539770KzULIZ.LIZ;
            if (inputStream != null) {
                FileOutputStream fileOutputStream = new FileOutputStream((File) aOSubscribeS30S1300000_12.l3);
                Throwable th = null;
                try {
                    byte[] bArr = new byte[4096];
                    int i = inputStream.read(bArr);
                    int i2 = 0;
                    while (i >= 0) {
                        fileOutputStream.write(bArr, 0, i);
                        i2 += i;
                        i = inputStream.read(bArr);
                        emitter.onNext(Integer.valueOf((int) ((i2 * 100) / j)));
                    }
                    CloseableKt.closeFinally(fileOutputStream, null);
                    emitter.onComplete();
                    return;
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.cha1.do.FileDownloader$downloadObservable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th2;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                }
            }
            return;
        }
        emitter.onError(new IOException("InputStream return null."));
    }

    public static final void subscribe$0(AOSubscribeS30S1300000_12 aOSubscribeS30S1300000_12, final ObservableEmitter emitter) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strSubstring2 = aOSubscribeS30S1300000_12.s0;
        int lastIndex = StringsKt__StringsKt.getLastIndex(strSubstring2);
        while (true) {
            if (-1 < lastIndex) {
                if (strSubstring2.charAt(lastIndex) != '/') {
                    lastIndex--;
                } else {
                    strSubstring2 = strSubstring2.substring(lastIndex + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    break;
                }
            } else {
                break;
            }
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring2, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 1 && iLastIndexOf$default + 1 < strSubstring2.length()) {
            strSubstring = strSubstring2.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aOSubscribeS30S1300000_12.s0.hashCode());
        sb.append(strSubstring);
        String strRelease = StringBuilderCache.release(sb);
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aOSubscribeS30S1300000_12.l1);
        downloadTaskWith.url(aOSubscribeS30S1300000_12.s0);
        downloadTaskWith.savePath(((IMvThemeService) aOSubscribeS30S1300000_12.l2).videoEditDir());
        downloadTaskWith.monitorScene("birthday_user_avatar");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        downloadTaskWith.name(strRelease);
        final WeakReference weakReference = (WeakReference) aOSubscribeS30S1300000_12.l3;
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0Gim
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                OnProgressListener onProgressListener;
                if (downloadInfo != null && (onProgressListener = weakReference.get()) != null) {
                    onProgressListener.onProgress(downloadInfo.getDownloadProcess());
                }
                super.onProgress(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                OnProgressListener onProgressListener = weakReference.get();
                if (onProgressListener != null) {
                    onProgressListener.onProgress(100);
                }
                emitter.onNext(new File(entity.getSavePath(), entity.getName()).getAbsolutePath());
                emitter.onComplete();
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo entity, BaseException baseException) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                emitter.onError(new RuntimeException("download avatar fail"));
            }
        });
        downloadTaskWith.download();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS30S1300000_12(String str, String str2, Context context, IMvThemeService iMvThemeService, WeakReference<OnProgressListener> weakReference) {
        this.$t = weakReference;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = context;
        this.l3 = iMvThemeService;
    }
}
