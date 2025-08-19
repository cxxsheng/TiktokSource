package X;

import O.O;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.0fec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139670fec {
    public static String LIZ(String str) {
        new StringBuilder();
        String path = FileHelper.getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getPath();
        String str2 = File.separator;
        if (str.length() == 0) {
            str = "default";
        }
        return O.C(path, str2, "ug_lottie_file", str2, str);
    }
}
