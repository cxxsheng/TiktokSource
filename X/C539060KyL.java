package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539060KyL {
    public static final /* synthetic */ int LIZ = 0;

    public static C539050KyK LIZ(Context context, String extension) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extension, "extension");
        if (FileHelper.LJIILL() && FileHelper.LJIILLIIL()) {
            String parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParent();
            if (parent == null) {
                return new C539050KyK(JSBImageResultCode.NO_EXTERNAL_STORAGE, (String) null, 6);
            }
            File file = new File(parent, "DY_MUSIC");
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            String absolutePath = file.getAbsolutePath();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('.');
            sb.append(extension);
            File file2 = new File(absolutePath, StringBuilderCache.release(sb));
            if (file2.exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(UUID.randomUUID());
                String strRelease = StringBuilderCache.release(sb2);
                String absolutePath2 = file.getAbsolutePath();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append('.');
                sb3.append(extension);
                file2 = new File(absolutePath2, StringBuilderCache.release(sb3));
            }
            JSBImageResultCode code = JSBImageResultCode.SUCCESS;
            Intrinsics.checkNotNullParameter(code, "code");
            return new C539050KyK(code, code.getMsg(), file2);
        }
        return new C539050KyK(JSBImageResultCode.NO_EXTERNAL_STORAGE, (String) null, 6);
    }
}
