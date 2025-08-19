package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0W3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821360W3v {
    public static final void LIZIZ(int i, String listType) {
        Intrinsics.checkNotNullParameter(listType, "listType");
        ApmAgent.monitorEvent("teen_list_empty", new JSONObject().put(listType, i), null, null);
    }

    public static final void LIZ(String enterFrom, List list) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme != null) {
                    boolean z = true;
                    if (aweme.teenVideo != 1) {
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("tns_itemID", aweme.getAid());
                        pairArr[1] = TuplesKt.to("tns_logId", aweme.getRequestId());
                        if (ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.CHILD) {
                            z = false;
                        }
                        pairArr[2] = TuplesKt.to("tns_parent_mode", Boolean.valueOf(z));
                        pairArr[3] = TuplesKt.to("enter_from", enterFrom);
                        LIZJ("aweme_video_not_teen", MapsKt__MapsKt.mapOf(pairArr));
                    }
                }
            }
        }
    }

    public static final void LIZJ(String event, Map<String, ? extends Object> valueMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(valueMap, "valueMap");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        int i = 0;
        for (Object obj : valueMap.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            Object value = entry.getValue();
            String str = (String) entry.getKey();
            if (value instanceof Integer) {
                eventJsonBuilderNewBuilder.addValuePair(str, (Integer) value);
            } else if (value instanceof Float) {
                eventJsonBuilderNewBuilder.addValuePair(str, (Float) value);
            } else if (value instanceof String) {
                eventJsonBuilderNewBuilder.addValuePair(str, (String) value);
            } else if (value instanceof Boolean) {
                eventJsonBuilderNewBuilder.addValuePair(str, (Boolean) value);
            } else if (value instanceof Long) {
                eventJsonBuilderNewBuilder.addValuePair(str, (Long) value);
            } else if (value instanceof Double) {
                eventJsonBuilderNewBuilder.addValuePair(str, (Double) value);
            }
            i = i2;
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        ApmAgent.monitorEvent(event, jSONObjectBuild, null, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObjectBuild.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilderNewBuilder.appendParam(next, jSONObjectBuild.get(next));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.quality.ApmMonitorUtilsKt", "com.ss.android.ugc.aweme.teen.quality.ApmMonitorUtilsKt", "monitorEvent", "(Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
