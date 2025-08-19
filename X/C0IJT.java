package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.OutputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJT {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append('/');
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera/");
        LIZ = StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String LIZ(Context context, Bitmap bitmap, String str) {
        if (bitmap == null || context == null) {
            return "";
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(BdMediaFileSystem.LIZ(context, strRelease, "image/png"));
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            bitmap.compress(compressFormat, 70, outputStreamOpenOutputStream);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ);
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.pos1", "saimg", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("save bitmap failure: ");
            sb3.append(e.getMessage());
            ALogger.d("ttlive_poster", StringBuilderCache.release(sb3));
            return "";
        }
    }
}
