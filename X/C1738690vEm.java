package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;

/* renamed from: X.0vEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738690vEm {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String strLIZIZ = C1737230vCQ.LIZIZ();
        if (strLIZIZ == null) {
            IMLog.LIZJ("getFileDir failed");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append("im_common_res/");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str) {
        String[] list;
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (list = file.list()) == null || list.length == 0) {
            return false;
        }
        return true;
    }
}
