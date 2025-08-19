package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormatChecker;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537410Kvg {
    public static final void LIZ(String savePath, Context context, TimonMediaType mediaType, String crtToken, final Function1<? super Triple<Boolean, String, String>, Unit> onComplete) {
        Activity topActivity;
        String fileExtension;
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(crtToken, "crtToken");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (context == null || (topActivity = IMExtKt.LJIJI(context)) == null) {
            topActivity = ActivityStack.getTopActivity();
        }
        if (topActivity == null) {
            onComplete.invoke(new Triple(Boolean.FALSE, "activity is null", null));
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveToAlbum activity is null", null);
            C559630LqQ.LJFF("saveToAlbum activity is null", false, false, false, 14);
            return;
        }
        if (!FileUtils.LIZ(savePath)) {
            onComplete.invoke(new Triple(Boolean.FALSE, "!checkFileExists", null));
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveToAlbum !checkFileExists ");
            sb.append(savePath);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveToAlbum !checkFileExists ");
            sb2.append(savePath);
            C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
            return;
        }
        if (mediaType == TimonMediaType.VIDEO) {
            fileExtension = "mp4";
        } else {
            fileExtension = ImageFormatChecker.getImageFormat(savePath).getFileExtension();
            if (fileExtension == null && (fileExtension = DefaultImageFormats.JPEG.getFileExtension()) == null) {
                fileExtension = "jpeg";
            }
        }
        final File file = new File(savePath);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(topActivity));
        String str = File.separator;
        sb3.append(str);
        sb3.append(System.currentTimeMillis());
        sb3.append('.');
        sb3.append(fileExtension);
        final File file2 = new File(StringBuilderCache.release(sb3));
        FilesKt.copyTo$default(file, file2, true, 0, 4, null);
        C538250Kx2 c538250Kx2 = new C538250Kx2(mediaType);
        c538250Kx2.LIZLLL = file2;
        c538250Kx2.LIZIZ = file2.getName();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(Environment.DIRECTORY_DCIM);
        sb4.append(str);
        sb4.append("douyin");
        c538250Kx2.LJFF = StringBuilderCache.release(sb4);
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveToAlbum absolutePath ");
        sb5.append(file2.getAbsolutePath());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
        TimonMedia.insertAlbum(topActivity, c538250Kx2, crtToken, new TimonMediaCallback<Uri>() { // from class: X.0Kvh
            @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
            public final void LIZ(int i, Uri uri, String str2) {
                boolean z;
                String strRelease;
                IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("saveToAlbum result code ");
                ResultCode resultCode = ResultCode.RESULT_OK;
                sb6.append(resultCode.getValue());
                sb6.append(" data ");
                sb6.append(uri);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                if (i == resultCode.getValue()) {
                    z = true;
                    strRelease = "保存成功";
                } else {
                    z = false;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("保存失败 errorMsg = ");
                    sb7.append(str2);
                    sb7.append(" resultCode ");
                    sb7.append(i);
                    strRelease = StringBuilderCache.release(sb7);
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("saveToAlbum absolutePath ");
                sb8.append(file.getAbsolutePath());
                sb8.append(" msg ");
                sb8.append(strRelease);
                sb8.append(" isSuc ");
                sb8.append(z);
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb8), null);
                onComplete.invoke(new Triple<>(Boolean.valueOf(z), strRelease, file2.getAbsolutePath()));
            }
        });
    }
}
