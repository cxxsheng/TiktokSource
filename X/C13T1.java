package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13T1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13T1 {
    public static final C13T1 LIZ = new C13T1();

    public static Aweme LIZLLL(String aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            return (Aweme) GsonUtil.getGson().fromJson(aweme, Aweme.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "paaw", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return null;
        }
    }

    public static C613690NvQ LJ(String liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        try {
            return (C613690NvQ) GsonUtil.getGson().fromJson(liveData, C613690NvQ.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "palivd", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return null;
        }
    }

    public static String LIZ(String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String queryParameter = uri.getQueryParameter("feed_param_extra");
        if (queryParameter == null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_detail_continue_video_play", ProfileManager.VERSION);
                builderBuildUpon.appendQueryParameter("feed_param_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "apdetcon20plmex", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return schema;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(queryParameter);
            jSONObject2.put("enter_detail_continue_video_play", ProfileManager.VERSION);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            schema = LJFF(schema, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return schema;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "apdetcon20plmex", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
            return schema;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.Aweme LIZJ(java.lang.String r12) {
        /*
            java.lang.String r4 = "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6"
            java.lang.String r3 = "1"
            java.lang.String r0 = "videoData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r11 = 0
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> Le1
            java.lang.Class<X.0N4S> r0 = X.C0N4S.class
            java.lang.Object r5 = r1.fromJson(r12, r0)     // Catch: java.lang.Throwable -> Le1
            X.0N4S r5 = (X.C0N4S) r5     // Catch: java.lang.Throwable -> Le1
            if (r5 == 0) goto Le0
            X.13T1 r1 = X.C13T1.LIZ     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r5.LIZ()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto L28
            java.lang.String r6 = r0.getUrlKey()     // Catch: java.lang.Exception -> Led
        L24:
            r1.getClass()     // Catch: java.lang.Exception -> Led
            goto L2a
        L28:
            r6 = r11
            goto L24
        L2a:
            if (r6 == 0) goto L2d
            goto L2f
        L2d:
            r7 = r11
            goto L52
        L2f:
            java.lang.String r0 = "_"
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> Led
            r8 = 0
            r10 = 6
            r9 = r8
            java.util.List r2 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Led
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Exception -> Led
            r0 = r0 ^ 1
            if (r0 == 0) goto L2d
            int r1 = r2.size()     // Catch: java.lang.Exception -> Led
            r0 = 3
            if (r1 < r0) goto L2d
            r0 = 2
            java.lang.Object r7 = r2.get(r0)     // Catch: java.lang.Exception -> Led
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> Led
        L52:
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = new com.ss.android.ugc.aweme.feed.model.Aweme     // Catch: java.lang.Exception -> Led
            r6.<init>()     // Catch: java.lang.Exception -> Led
            java.lang.String r0 = r5.LIZLLL()     // Catch: java.lang.Exception -> Led
            if (r0 != 0) goto L5f
            java.lang.String r0 = ""
        L5f:
            r6.setAid(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.Video r2 = new com.ss.android.ugc.aweme.feed.model.Video     // Catch: java.lang.Exception -> Led
            r2.<init>()     // Catch: java.lang.Exception -> Led
            java.lang.String r0 = r5.LIZLLL()     // Catch: java.lang.Exception -> Led
            r2.setSourceId(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r5.LIZ()     // Catch: java.lang.Exception -> Led
            r2.setPlayAddr(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r1 = r2.getPlayAddr()     // Catch: java.lang.Exception -> Led
            if (r1 == 0) goto L82
            java.lang.String r0 = r5.LIZLLL()     // Catch: java.lang.Exception -> Led
            r1.setSourceId(r0)     // Catch: java.lang.Exception -> Led
        L82:
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r2.getPlayAddr()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto L8b
            r0.setRatio(r7)     // Catch: java.lang.Exception -> Led
        L8b:
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r5.LIZIZ()     // Catch: java.lang.Exception -> Led
            r2.setPlayAddrH265(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r1 = r2.getPlayAddrH265()     // Catch: java.lang.Exception -> Led
            if (r1 == 0) goto L9f
            java.lang.String r0 = r5.LIZLLL()     // Catch: java.lang.Exception -> Led
            r1.setSourceId(r0)     // Catch: java.lang.Exception -> Led
        L9f:
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r2.getPlayAddrH265()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto La8
            r0.setRatio(r7)     // Catch: java.lang.Exception -> Led
        La8:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.LIZJ()     // Catch: java.lang.Exception -> Led
            r2.setCover(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r5.LIZ()     // Catch: java.lang.Exception -> Led
            r1 = 0
            if (r0 == 0) goto Ldd
            java.lang.Integer r0 = r0.getWidth()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto Ldd
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> Led
        Lc0:
            r2.setWidth(r0)     // Catch: java.lang.Exception -> Led
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r5.LIZ()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto Ld3
            java.lang.Integer r0 = r0.getHeight()     // Catch: java.lang.Exception -> Led
            if (r0 == 0) goto Ld3
            int r1 = r0.intValue()     // Catch: java.lang.Exception -> Led
        Ld3:
            r2.setHeight(r1)     // Catch: java.lang.Exception -> Led
            r2.setRatio(r7)     // Catch: java.lang.Exception -> Led
            r6.setVideo(r2)     // Catch: java.lang.Exception -> Led
            goto Ldf
        Ldd:
            r0 = 0
            goto Lc0
        Ldf:
            return r6
        Le0:
            return r11
        Le1:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "pavi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)     // Catch: java.lang.Exception -> Led
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2)     // Catch: java.lang.Exception -> Led
            return r11
        Led:
            r2 = move-exception
            java.lang.String r1 = "malviawada"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13T1.LIZJ(java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    public static String LJFF(String str, String str2) {
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.areEqual("feed_param_extra", str3)) {
                builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        builderBuildUpon.appendQueryParameter("feed_param_extra", str2);
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZIZ(String schema, Map extra) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String queryParameter = uri.getQueryParameter("feed_param_extra");
        if (queryParameter == null) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : extra.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                builderBuildUpon.appendQueryParameter("feed_param_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "apdetfeparex", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return schema;
            }
        }
        try {
            JSONObject jSONObject2 = new JSONObject(queryParameter);
            for (Map.Entry entry2 : extra.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            schema = LJFF(schema, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return schema;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hy.xe.uti.dat6", "apdetfeparex", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
            return schema;
        }
    }
}
