package X;

import android.content.Context;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sweep.tools.model.MemoryInfo;
import com.bytedance.sweep.tools.model.ObjectsInfo;
import com.google.gson.Gson;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ist, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263840ist {
    public static ObjectsInfo LIZIZ() {
        int i;
        ObjectsInfo objectsInfo = new ObjectsInfo(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1, -1, -1, -1, -1, -1L, -1L);
        if (LightLeakCanary.LIZ) {
            synchronized (LightLeakCanary.LJ) {
                if (!LightLeakCanary.LIZ) {
                    i = -1;
                } else {
                    C1263710isg c1263710isg = C1263740isj.LIZ;
                    i = InternalAppWatcher.LIZLLL.LIZLLL;
                }
            }
            objectsInfo.setActivityCount(i + r2.LIZLLL());
            objectsInfo.setFragmentCount(r2.LIZ() + r2.LJ());
            objectsInfo.setLeakActivityCount(r2.LIZLLL());
            objectsInfo.setLeakFragmentCount(r2.LJ());
        }
        if (JatoXL.isInited()) {
            objectsInfo.setViewCount(ViewInfoManager.getInstance().getActiveViewCount());
            objectsInfo.setLeakViewCount(ViewInfoManager.getInstance().getLeakedViewCount());
        }
        return objectsInfo;
    }

    @JvmStatic
    public static final void LIZ(Context context, String filePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            MemoryInfo memoryInfo = new MemoryInfo(null, null, null, null);
            memoryInfo.setObjectsInfo(LIZIZ());
            memoryInfo.setSqlMemoryInfo(C1263910it0.LIZIZ());
            memoryInfo.setAppMemorySummary(C1260030imk.LIZ());
            memoryInfo.setPidMemorySummary(C1260030imk.LIZJ());
            File file = new File(filePath);
            if (!file.exists()) {
                file.createNewFile();
            }
            String json = new Gson().toJson(memoryInfo);
            Intrinsics.checkNotNullExpressionValue(json, "Gson().toJson(memoryInfo)");
            FilesKt__FileReadWriteKt.writeText$default(file, json, null, 2, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.com.MemInfoDumper", "dum", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
