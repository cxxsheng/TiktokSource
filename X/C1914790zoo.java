package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.newdetail.task.TaskStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0zoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914790zoo {
    public static final /* synthetic */ int LJI = 0;
    public int LIZIZ;
    public boolean LJ;
    public boolean LJFF;
    public String LIZ = "";
    public final Map<String, String> LIZJ = new LinkedHashMap();
    public final Map<String, C1914830zos> LIZLLL = new LinkedHashMap();

    public final void LIZ() {
        String str;
        Object objCreateFailure;
        List list;
        TaskStatus taskStatus = TaskStatus.FAIL;
        TaskStatus taskStatus2 = TaskStatus.NOT_KNOWN;
        TaskStatus taskStatus3 = TaskStatus.SUCCESS;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lv1", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus3, new ArrayList()))), TuplesKt.to("lv2", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus3, new ArrayList()))), TuplesKt.to("lv3", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(taskStatus, new ArrayList()), TuplesKt.to(taskStatus2, new ArrayList()), TuplesKt.to(taskStatus3, new ArrayList()))));
        for (C1914830zos c1914830zos : ((LinkedHashMap) this.LIZLLL).values()) {
            Map map = (Map) mapMutableMapOf.get(c1914830zos.LIZIZ);
            if (map != null && (list = (List) map.get(c1914830zos.LIZJ)) != null) {
                if (c1914830zos.LIZJ.getValue() < taskStatus3.getValue()) {
                    taskStatus3 = c1914830zos.LIZJ;
                }
                list.add(c1914830zos.LIZ);
            }
        }
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LIZLLL("page_status", C1914840zot.LIZ(taskStatus3));
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str2 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lv1", "lv2", "lv3"})) {
                Map map2 = (Map) mapMutableMapOf.get(str2);
                if (map2 != null) {
                    JSONArray jSONArray = new JSONArray();
                    List list2 = (List) map2.get(TaskStatus.FAIL);
                    List list3 = (List) map2.get(TaskStatus.NOT_KNOWN);
                    TaskStatus taskStatus4 = TaskStatus.SUCCESS;
                    List list4 = (List) map2.get(taskStatus4);
                    if (list2 != null && list2.size() > 0) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            jSONArray.put((String) it.next());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append("_status");
                        c1909230zfq.LIZLLL(StringBuilderCache.release(sb), C1914840zot.LIZ(TaskStatus.FAIL));
                    } else if (list3 != null && list3.size() > 0) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            jSONArray.put((String) it2.next());
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append("_status");
                        c1909230zfq.LIZLLL(StringBuilderCache.release(sb2), C1914840zot.LIZ(TaskStatus.NOT_KNOWN));
                    } else if (list4 != null && list4.size() > 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str2);
                        sb3.append("_status");
                        c1909230zfq.LIZLLL(StringBuilderCache.release(sb3), C1914840zot.LIZ(taskStatus4));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str2);
                        sb4.append("_status");
                        c1909230zfq.LIZLLL(StringBuilderCache.release(sb4), "empty");
                    }
                    jSONObject.put(str2, jSONArray);
                }
            }
            c1909230zfq.LIZLLL("error_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.ta.poi95", "r", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(e);
        }
        if (this.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1909230zfq.LIZLLL("is_fmp_complete", str);
        if (!TextUtils.isEmpty(this.LIZ)) {
            String str3 = this.LIZ;
            Map<String, String> map3 = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map3, "builder.builder()");
            C1015280cPz.LIZJ(str3, map3);
            String str4 = this.LIZ;
            Map<String, String> map4 = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map4, "builder.builder()");
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((HashMap) map4).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
                HostServiceUtilsKt.LJIIIZ().LIZ(str4, jSONObject2, null);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.ta.poi95", "upsla", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(thM1869exceptionOrNullimpl, str4);
            }
        }
    }
}
