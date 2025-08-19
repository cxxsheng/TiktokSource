package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ori, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636870Ori {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static int LIZIZ = -1;

    public static void LIZLLL(int i) {
        try {
            LIZIZ = i;
            ALogger.i("LiveCrashTagRecorder", "update record code, current record code:" + i);
            LIZ(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv128", "ureocod", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", i + ":update record code error:" + e);
        }
    }

    public static void LIZ(int i) {
        try {
            if (i == LIZIZ) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((LinkedHashMap) LIZ).keySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.put((String) it.next(), "null");
                }
                Npth.addTags(linkedHashMap);
                ((LinkedHashMap) LIZ).clear();
                ALogger.i("LiveCrashTagRecorder", i + ":clear tag");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv128", "cletag1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", "clear tag error:" + e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(int i, Map outerMap) {
        Intrinsics.checkNotNullParameter(outerMap, "outerMap");
        try {
            if (i == LIZIZ) {
                for (Map.Entry entry : outerMap.entrySet()) {
                    LIZ.put(entry.getKey(), entry.getValue());
                }
                Npth.addTags(outerMap);
                ALogger.i("LiveCrashTagRecorder", i + ":record extra map");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv128", "rec", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", "record extra map error:" + e);
        }
    }

    public static void LIZIZ(int i, String tag, String tagValue) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tagValue, "tagValue");
        try {
            if (i == LIZIZ) {
                LIZ.put(tag, tagValue);
                Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(tag, tagValue)));
                ALogger.i("LiveCrashTagRecorder", i + ":record extra key value ");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.liv128", "rec", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveCrashTagRecorder", "record extra key value error:" + e);
        }
    }
}
