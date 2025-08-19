package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0IXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472330IXk {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main");
        sb.append(".apk");
        LIZ = StringBuilderCache.release(sb);
    }

    public static File LIZJ() {
        String str = LIZ;
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        File file = new File(C481050Imy.LJIILIIL(C472290IXg.LIZIZ.LIZJ, "main", "", "local"), str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocalTestAPK=");
        sb.append(file.getPath());
        BdpLogger.i("StarkLauncher", StringBuilderCache.release(sb));
        return file;
    }

    public static boolean LIZ(MiniAppFileDao miniAppFileDao) {
        boolean z;
        if (LIZLLL(miniAppFileDao) && LIZJ().exists()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIsLocalTest=");
        sb.append(z);
        BdpLogger.i("StarkLauncher", StringBuilderCache.release(sb));
        return z;
    }

    public static String LIZIZ(MiniAppFileDao miniAppFileDao) {
        SchemaInfo schemaInfo;
        String strOptString = "";
        if (miniAppFileDao == null || (schemaInfo = miniAppFileDao.schema) == null) {
            return "";
        }
        JSONObject bdpLog = schemaInfo.getBdpLog();
        if (bdpLog != null) {
            strOptString = bdpLog.optString("launch_from");
        }
        if (TextUtils.isEmpty(strOptString)) {
            return miniAppFileDao.schema.getLaunchFrom();
        }
        return strOptString;
    }

    public static boolean LIZLLL(MiniAppFileDao miniAppFileDao) {
        String strLIZIZ = LIZIZ(miniAppFileDao);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch_from: ");
        sb.append(strLIZIZ);
        BdpLogger.d("StarkLauncher", StringBuilderCache.release(sb));
        if ("stark_debug".equals(strLIZIZ) || LJ(miniAppFileDao)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(MiniAppFileDao miniAppFileDao) {
        String strLIZIZ = LIZIZ(miniAppFileDao);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch_from: ");
        sb.append(strLIZIZ);
        BdpLogger.d("StarkLauncher", StringBuilderCache.release(sb));
        return "stark_sdk_tools".equals(strLIZIZ);
    }
}
