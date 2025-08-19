package X;

import Y.ACallableS108S0200000_10;
import Y.ACallableS2S1110000_34;
import Y.AContinuationS679S0100000_34;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746240vQx {
    public final C0MGU LIZ;
    public InterfaceC1746250vQy LIZIZ;
    public final String LIZJ;

    public C1746240vQx(C0MGU downloadInfo) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        this.LIZ = downloadInfo;
        if (TextUtils.isEmpty(downloadInfo.LJ)) {
            strLJIIIZ = PlatformAbility.LIZIZ.getCommonFeed().LJIIIZ(C1740710vI2.LIZJ(), String.valueOf(System.currentTimeMillis()), false);
        } else {
            strLJIIIZ = downloadInfo.LJ;
        }
        this.LIZJ = strLJIIIZ;
    }

    public final void LIZ(InterfaceC1746250vQy interfaceC1746250vQy) {
        String str;
        this.LIZIZ = interfaceC1746250vQy;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadPath ");
        sb.append(this.LIZJ);
        IMLog.i(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LIZJ)) {
            interfaceC1746250vQy.LIZIZ(Reason.PARAM_ERROR);
            return;
        }
        if (!ImFrescoHelper.LJJIIJZLJL(this.LIZ.LIZJ)) {
            IMLog.i("isUrlModelValid");
            interfaceC1746250vQy.LIZIZ(Reason.PARAM_ERROR);
            return;
        }
        final UrlModel urlModel = this.LIZ.LIZJ;
        if (urlModel != null) {
            final boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
            final boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                Uri uri = Uri.parse(str);
                if (!TextUtils.isEmpty(uri.getPath()) && FileUtils.exists(uri.getPath())) {
                    String path = uri.getPath();
                    Intrinsics.checkNotNull(path);
                    String str2 = this.LIZJ;
                    Intrinsics.checkNotNull(str2);
                    boolean zLIZIZ = LIZIZ(path, str2, false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloadPicture res ");
                    sb2.append(zLIZIZ);
                    IMLog.i(StringBuilderCache.release(sb2));
                    if (zLIZIZ) {
                        InterfaceC1746250vQy interfaceC1746250vQy2 = this.LIZIZ;
                        if (interfaceC1746250vQy2 != null) {
                            interfaceC1746250vQy2.LIZ(this.LIZJ);
                            return;
                        }
                        return;
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("downloadPicture requestImage usePrivate ");
            sb3.append(zUserFrescoImPrivateCache);
            sb3.append(" useEncrypt ");
            sb3.append(zUserFrescoImEncryptCache);
            IMLog.i(StringBuilderCache.release(sb3));
            ImFrescoHelper.LJJJIL(urlModel, new InterfaceC1877440yqZ() { // from class: X.0vQz
                @Override // X.InterfaceC1877440yqZ
                public final void onFailure(RuntimeException e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("downloadPicture onFailure ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sb4.append(Unit.INSTANCE);
                    IMLog.i(StringBuilderCache.release(sb4));
                    InterfaceC1746250vQy interfaceC1746250vQy3 = this.LIZIZ;
                    if (interfaceC1746250vQy3 != null) {
                        interfaceC1746250vQy3.LIZIZ(Reason.NET_ERROR);
                    }
                }

                @Override // X.InterfaceC1877440yqZ
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    Bitmap underlyingBitmap;
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    String strLJJII = ImFrescoHelper.LJJII(urlModel, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
                    if (!StringUtils.isEmpty(strLJJII)) {
                        String strLJIL = ImFrescoHelper.LJIL(C1740710vI2.LIZJ(), strLJJII, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("requestImage imageAbsolutePath ");
                        sb4.append(strLJIL);
                        IMLog.i(StringBuilderCache.release(sb4));
                        ImTask.callInBackground("PictureDownloader_onSuccess", new ACallableS2S1110000_34(this, strLJIL, zUserFrescoImEncryptCache, 0)).continueWith(new AContinuationS679S0100000_34(this, 17), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                    CloseableReference<CloseableImage> result = dataSource.getResult();
                    Intrinsics.checkNotNull(result);
                    CloseableImage closeableImage = result.get();
                    if ((closeableImage instanceof CloseableBitmap) && (underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap()) != null) {
                        ImTask.callInBackground("PictureDownloader_onSuccess", new ACallableS108S0200000_10(this, underlyingBitmap, 3)).continueWith(new AContinuationS679S0100000_34(this, 18), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                    IMLog.i("requestImage bitmap == null ");
                    InterfaceC1746250vQy interfaceC1746250vQy3 = this.LIZIZ;
                    if (interfaceC1746250vQy3 == null) {
                        return;
                    }
                    interfaceC1746250vQy3.LIZIZ(Reason.SAVE_ERROR);
                }
            });
        }
    }

    public static boolean LIZIZ(String str, String str2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveImage filePath ");
        sb.append(str);
        sb.append(" useEncrypt ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        File file = new File(str2);
        if (!FileUtils.exists(str2)) {
            if (z) {
                return C1900090zR6.LJIJJ(str, file.getParent(), file.getName());
            }
            return FileUtils.copyFile(str, file.getParent(), file.getName());
        }
        return true;
    }
}
