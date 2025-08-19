package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0W3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821350W3u implements InterfaceC821240W3j {
    public static final C821350W3u LIZ = new C821350W3u();

    @Override // X.InterfaceC821240W3j
    public final void LIZ(C19342610f7 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("success", Boolean.valueOf(data.LIZ));
        eventJsonBuilder.addValuePair("result_count", Integer.valueOf(data.LIZIZ));
        eventJsonBuilder.addValuePair("is_loadmore", Boolean.valueOf(data.LIZJ));
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("contact_list_data_monitor", jSONObjectBuild, "com.ss.android.ugc.aweme.contact.monitor.ContactMonitor", "com.ss.android.ugc.aweme.contact.monitor.ContactMonitor", "monitorContactListDataLoad", "(Lcom/ss/android/ugc/aweme/contact/api/params/ContactListDataMonitorData;)V", "0");
    }

    @Override // X.InterfaceC821240W3j
    public final void LIZIZ(int i, int i2, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("result", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, Integer.valueOf(i2));
        if (str != null) {
            eventJsonBuilderNewBuilder.addValuePair("error_msg", str);
        }
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        c1285320jRXLIZ.LIZ = "contact_list_upload";
        c1285320jRXLIZ.LIZJ = eventJsonBuilderNewBuilder.build();
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
    }
}
