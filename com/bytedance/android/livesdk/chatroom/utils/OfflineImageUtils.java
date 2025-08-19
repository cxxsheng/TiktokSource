package com.bytedance.android.livesdk.chatroom.utils;

import X.C21248617yr;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.JsonReader;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_APK_SIZE_RESOURCE_OPT;
import com.bytedance.android.live.core.setting.LOCAL_TEST_USE_ONLINE_GECKO;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.gecko.offline.OfflineFactory;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.zip.ZipInputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class OfflineImageUtils {
    public static final OfflineImageUtils INSTANCE = new OfflineImageUtils();
    public static final String LIZ;

    static {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && iMiddleWareHostContext.isBoe()) {
            str = "tosv-boe.byted.org";
        } else {
            LOCAL_TEST_USE_ONLINE_GECKO.INSTANCE.getValue().booleanValue();
            str = "lf-webcast-sourcecdn-tos.bytegecko.com";
        }
        sb.append(str);
        sb.append("/obj/");
        IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext2 != null && iMiddleWareHostContext2.isBoe()) {
            str2 = "gecko-internal/10893";
        } else {
            LOCAL_TEST_USE_ONLINE_GECKO.INSTANCE.getValue().booleanValue();
            str2 = "byte-gurd-source/10181";
        }
        sb.append(str2);
        sb.append("/gecko/resource/webcast_native_resource_douyin");
        LIZ = StringBuilderCache.release(sb);
    }

    public final String getRealKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(key);
        return StringBuilderCache.release(sb);
    }

    public final Pair<Bitmap, String> getImgSrcOrUrl(String str) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        if (str == null) {
            return TuplesKt.to(null, null);
        }
        String realKey = getRealKey(str);
        File bigFile = OfflineFactory.INSTANCE.getBigFile(realKey);
        if (bigFile != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(bigFile.getAbsolutePath())) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_命中离线资源");
            ALogger.e("OfflineImageUtils", StringBuilderCache.release(sb));
            return TuplesKt.to(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, realKey);
        }
        return TuplesKt.to(null, realKey);
    }

    @JvmStatic
    public static final Uri getWebpUri(String key) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(key, "key");
        String realKey = INSTANCE.getRealKey(key);
        File bigFile = OfflineFactory.INSTANCE.getBigFile(realKey);
        if (bigFile != null) {
            uriFromFile = Uri.fromFile(bigFile);
        } else {
            uriFromFile = Uri.parse(realKey);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("离线文件地址为");
        sb.append(uriFromFile);
        ALogger.i("OfflineImageUtils", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(uriFromFile);
        return uriFromFile;
    }

    public final void loadOfflineImg(HSImageView hSImageView, String key) {
        Intrinsics.checkNotNullParameter(hSImageView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        loadImage(hSImageView, key);
    }

    public final boolean loadOfflineLottie(LottieAnimationView lottieAnimationView, String key) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return loadLottie(lottieAnimationView, key);
    }

    @JvmStatic
    public static final void loadAsyncGetResource(String key, OfflineResourceClient.LiveOfflineResourceCallback callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OfflineResourceClient.INSTANCE.loadAsyncGeckoAndCDN(INSTANCE.getRealKey(key), callback);
    }

    public final void loadLottieZipAndPlay(final LottieAnimationView lottieView, final String zipKey) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(zipKey, "zipKey");
        loadAsyncGetResource(zipKey, new OfflineResourceClient.LiveOfflineResourceCallback() { // from class: X.0s6W
            @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
            public final void onError(Throwable th) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download ");
                sb.append(zipKey);
                sb.append(" failed, ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                ALogger.e("OfflineImageUtils", StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.zip.ZipInputStream] */
            @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
            public final void onSuccess(String str) throws IOException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download ");
                sb.append(zipKey);
                sb.append(" success, filePath = ");
                sb.append(str);
                ALogger.i("OfflineImageUtils", StringBuilderCache.release(sb));
                OfflineImageUtils.INSTANCE.getClass();
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    try {
                        ?? zipInputStream = new ZipInputStream(new FileInputStream(str));
                        objectRef.element = zipInputStream;
                        LottieTask<LottieComposition> lottieTaskFromZipStream = LottieCompositionFactory.fromZipStream(zipInputStream, null);
                        final LottieAnimationView lottieAnimationView = lottieView;
                        lottieTaskFromZipStream.addListener(new LottieListener() { // from class: X.0s6Y
                            @Override // com.airbnb.lottie.LottieListener
                            public final void onResult(Object obj) throws IOException {
                                LottieComposition lottieComposition = (LottieComposition) obj;
                                if (lottieComposition != null) {
                                    lottieAnimationView.setComposition(lottieComposition);
                                    lottieAnimationView.loop(true);
                                    lottieAnimationView.playAnimation();
                                }
                                objectRef.element.close();
                            }
                        });
                        lottieTaskFromZipStream.addFailureListener(new LottieListener() { // from class: X.0s6X
                            @Override // com.airbnb.lottie.LottieListener
                            public final void onResult(Object obj) throws IOException {
                                String message;
                                Throwable th = (Throwable) obj;
                                objectRef.element.close();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("result:");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb2.append(message);
                                ALogger.d("OfflineImageUtils", StringBuilderCache.release(sb2));
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.OfflineImageUtils$loadLottieZipAndPlay$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        ZipInputStream zipInputStream2 = (ZipInputStream) objectRef.element;
                        if (zipInputStream2 != null) {
                            zipInputStream2.close();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("e:");
                        sb2.append(e.getMessage());
                        ALogger.d("OfflineImageUtils", StringBuilderCache.release(sb2));
                    }
                }
            }
        });
    }

    @JvmStatic
    public static final Uri getWebpUri(String geckoPath, String assetFilePath) {
        Intrinsics.checkNotNullParameter(geckoPath, "geckoPath");
        Intrinsics.checkNotNullParameter(assetFilePath, "assetFilePath");
        if (LIVE_APK_SIZE_RESOURCE_OPT.INSTANCE.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(geckoPath);
            sb.append(StringsKt__StringsKt.substringAfterLast$default(assetFilePath, '/', (String) null, 2, (Object) null));
            return getWebpUri(StringBuilderCache.release(sb));
        }
        Uri uri = Uri.parse(assetFilePath);
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public final void loadImage(HSImageView hSImageView, String str) {
        if (hSImageView != null && str != null && str.length() != 0) {
            Pair<Bitmap, String> imgSrcOrUrl = getImgSrcOrUrl(str);
            Bitmap first = imgSrcOrUrl.getFirst();
            String second = imgSrcOrUrl.getSecond();
            if (first != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_命中离线资源");
                ALogger.e("OfflineImageUtils", StringBuilderCache.release(sb));
                hSImageView.setImageBitmap(first);
                return;
            }
            if (second == null) {
                return;
            }
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(second));
            ImageUtil.LJ(hSImageView, iImageModel, 0);
        }
    }

    public final boolean loadLottie(LottieAnimationView lottieView, String key) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            final Pair<String, String> lottieFile = OfflineFactory.INSTANCE.getLottieFile(getRealKey(key));
            if (lottieFile == null) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(key);
            sb.append("_命中离线资源");
            ALogger.e("OfflineImageUtils", StringBuilderCache.release(sb));
            lottieView.setImageAssetsFolder(lottieFile.getFirst());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(lottieFile.getFirst());
            sb2.append('/');
            sb2.append(lottieFile.getSecond());
            lottieView.setAnimation(new JsonReader(new FileReader(StringBuilderCache.release(sb2))), key);
            lottieView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0MlY
                @Override // com.airbnb.lottie.ImageAssetDelegate
                public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(lottieFile.getFirst());
                    sb3.append('/');
                    sb3.append(lottieImageAsset.getFileName());
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb3));
                }
            });
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.off29", "lolot", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("OfflineImageUtils", th);
            return false;
        }
    }
}
