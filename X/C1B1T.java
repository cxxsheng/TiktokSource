package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1B1T, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1T {
    public static QPlayVM LIZLLL;
    public static WeakReference<QPlayVM> LJ;
    public static String LJFF;
    public static String LJI;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final C1B1T LIZ = new C1B1T();
    public static final C1B1W LIZIZ = C1B1W.a;
    public static final C1B1V LIZJ = C1B1V.a;
    public static boolean LJII = true;

    public static QPlayVM LIZ() {
        if (HotspotMemoryLeakFixAb.LIZ()) {
            WeakReference<QPlayVM> weakReference = LJ;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return LIZLLL;
    }

    public static String LIZIZ() {
        List listSplit$default;
        String str;
        String str2 = LJI;
        if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str;
    }

    public static boolean LIZJ() {
        String str;
        String str2;
        if (!LJIIIIZZ || (str = LJFF) == null || str.length() == 0 || (str2 = LJI) == null || str2.length() == 0) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        QPlayVM qPlayVMLIZ = LIZ();
        if (qPlayVMLIZ != null && (c1680020ti92 = qPlayVMLIZ.c) != null) {
            c1680020ti92.removeObserver(LIZIZ);
        }
        QPlayVM qPlayVMLIZ2 = LIZ();
        if (qPlayVMLIZ2 != null && (c1680020ti9 = qPlayVMLIZ2.n) != null) {
            c1680020ti9.removeObserver(LIZJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(int i, String str) {
        boolean z;
        String str2;
        LJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result_code", i);
        eventMapBuilderNewBuilder.appendParam("push_body", LJFF);
        String str3 = LJFF;
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str4 = null;
        if (!z) {
            try {
                String str5 = LJFF;
                if (str5 == null) {
                    str5 = "";
                }
                String strOptString = new JSONObject(str5).optString("open_url");
                Result.m1866constructorimpl(strOptString);
                str2 = strOptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.pus.HotSpotPushMonitor", "getPushSchema", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str2 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str2)) {
                str4 = str2;
            }
            str4 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("schema", str4);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("insert_aweme_id", LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_tab_push_inserted_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.push.HotSpotPushMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.push.HotSpotPushMonitor", "onHotSpotPushResult", "(ILjava/lang/String;)V", "0");
    }

    public static void LJFF(Fragment fragment, IHomePageRouteService iHomePageRouteService) {
        String string;
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        LJ();
        LJFF = PushService.createIPushApibyMonsterPlugin(false).getLatestPushBody();
        Bundle routeParams = iHomePageRouteService.getRouteParams();
        if (routeParams != null) {
            string = routeParams.getString("seed_gid_list");
        } else {
            string = null;
        }
        LJI = string;
        if (LIZJ()) {
            QPlayVM qPlayVMLIZ = LIZ();
            if (qPlayVMLIZ != null && (c1680020ti92 = qPlayVMLIZ.c) != null) {
                c1680020ti92.observe(fragment, LIZIZ);
            }
            QPlayVM qPlayVMLIZ2 = LIZ();
            if (qPlayVMLIZ2 != null && (c1680020ti9 = qPlayVMLIZ2.n) != null) {
                c1680020ti9.observe(fragment, LIZJ);
            }
        }
    }
}
