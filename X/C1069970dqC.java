package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Map;

/* renamed from: X.0dqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069970dqC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(BaseNotice baseNotice, String str, String str2) {
        C2242301Cin interactiveGeneralNoticeStruct;
        String strLJJIFFI;
        boolean z;
        Map<String, ? extends Map<String, String>> mapLIZJ;
        Map<String, String> map;
        if (baseNotice != null && (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) != null && (strLJJIFFI = interactiveGeneralNoticeStruct.LJJIFFI()) != null) {
            boolean z2 = true;
            if (strLJJIFFI.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (str2.length() <= 0) {
                    z2 = false;
                }
                if (z2) {
                    try {
                        if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
                            C2242301Cin interactiveGeneralNoticeStruct2 = baseNotice.getInteractiveGeneralNoticeStruct();
                            if (interactiveGeneralNoticeStruct2 == null || (mapLIZJ = interactiveGeneralNoticeStruct2.f4651t) == null) {
                                mapLIZJ = C2241731Chs.LIZJ(baseNotice);
                            }
                        } else {
                            mapLIZJ = (Map) GsonUtil.getGson().fromJson(strLJJIFFI, (Type) Map.class);
                        }
                        if (mapLIZJ == null || (map = mapLIZJ.get(str)) == null) {
                            return null;
                        }
                        return map.get(str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.int42", "gvafmp", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[Catch: Exception -> 0x007e, LOOP:0: B:24:0x0062->B:26:0x0068, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:10:0x0021, B:12:0x0027, B:14:0x002d, B:19:0x0044, B:21:0x0052, B:23:0x005a, B:24:0x0062, B:26:0x0068, B:16:0x0031, B:17:0x0036), top: B:54:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r7, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment.LIZ()
            if (r8 == 0) goto Lf6
            X.1Cin r0 = r8.getInteractiveGeneralNoticeStruct()
            if (r0 == 0) goto L8d
            java.lang.String r2 = r0.LJJIFFI()
            if (r2 == 0) goto L8d
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8d
            boolean r0 = com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment.LIZ()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L36
            X.1Cin r0 = r8.getInteractiveGeneralNoticeStruct()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L31
            java.util.Map<java.lang.String, ? extends java.util.Map<java.lang.String, java.lang.String>> r1 = r0.f4651t     // Catch: java.lang.Exception -> L7e
            if (r1 != 0) goto L44
        L31:
            java.util.Map r1 = X.C2241731Chs.LIZJ(r8)     // Catch: java.lang.Exception -> L7e
            goto L42
        L36:
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L7e
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L7e
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L7e
        L42:
            if (r1 == 0) goto L8d
        L44:
            java.lang.Object r0 = r1.get(r9)     // Catch: java.lang.Exception -> L7e
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L7e
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L7e
            if (r0 != 0) goto L8d
            java.lang.Object r0 = r1.get(r9)     // Catch: java.lang.Exception -> L7e
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8d
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Exception -> L7e
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L7e
        L62:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L7e
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> L7e
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Exception -> L7e
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L7e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L7e
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L7e
            r7.appendParam(r1, r0)     // Catch: java.lang.Exception -> L7e
            goto L62
        L7e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.soc.ut.int42"
            java.lang.String r2 = "agenmp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L8d:
            if (r8 == 0) goto Lf6
            X.1Cin r6 = r8.getInteractiveGeneralNoticeStruct()
            if (r6 == 0) goto Lcf
            int r1 = r8.getType()
            r0 = 454(0x1c6, float:6.36E-43)
            if (r1 != r0) goto Lcf
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Lcf
            long r1 = r0.getCreateTime()
            r4 = 0
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lcf
            long r2 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Lbf
            long r4 = r0.getCreateTime()
        Lbf:
            long r2 = r2 - r4
            r0 = 86400(0x15180, float:1.21072E-40)
            long r0 = (long) r0
            long r2 = r2 / r0
            int r0 = (int) r2
            java.lang.String r1 = "time_period"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r7.appendParam(r1, r0)
        Lcf:
            X.1Cin r0 = r8.getInteractiveGeneralNoticeStruct()
            if (r0 == 0) goto Lf6
            int r1 = r8.getType()
            r0 = 497(0x1f1, float:6.96E-43)
            if (r1 != r0) goto Lf6
            X.0B0K r1 = X.C0B0K.a
            java.lang.String r0 = "push"
            java.lang.Object r0 = r1.LIZ(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lf7
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lf7
            java.lang.String r1 = "click_push"
        Lf1:
            java.lang.String r0 = "message_enter_method"
            r7.appendParam(r0, r1)
        Lf6:
            return
        Lf7:
            java.lang.String r1 = "click_tab"
            goto Lf1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1069970dqC.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.String):void");
    }
}
