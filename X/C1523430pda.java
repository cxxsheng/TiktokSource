package X;

import Y.ACallableS61S0300000_31;
import android.net.Uri;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interceptor.IPrefetchInterceptorService;
import com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl;
import com.ss.android.ugc.aweme.poi.experiment.LocalLifeGeckoSettings;
import com.ss.android.ugc.aweme.poi.experiment.LocalLifeTemplatePreOptimizeExperiment;
import com.ss.android.ugc.aweme.poi.experiment.PrefetchConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0pda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523430pda {
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static final C1523430pda LIZ = new C1523430pda();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();
    public static final ResourceLoaderService LJ = ResourceLoader.INSTANCE.with("default_bid", "default_bid");

    public final synchronized void LIZLLL() {
        PrefetchConfig prefetchConfig;
        List<String> localLife;
        if (!LIZLLL && !LocalLifeTemplatePreOptimizeExperiment.LIZ()) {
            LIZLLL = true;
            LocalLifeGeckoSettings localLifeGeckoSettings = (LocalLifeGeckoSettings) LocalLifeTemplatePreOptimizeExperiment.LIZ.getValue();
            if (localLifeGeckoSettings != null && (prefetchConfig = localLifeGeckoSettings.getPrefetchConfig()) != null && (localLife = prefetchConfig.getLocalLife()) != null && (true ^ localLife.isEmpty())) {
                LIZJ(localLife);
            }
        }
    }

    public static String LIZ(String str) {
        Object objCreateFailure;
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter("channel");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.lif7", "gqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public static Map LIZIZ(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            String strLIZ = LIZ((String) obj);
            Object arrayList = linkedHashMap.get(strLIZ);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strLIZ, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    public static void LIZJ(List list) {
        Object objLIZLLL;
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((LinkedHashMap) LIZIZ(list)).entrySet()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                CopyOnWriteArrayList<String> copyOnWriteArrayList = LIZIZ;
                if (!copyOnWriteArrayList.contains(str)) {
                    arrayList.add(CollectionsKt___CollectionsKt.first(list2));
                    copyOnWriteArrayList.add(str);
                }
            }
            if (!arrayList.isEmpty()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrefetchInterceptorService.class, false);
                if (serviceFromMap != null) {
                    objLIZLLL = (IPrefetchInterceptorService) serviceFromMap;
                } else {
                    objLIZLLL = PrefetchInterceptorServiceImpl.LIZLLL();
                }
                Task.call(new ACallableS61S0300000_31(arrayList, objLIZLLL, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "gecko_res_opt")), 3), Task.BACKGROUND_EXECUTOR);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.lif7", "pre1dow1lotem4", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "LifeServiceGeckoResOptManager preDownLoadTemplates error");
        }
    }

    public static void LJ(String str, ResourceInfo resourceInfo, int i, String str2) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", queryParameter);
            jSONObject.put("code", i);
            jSONObject.put("errorMsg", str2);
            jSONObject.put("strategy", "preDownload");
            if (resourceInfo != null) {
                jSONObject.put("version", resourceInfo.getVersion());
            }
            C1002310c54.LIZLLL("local_life_gecko_prefetch", jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.lif7", "trae", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
