package X;

import com.bytedance.apm.ApmAgent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FO2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FO2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, int i2, String activityId, String container) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(container, "container");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("create_result", i);
        jSONObject.put("load_result", i2);
        jSONObject.put("activity_id", activityId);
        jSONObject.put("container", container);
        ApmAgent.monitorEvent("campaign_view_load_result", jSONObject, new JSONObject(), new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "originSchema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "realSchema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "activityId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r0 = "origin_schema"
            r5.put(r0, r8)
            java.lang.String r0 = "result_code"
            r5.put(r0, r6)
            java.lang.String r0 = "fail_code"
            r5.put(r0, r7)
            java.lang.String r0 = "real_schema"
            r5.put(r0, r9)
            java.lang.String r0 = "activity_id"
            r5.put(r0, r10)
            com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper r0 = com.ss.android.ugc.aweme.campaign_impl.FlowerRouterOpenHelper.LJ()     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L49
            boolean r1 = r0.isLuckyDogSchema(r9)     // Catch: java.lang.Exception -> L3d
            r0 = 1
            if (r1 != r0) goto L49
            java.lang.String r1 = "ug"
            goto L4b
        L3d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.spe.ut.flo40"
            java.lang.String r2 = "mgrea1scres"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L49:
            java.lang.String r1 = "flower"
        L4b:
            java.lang.String r0 = "container"
            r5.put(r0, r1)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "campaign_get_real_schema_result"
            com.bytedance.apm.ApmAgent.monitorEvent(r0, r5, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FO2.LIZ(int, int, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
