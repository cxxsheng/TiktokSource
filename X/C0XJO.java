package X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJO {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(FragmentActivity context, Uri uri) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bitmap bitmap = null;
        Throwable th = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream);
                            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        } finally {
                        }
                    } catch (Exception e) {
                        e = e;
                        bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentBitmapUtils", "gbitfuri", "java/lang/Exception", ProfileManager.VERSION);
                        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ("get bitmap from uri:" + uri + " failed");
                        commentLoggerBuilderLIZ.LJ("CommentBitmapUtils", "getBitmapFromUri");
                        commentLoggerBuilderLIZ.LJI = e;
                        commentLoggerBuilderLIZ.LIZLLL();
                        return bitmap;
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }
}
