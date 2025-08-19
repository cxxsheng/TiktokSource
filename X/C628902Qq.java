package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C628902Qq {
    public static Map LIZ(List list) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        String parent;
        Application application;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        String parent2;
        HashMap map = new HashMap();
        Application application2 = C464250I2i.LJ;
        if (application2 != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application2)) != null && (parent = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent()) != null && (application = C464250I2i.LJ) != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(application, null)) != null && (parent2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getParent()) != null) {
            boolean z = true;
            long j = 0;
            long j2 = 0;
            long jCurrentTimeMillis = 0;
            long j3 = 0;
            long jCurrentTimeMillis2 = 0;
            for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{parent, parent2})) {
                ArrayList arrayList = new ArrayList();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                List<File> listLIZIZ = C627302Qa.LIZIZ(str, z);
                if (listLIZIZ != null) {
                    Iterator it = ((ArrayList) listLIZIZ).iterator();
                    while (it.hasNext()) {
                        File file = (File) it.next();
                        if (file.exists() && file.isFile()) {
                            j++;
                            String absolutePath = file.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) absolutePath, str, 0, false, 6, (Object) null);
                            String absolutePath2 = file.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            String strSubstring = absolutePath2.substring(iIndexOf$default + str.length(), file.getAbsolutePath().length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                j2++;
                                if (new Regex((String) it2.next()).matches(strSubstring)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("matches files : ");
                                    sb.append(strSubstring);
                                    LLog.LIZ("FastBootLauncher_ClearDataUtils", StringBuilderCache.release(sb), new Object[0]);
                                    String absolutePath3 = file.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                                    arrayList.add(absolutePath3);
                                }
                            }
                        }
                    }
                }
                jCurrentTimeMillis += System.currentTimeMillis() - jCurrentTimeMillis3;
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                List<File> listLIZIZ2 = C627302Qa.LIZIZ(str, true);
                if (listLIZIZ2 != null) {
                    Iterator it3 = ((ArrayList) listLIZIZ2).iterator();
                    while (it3.hasNext()) {
                        File file2 = (File) it3.next();
                        if (file2.exists() && file2.isFile() && !arrayList.contains(file2.getAbsolutePath())) {
                            j3++;
                            if (file2.isDirectory()) {
                                C627302Qa.LIZ(file2);
                            } else if (file2.exists() && file2.isFile()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        }
                    }
                }
                jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis4;
                z = true;
            }
            map.put("total_file_count", Long.valueOf(j));
            map.put("matches_exec_count", Long.valueOf(j2));
            map.put("matches_exec_cost_time", Long.valueOf(jCurrentTimeMillis));
            map.put("delete_exec_count", Long.valueOf(j3));
            map.put("delete_exec_cost_time", Long.valueOf(jCurrentTimeMillis2));
        }
        return map;
    }
}
