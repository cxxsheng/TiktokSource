package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ad.splash.core.SplashAdGradeRepertory;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.model.SplashAdRealtimeInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18SD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18SD {
    public static boolean LIZIZ() {
        ArrayList arrayList = (ArrayList) SplashAdRealtimeManager.LJ().LJIIIIZZ();
        if (arrayList.isEmpty()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            SplashAdRealtimeInfo splashAdRealtimeInfo = (SplashAdRealtimeInfo) it.next();
            if (jCurrentTimeMillis >= splashAdRealtimeInfo.LIZIZ() && jCurrentTimeMillis <= splashAdRealtimeInfo.LIZ()) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZ() {
        Lazy<SplashAdGradeRepertory> lazy = SplashAdGradeRepertory.LIZIZ;
        SplashAdGradeRepertory splashAdGradeRepertoryLIZ = C21324818Qp.LIZ();
        splashAdGradeRepertoryLIZ.getClass();
        List<C18SE> list = null;
        try {
            String string = splashAdGradeRepertoryLIZ.LIZIZ().getString("key_cache_grade_show_time", null);
            Intrinsics.checkNotNullExpressionValue(string, "gradeInfoRepo.getString(…HE_GRADE_SHOW_TIME, null)");
            list = (List) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<List<? extends C18SE>>() { // from class: X.089p
            }.getType());
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdGradeRepertory", "getSplashDisplayableTime", "java/lang/RuntimeException", ProfileManager.VERSION);
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C18SE c18se : list) {
            if (jCurrentTimeMillis >= c18se.LIZIZ() && jCurrentTimeMillis <= c18se.LIZ()) {
                return true;
            }
        }
        return false;
    }
}
