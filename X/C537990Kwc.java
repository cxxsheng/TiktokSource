package X;

import android.text.TextUtils;
import android.util.Base64;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0Kwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537990Kwc {
    public static final void LIZ(FragmentActivity mActivity, String imageUrl, C0RP3 listener) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new DownloadInfo();
        if (TextUtils.isEmpty(imageUrl)) {
            new BaseException(0, "url=null");
        }
        if (!NetworkUtils.isNetworkAvailable(mActivity)) {
            new BaseException(0, "network error");
        }
        byte[] bytes = imageUrl.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2316521FfD.c.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(strEncodeToString);
        File file = new File(StringBuilderCache.release(sb));
        DownloadTask downloadTaskWith = BaseDownloader.with(mActivity);
        downloadTaskWith.url(imageUrl);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getParent());
        sb2.append(str);
        downloadTaskWith.savePath(StringBuilderCache.release(sb2));
        downloadTaskWith.name(file.getName());
        downloadTaskWith.monitorScene("effect_image_resource_1");
        downloadTaskWith.mainThreadListener(listener);
        downloadTaskWith.retryCount(1);
        downloadTaskWith.download();
    }
}
