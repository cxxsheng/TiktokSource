package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Kof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533060Kof {
    public static String LIZ = "";
    public static String LIZIZ = "";

    public static Pair LIZ() {
        try {
            if (Intrinsics.areEqual(LIZ, "")) {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath() + File.separator + "recommend_frame_upload";
            }
            if (Intrinsics.areEqual(LIZIZ, "")) {
                LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath() + File.separator + "recommend_frame_bach";
            }
            File file = new File(LIZ);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(LIZIZ);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            return new Pair(LIZ, LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.ut.rec81", "infrafica", "java/lang/Exception", ProfileManager.VERSION);
            PublishCheck.LJII("tarot initFrameFileCache " + e);
            return new Pair("", "");
        }
    }

    public static File LIZIZ(int i, String srcPath, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        String strSubstring = srcPath.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) srcPath, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) ".", false, 2, (Object) null)) {
            strSubstring = strSubstring.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, ".", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(File.separator);
        sb.append(strSubstring);
        sb.append('_');
        sb.append(i);
        sb.append(".jpg");
        File file = new File(StringBuilderCache.release(sb));
        C540660L2f.LJII(90, Bitmap.CompressFormat.JPEG, bitmap, file);
        return file;
    }
}
