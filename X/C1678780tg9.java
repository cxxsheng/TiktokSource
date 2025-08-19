package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678780tg9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, int i2, String str, EventJsonBuilder eventJsonBuilder) throws JSONException {
        JSONObject jSONObjectBuild;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("error_msg", str);
        JSONObject jSONObjectBuild2 = eventJsonBuilderNewBuilder.build();
        if (eventJsonBuilder != null) {
            jSONObjectBuild = eventJsonBuilder.build();
        } else {
            jSONObjectBuild = null;
        }
        ApmAgent.monitorStatusAndEvent("operate_local_database_fail", i2, jSONObjectBuild2, null, jSONObjectBuild);
    }

    public static void LIZ(String tag, int i, String str, int i2, int i3, int i4, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("err_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(i3));
        eventJsonBuilderNewBuilder.addValuePair("success_count", Integer.valueOf(i4));
        eventJsonBuilderNewBuilder.addValuePair("total", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("error_msg", str);
        ALog.e(tag, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()), th);
    }
}
