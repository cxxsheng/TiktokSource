package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737220vCP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List needSaveResourcesList) {
        File[] fileArrListFiles;
        String strReplace;
        Intrinsics.checkNotNullParameter(needSaveResourcesList, "needSaveResourcesList");
        HashMap map = new HashMap();
        Iterator it = needSaveResourcesList.iterator();
        while (it.hasNext()) {
            Resources resources = (Resources) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(resources.getId());
            sb.append("_");
            if (resources.getVersion() == null) {
                strReplace = null;
            } else {
                strReplace = resources.getVersion().replace(".", "_");
            }
            sb.append(strReplace);
            map.put(StringBuilderCache.release(sb), Boolean.TRUE);
        }
        File file = new File(C1737230vCQ.LIZJ("STORE"));
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            Iterator it2 = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                if (map.get(file2.getName()) == null) {
                    try {
                        FileUtils.clearDir(file2.getAbsolutePath());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(file2.getAbsolutePath()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.res13.res18", "delsur6res8", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c4 A[Catch: JSONException -> 0x01ee, TryCatch #8 {JSONException -> 0x01ee, blocks: (B:47:0x01a5, B:52:0x01c4, B:54:0x01ca, B:55:0x01d3, B:57:0x01d9, B:58:0x01e7, B:59:0x01ea, B:50:0x01b7, B:48:0x01af), top: B:92:0x01a5, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ca A[Catch: JSONException -> 0x01ee, TryCatch #8 {JSONException -> 0x01ee, blocks: (B:47:0x01a5, B:52:0x01c4, B:54:0x01ca, B:55:0x01d3, B:57:0x01d9, B:58:0x01e7, B:59:0x01ea, B:50:0x01b7, B:48:0x01af), top: B:92:0x01a5, inners: #4 }] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(java.lang.String r24, com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r25) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1737220vCP.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources):java.util.List");
    }
}
