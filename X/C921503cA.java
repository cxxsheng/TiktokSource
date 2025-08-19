package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03cA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C921503cA {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZ(C921203c7 bodyParams) throws JSONException {
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        JsonObject jsonObject = new JsonObject();
        C2FeedApiBodyExt.LLZILL.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_c2feed_flow_C2FeedApiBodyExt = MonsterSingleTon.com_ss_android_ugc_aweme_c2feed_flow_C2FeedApiBodyExt(true);
        if (setCom_ss_android_ugc_aweme_c2feed_flow_C2FeedApiBodyExt != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_c2feed_flow_C2FeedApiBodyExt) {
                if (((C2FeedApiBodyExt) obj).LJIILLIIL(bodyParams)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2FeedApiBodyExt c2FeedApiBodyExt = (C2FeedApiBodyExt) it.next();
                try {
                    c2FeedApiBodyExt.LJIILIIL(jsonObject, bodyParams);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.flo.c2f6", "cbo", "org/json/JSONException", ProfileManager.VERSION);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error_code", "1001");
                    jSONObject.put("error_class", c2FeedApiBodyExt.getId());
                    jSONObject.put("error_msg", e.getMessage());
                    ApmAgent.monitorEvent("c2_feed_body_error", jSONObject, null, null);
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        return jsonObject;
    }
}
