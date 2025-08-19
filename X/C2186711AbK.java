package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186711AbK {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb.append("/clonex/picture/");
        String dirpath = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(dirpath, "dirpath");
        C629502Qw.LIZ(new File(dirpath));
    }

    public static String LIZIZ(Context context, Bitmap bitmap, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bitmap == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb.append("/clonex/picture/");
        sb.append(j);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists() && !file.mkdirs()) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file.getPath());
        sb2.append('/');
        sb2.append(System.currentTimeMillis());
        sb2.append(".jpeg");
        String strRelease = StringBuilderCache.release(sb2);
        C2186281Aad.LIZ("根据拍照返回key 获取图片完成");
        C382060Erh.LIZ(bitmap, strRelease);
        String string = new File(strRelease).toURI().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
