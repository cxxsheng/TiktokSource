package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HQN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQN {
    public static final String LIZ(Context context, String content) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
        Intrinsics.checkNotNullExpressionValue(externalFilesDirs, "getExternalFilesDirs(...)");
        if (externalFilesDirs.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((!z) && externalFilesDirs[0] != null) {
            try {
                File file = new File(externalFilesDirs[0], "xplay_peformance.log");
                FileWriter fileWriter = new FileWriter(file, true);
                try {
                    fileWriter.append((CharSequence) content);
                    fileWriter.append((CharSequence) "\n");
                    CloseableKt.closeFinally(fileWriter, null);
                    return file.getAbsolutePath();
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.UtilsKt", "writeToExternalFile", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
