package X;

import org.json.JSONObject;

/* renamed from: X.0P1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642400P1n {
    public static C642330P1g LIZLLL(JSONObject jSONObject) {
        C642330P1g c642330P1g = new C642330P1g(0);
        c642330P1g.LIZ = jSONObject.optInt("bitrate_kbps");
        c642330P1g.LIZJ = jSONObject.optInt("fps");
        c642330P1g.LIZLLL = jSONObject.optInt("height");
        c642330P1g.LJ = jSONObject.optInt("width");
        return c642330P1g;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0P2N LIZ(java.lang.String r6) {
        /*
            r3 = 0
            if (r6 == 0) goto Le
            boolean r1 = kotlin.text.StringsKt.isBlank(r6)
            r0 = 1
            if (r1 != r0) goto Le
        La:
            r5 = 0
            if (r0 == 0) goto L10
            return r5
        Le:
            r0 = 0
            goto La
        L10:
            X.0P2N r2 = new X.0P2N     // Catch: java.lang.Exception -> L41
            r2.<init>(r3)     // Catch: java.lang.Exception -> L41
            r2.LIZ = r6     // Catch: java.lang.Exception -> L41
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L41
            r1.<init>(r6)     // Catch: java.lang.Exception -> L41
            java.lang.String r0 = "rtc_business_id"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Exception -> L41
            r2.LIZIZ = r0     // Catch: java.lang.Exception -> L41
            java.lang.String r0 = "live_rtc_engine_config"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L32
            X.0P2M r0 = LIZIZ(r0)     // Catch: java.lang.Exception -> L41
            r2.LIZJ = r0     // Catch: java.lang.Exception -> L41
        L32:
            java.lang.String r0 = "live_rtc_video_param"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L40
            X.0P1r r0 = LIZJ(r0)     // Catch: java.lang.Exception -> L41
            r2.LIZLLL = r0     // Catch: java.lang.Exception -> L41
        L40:
            return r2
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.b.l.liv92.km.im.ba.par2.par.LiveRTCExtInfoParser"
            java.lang.String r2 = "pa"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parse exception "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveRTCExtInfoParser"
            X.C0P9S.LIZIZ(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C642400P1n.LIZ(java.lang.String):X.0P2N");
    }

    public static C0P2M LIZIZ(JSONObject jSONObject) {
        C0P2M c0p2m = new C0P2M(0);
        c0p2m.LIZIZ = jSONObject.optString("rtc_channel_id");
        c0p2m.LIZ = jSONObject.optString("rtc_app_id");
        c0p2m.LIZJ = jSONObject.optString("rtc_app_sign");
        c0p2m.LIZLLL = jSONObject.optString("rtc_token");
        c0p2m.LJ = jSONObject.optString("rtc_user_id");
        c0p2m.LJFF = jSONObject.optInt("rtc_user_id_mode");
        c0p2m.LJI = jSONObject.optInt("rtc_vendor");
        c0p2m.LJII = jSONObject.optString("user_id");
        return c0p2m;
    }

    public static C642440P1r LIZJ(JSONObject jSONObject) {
        C642440P1r c642440P1r = new C642440P1r(0);
        c642440P1r.LIZIZ = jSONObject.optInt("rtc_mix_type");
        c642440P1r.LIZLLL = jSONObject.optInt("rtc_video_param_mode");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rtc_video_param_1v1_client");
        if (jSONObjectOptJSONObject != null) {
            c642440P1r.LJFF = LIZLLL(jSONObjectOptJSONObject);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rtc_video_param_1v1_server");
        if (jSONObjectOptJSONObject2 != null) {
            c642440P1r.LJI = LIZLLL(jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rtc_mix_param");
        if (jSONObjectOptJSONObject3 != null) {
            C0P2Q c0p2q = new C0P2Q(0);
            c0p2q.LIZ = jSONObjectOptJSONObject3.optInt("video_bitrate_kbps");
            c0p2q.LIZIZ = jSONObjectOptJSONObject3.optString("task_id");
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("mix_video_param_server");
            if (jSONObjectOptJSONObject4 != null) {
                c0p2q.LIZJ = LIZLLL(jSONObjectOptJSONObject4);
            }
            c642440P1r.LIZ = c0p2q;
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rtc_performance_profiles");
        if (jSONObjectOptJSONObject5 != null) {
            C642600P2h c642600P2h = new C642600P2h(0);
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("rtc_performance_low");
            if (jSONObjectOptJSONObject6 != null) {
                c642600P2h.LIZ = LIZLLL(jSONObjectOptJSONObject6);
            }
            c642440P1r.LIZJ = c642600P2h;
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("rtc_video_param_server_define");
        if (jSONObjectOptJSONObject7 != null) {
            c642440P1r.LJ = LIZLLL(jSONObjectOptJSONObject7);
        }
        return c642440P1r;
    }
}
