package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346400DbH {
    public final Map<String, Object> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android"), TuplesKt.to("area_type", "104"), TuplesKt.to("page_name", "product_cart_page"));
    public final Set<String> LIZIZ = new LinkedHashSet();
    public final EventActionImpl LIZJ = new EventActionImpl();

    public final void LIZ(String name, String str, PageFinder pageFinder, Map params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C337620D5h.LIZJ(str) && CollectionsKt___CollectionsKt.contains(this.LIZIZ, str)) {
            return;
        }
        if (str != null) {
            this.LIZIZ.add(str);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ);
        linkedHashMap.putAll(params);
        this.LIZJ.nk0(pageFinder, name, linkedHashMap);
        if (Intrinsics.areEqual(name, "yata_cart_monitor")) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    jSONObject2.put((String) entry2.getKey(), entry2.getValue());
                }
                ApmAgent.monitorEvent(name, jSONObject, null, jSONObject2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.tra8.car18", "ract", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
