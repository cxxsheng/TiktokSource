package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.sharemergepage.util.ShareMergeDownloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.io.FileInputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.text.Charsets;

/* renamed from: X.0HUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445990HUc {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(File file, String str) throws Throwable {
        boolean z;
        FileInputStream fileInputStream;
        if (!file.exists()) {
            IMLog.e(ShareMergeDownloader.LIZIZ, "decrypt can't start since src/des error");
            return null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        try {
            if (z) {
                IMLog.i(ShareMergeDownloader.LIZIZ, "secretKey empty");
                return null;
            }
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Exception e) {
                e = e;
            }
            try {
                byte[] bytes = ByteStreamsKt.readBytes(fileInputStream);
                if (str == null) {
                    str = "";
                }
                String str2 = new String(C445980HUb.LIZIZ(bytes, str), Charsets.UTF_8);
                fileInputStream.close();
                return str2;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.uti.ShareMergeDownloader$CheckLocalFile", "dec1fi", "java/lang/Exception", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }
}
