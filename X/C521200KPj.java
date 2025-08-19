package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521200KPj {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        if (EmojiServiceProxy.get().LJIILIIL(str)) {
            if (TextUtils.isEmpty(str) || !FileHelper.LIZ(str)) {
                return false;
            }
        } else if (TextUtils.isEmpty(str) || !BdFileSystem.isUriExists(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) {
            return false;
        }
        return true;
    }

    public static String LIZ(Context context, String name, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "video_publish_cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            sb.append(absolutePath);
            sb.append('/');
            sb.append(name);
            sb.append(".mp4");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "picture_publish_cache");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String absolutePath2 = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        sb2.append(absolutePath2);
        sb2.append('/');
        sb2.append(name);
        sb2.append(".jpg");
        return StringBuilderCache.release(sb2);
    }
}
