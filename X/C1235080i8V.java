package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.sfw.config.StrategiesCenter;
import com.bytedance.squirtle.security.sfw.event.SFWEventShare;
import com.bytedance.squirtle.security.sfw.scene.SceneIdentifyHelper;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0i8V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235080i8V {
    public final Set<String> LIZ;
    public final C1235170i8e LIZIZ = new C1235170i8e();
    public final C1235030i8Q LIZJ = new C1235030i8Q();
    public final Map<String, C1235290i8q> LIZLLL;
    public final SFWEventShare LJ;
    public final SceneIdentifyHelper LJFF;
    public final C1235100i8X LJI;
    public final StrategiesCenter LJII;

    public C1235080i8V(Context context, C1233800i6R c1233800i6R) {
        Map<String, Map<String, C5748025v>> mapLIZ;
        Map<String, C1235290i8q> mapLIZLLL;
        StrategiesCenter strategiesCenter = new StrategiesCenter();
        try {
            strategiesCenter.LIZ(context, c1233800i6R);
            this.LIZ = CollectionsKt___CollectionsKt.toSet(strategiesCenter.LIZIZ());
            C1235090i8W c1235090i8W = strategiesCenter.LIZ;
            if (c1235090i8W != null) {
                mapLIZLLL = c1235090i8W.LIZLLL();
            } else {
                mapLIZLLL = null;
            }
            this.LIZLLL = mapLIZLLL;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.Space", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LJII = strategiesCenter;
        C1235030i8Q c1235030i8Q = this.LIZJ;
        C1235090i8W c1235090i8W2 = strategiesCenter.LIZ;
        if (c1235090i8W2 != null) {
            mapLIZ = c1235090i8W2.LIZ();
        } else {
            mapLIZ = null;
        }
        C1235040i8R c1235040i8R = c1235030i8Q.LIZ;
        if (mapLIZ != null) {
            c1235040i8R.getClass();
            Iterator<Map.Entry<String, Map<String, C5748025v>>> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<Map.Entry<String, C5748025v>> it2 = it.next().getValue().entrySet().iterator();
                while (it2.hasNext()) {
                    Iterator<Map.Entry<String, String>> it3 = it2.next().getValue().LIZ().entrySet().iterator();
                    while (it3.hasNext()) {
                        String value = it3.next().getValue();
                        if (!TextUtils.isEmpty(value)) {
                            try {
                                AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                                Result.m1866constructorimpl(Boolean.valueOf(C721202kx.LIZIZ().preExecute(value)));
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.sf.lab.RulerParser", "bindRule", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }
            }
        }
        c1235040i8R.LIZ = mapLIZ;
        c1235030i8Q.LIZIZ.getClass();
        C1235170i8e c1235170i8e = this.LIZIZ;
        C1235090i8W c1235090i8W3 = this.LJII.LIZ;
        c1235170i8e.LJI = c1235090i8W3 != null ? c1235090i8W3.LIZJ() : null;
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZIZ.put("sfw_rule_version", String.valueOf(this.LJII.LIZLLL.LIZ));
        this.LJ = new SFWEventShare(this.LIZIZ, this);
        this.LJFF = new SceneIdentifyHelper(this.LIZIZ, this);
        this.LJI = new C1235100i8X(this.LIZIZ, this);
    }

    public final void onEvent(String str, String str2, Map<String, ?> map, String str3) {
        SFWEventShare sFWEventShare = this.LJ;
        if (sFWEventShare.LIZ) {
            long jNanoTime = System.nanoTime();
            if (!C1233680i6F.LIZ(str, str2)) {
                sFWEventShare.LIZ(str, str2, new C1235020i8P(str, str2, map, str3, System.currentTimeMillis(), C710202jB.LIZ()), jNanoTime);
            }
        }
    }

    public final void onEvent(String str, String str2, JSONObject jSONObject, String str3) {
        Object objCreateFailure;
        SFWEventShare sFWEventShare = this.LJ;
        if (sFWEventShare.LIZ) {
            long jNanoTime = System.nanoTime();
            if (!C1233680i6F.LIZ(str, str2)) {
                Object obj = null;
                if (jSONObject != null) {
                    try {
                        Gson gson = C1242220iK1.LIZ;
                        Object objLIZ = C1242220iK1.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Map.class);
                        if (!(objLIZ instanceof Map)) {
                            objLIZ = null;
                        }
                        objCreateFailure = (Map) objLIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.ev.SFWEventShare", "he", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                Map mapEmptyMap = (Map) obj;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                sFWEventShare.LIZ(str, str2, new C1235020i8P(str, str2, mapEmptyMap, str3, System.currentTimeMillis(), C710202jB.LIZ()), jNanoTime);
            }
        }
    }
}
