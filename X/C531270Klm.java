package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Klm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531270Klm {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZLLL(String str) {
        Long frescoCachePathExpiredTime = C1754270vdu.LIZ().getProxy().getFrescoCachePathExpiredTime(str);
        Intrinsics.checkNotNullExpressionValue(frescoCachePathExpiredTime, "getFrescoCachePathExpiredTime(...)");
        return frescoCachePathExpiredTime.longValue();
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.isDirectory()) {
                    LIZ(file2);
                }
            }
            if (file.listFiles() != null && file.listFiles().length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static ArrayList LIZJ(File file) {
        if (file == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            if (file.isFile()) {
                arrayList.add(file);
            } else {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        ArrayList arrayListLIZJ = LIZJ((File) it.next());
                        if (arrayListLIZJ != null) {
                            arrayList.addAll(arrayListLIZJ);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LJFF(String errMsg, String enterFrom) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public static void LJ(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ready", str2);
        if (str == null) {
            str = "";
        }
        map.put("name", str);
        C1866710yZG.LJFF("im_resources_ready_state_when_using", map);
    }

    public static void LIZIZ(File file, long j) {
        if (!file.exists()) {
            IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clean dir: ");
            sb.append(file.getAbsolutePath());
            sb.append(" not exists");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        if (j <= 0) {
            IMLog2.LIZ(IMModuleTag.DISK_OPT, "expiryDays <= 0", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(j);
        ArrayList arrayList = new ArrayList();
        IMModuleTag iMModuleTag2 = IMModuleTag.DISK_OPT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("deleteExpiredFiles:expiryTime = ");
        sb2.append(jCurrentTimeMillis);
        sb2.append("  ");
        sb2.append(file.getAbsolutePath());
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if (!file.isDirectory() && file.lastModified() <= jCurrentTimeMillis) {
            arrayList.add(file);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                ArrayList arrayListLIZJ = LIZJ((File) it.next());
                if (arrayListLIZJ != null) {
                    arrayListLIZJ.size();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayListLIZJ.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (((File) next).lastModified() <= jCurrentTimeMillis) {
                            arrayList2.add(next);
                        }
                    }
                    arrayList.addAll(arrayList2);
                }
            }
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.DISK_OPT;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("clean file: needDeleteFiles size = ");
        sb3.append(arrayList.size());
        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
        file.getAbsolutePath();
        arrayList.size();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C0HQ8.LJI((File) it3.next());
        }
        LIZ(file);
    }
}
