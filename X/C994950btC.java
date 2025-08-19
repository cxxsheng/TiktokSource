package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonResourceConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0btC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994950btC {
    public static void LIZ(UrlModel urlModel) {
        Object objCreateFailure;
        String str;
        try {
            List<String> urlList = urlModel.getUrlList();
            if (urlList == null || (str = urlList.get(0)) == null) {
                str = "";
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".png", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".jpg", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".heic", false, 2, (Object) null)) {
                Lighten.load(C2227308hI.LIZ(urlModel)).download(new ImageDownloadListener() { // from class: X.0btF
                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onCanceled() {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onCompleted(File file) {
                        C441201gt.LIZ("coupon_dialog_background_preload", ProfileManager.VERSION, ProfileManager.VERSION);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                    public final void onFailed(Throwable th) {
                        C441201gt.LIZ("coupon_dialog_background_preload", "0", ProfileManager.VERSION);
                    }
                });
            } else {
                final Integer preloadMode = NearbyCommonResourceConfig.LIZ().getPreloadMode();
                if (preloadMode != null && preloadMode.intValue() == 2) {
                    DataSource<Void> dataSourcePrefetchImageToBitmapCache = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, null);
                    if (dataSourcePrefetchImageToBitmapCache != null) {
                        dataSourcePrefetchImageToBitmapCache.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0bzP
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onFailureImpl(DataSource<Void> dataSource) {
                                C441201gt.LIZ("coupon_dialog_background_preload", "0", String.valueOf(preloadMode));
                            }

                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onNewResultImpl(DataSource<Void> dataSource) {
                                C441201gt.LIZ("coupon_dialog_background_preload", ProfileManager.VERSION, String.valueOf(preloadMode));
                            }
                        }, UiThreadImmediateExecutorService.getInstance());
                    }
                } else {
                    Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap(new C422290GaO() { // from class: X.0btD
                        @Override // X.C422290GaO, com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            C441201gt.LIZ("coupon_dialog_background_preload", ProfileManager.VERSION, String.valueOf(preloadMode));
                        }

                        @Override // X.C422290GaO, com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            C441201gt.LIZ("coupon_dialog_background_preload", "0", String.valueOf(preloadMode));
                        }
                    });
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.res27", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C441201gt.LIZ("coupon_dialog_background_preload", "0", "unknown");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download fail for ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            CrashlyticsWrapper.log(4, "ResourcePreloadUtil", StringBuilderCache.release(sb));
        }
    }
}
