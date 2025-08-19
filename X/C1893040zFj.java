package X;

import android.os.Build;
import android.os.Environment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS0S1011000_9;

/* renamed from: X.0zFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893040zFj {
    public static final HashMap<String, Integer> LIZ = new HashMap<>();

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        sb.append("/douyin/");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ() {
        if (CreativePermissionManager.LJFF(35, C2317371Fga.LIZ) || !C1894260zHh.LIZ() || Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        CreativeSecurityMonitorUtils.LIZIZ(false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0111 A[Catch: Exception -> 0x0116, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0116, blocks: (B:39:0x00b5, B:54:0x010a, B:57:0x0111), top: B:80:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(int r12, java.lang.String r13, android.graphics.Bitmap r14) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1893040zFj.LIZIZ(int, java.lang.String, android.graphics.Bitmap):java.lang.String");
    }

    @JvmStatic
    public static final String LJ(int i, String str, String str2, boolean z) {
        return LJFF(i, str, str2, z, false, null);
    }

    @JvmStatic
    public static final String LJFF(int i, String str, String str2, boolean z, boolean z2, String str3) {
        String strLIZ;
        if (z2) {
            strLIZ = LIZ();
        } else {
            strLIZ = C1893660zGj.LIZJ.LIZ(C2268221DjV.LIZIZ());
        }
        return LIZLLL(i, str, strLIZ, str2, str3, z);
    }

    @JvmStatic
    public static final String LIZLLL(int i, String str, String str2, String str3, String str4, boolean z) {
        boolean z2;
        if (str3 != null && str3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || LIZJ()) {
            return "";
        }
        HashMap<String, Integer> map = LIZ;
        if (map.size() > 50) {
            map.clear();
        }
        map.put(str3, Integer.valueOf(i));
        CreativeMonitorExperiment.LJII("av_extra_save_media", new ALambdaS0S1011000_9(str3, z, i, 1));
        String strLJIL = FileUtils.LJIL(C2268221DjV.LIZIZ(), str2, str, str3, str4, z);
        if (strLJIL == null) {
            return "";
        }
        return strLJIL;
    }
}
