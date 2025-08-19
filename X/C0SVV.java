package X;

import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0SVV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVV {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(String imageBeatPath) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(imageBeatPath, "imageBeatPath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileUtils fileUtils = FileUtils.LIZ;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        fileUtils.getClass();
        if (!FileUtils.LJFF(applicationLIZIZ, imageBeatPath)) {
            return null;
        }
        try {
            String strLJIIIIZZ = FileUtils.LJIIIIZZ(imageBeatPath);
            C1370670lfC tag = C1370670lfC.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ImagesEditBeatHelper:getBeatsTrackerData] content: ");
            sb.append(strLJIIIIZZ);
            StringBuilderCache.release(sb);
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            boolean z3 = true;
            if (strLJIIIIZZ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1G59.LJI(tag, "[ImagesEditBeatHelper:getBeatsTrackerData] failed: content null");
                return null;
            }
            String strOptString = new JSONObject(strLJIIIIZZ).optString("time", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ImagesEditBeatHelper:getBeatsTrackerData] timeArray: ");
            sb2.append(strOptString);
            StringBuilderCache.release(sb2);
            if (strOptString != null && strOptString.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                C1G59.LJI(tag, "[ImagesEditBeatHelper:getBeatsTrackerData] failed: timeArray null");
                return null;
            }
            List list = (List) CukaieManifest.LJ().fromJson(strOptString, new TypeToken<List<? extends Float>>() { // from class: X.088B
            }.getType());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ImagesEditBeatHelper:getBeatsTrackerData] resultInMS: ");
            sb3.append(list);
            StringBuilderCache.release(sb3);
            if (list != null && !list.isEmpty()) {
                z3 = false;
            }
            if (z3) {
                C1G59.LJI(tag, "[ImagesEditBeatHelper:getBeatsTrackerData] failed: resultInS null");
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[ImagesEditBeatHelper:getBeatsTrackerData] duration: ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb4.append(", resultInMS: ");
            sb4.append(list);
            StringBuilderCache.release(sb4);
            return list;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.h.ima73", "gbea4tra7d", "java/lang/Exception", ProfileManager.VERSION);
            C1370670lfC c1370670lfC = C1370670lfC.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[ImagesEditBeatHelper:getBeatsTrackerData] error: ");
            sb5.append(e.getMessage());
            C1G59.LJI(c1370670lfC, StringBuilderCache.release(sb5));
            return null;
        }
    }
}
