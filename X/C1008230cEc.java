package X;

import O.O;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008230cEc {
    public static final C1008260cEf LIZ = new LruCache<String, Integer>() { // from class: X.0cEf
    };
    public static final C1008250cEe LIZIZ = new LruCache<String, Integer>() { // from class: X.0cEe
    };
    public static final C1008240cEd LIZJ = new LruCache<String, Integer>() { // from class: X.0cEd
    };
    public static final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("background_mask_color", 1);

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer LIZ(java.lang.String r7, boolean r8) {
        /*
            r5 = 0
            if (r7 != 0) goto L4
            return r5
        L4:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L3d
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt.LIZIZ()
            if (r0 == 0) goto L3d
            X.0cEd r1 = X.C1008230cEc.LIZJ
        L12:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L3a
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.BackgroundMaskOpt.LIZIZ()
            if (r0 == 0) goto L3a
            java.lang.String r2 = "key_my_color_Dark"
        L20:
            if (r8 == 0) goto L8b
            java.lang.Object r0 = r1.get(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L8a
            com.bytedance.keva.Keva r1 = X.C1008230cEc.LIZLLL
            java.lang.String r0 = "keva"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = ""
            java.lang.String r6 = r1.getString(r2, r0)
            if (r6 == 0) goto L47
            goto L40
        L3a:
            java.lang.String r2 = "key_my_color_Light"
            goto L20
        L3d:
            X.0cEe r1 = X.C1008230cEc.LIZIZ
            goto L12
        L40:
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L5e
            if (r0 != 0) goto L47
            goto L49
        L47:
            r0 = 1
            goto L4a
        L49:
            r0 = 0
        L4a:
            if (r0 != 0) goto L7d
            X.01TS r0 = new X.01TS     // Catch: java.lang.Exception -> L5e
            r0.<init>()     // Catch: java.lang.Exception -> L5e
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L5e
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L5e
            java.lang.Object r0 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L5e
            goto L7e
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.uti.BackGroundMaskColorHelper"
            java.lang.String r2 = "gcol"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L7d:
            r0 = r5
        L7e:
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L89
            java.lang.Object r5 = r0.get(r7)
            java.lang.Integer r5 = (java.lang.Integer) r5
            return r5
        L89:
            return r5
        L8a:
            return r0
        L8b:
            X.0cEf r0 = X.C1008230cEc.LIZ
            java.lang.Object r5 = r0.get(r7)
            java.lang.Integer r5 = (java.lang.Integer) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008230cEc.LIZ(java.lang.String, boolean):java.lang.Integer");
    }

    public static void LIZIZ(int i, String str, boolean z) {
        LruCache lruCache;
        String str2;
        if (str == null) {
            return;
        }
        if (TiktokSkinHelper.isNightMode() && BackgroundMaskOpt.LIZIZ()) {
            lruCache = LIZJ;
        } else {
            lruCache = LIZIZ;
        }
        if (TiktokSkinHelper.isNightMode() && BackgroundMaskOpt.LIZIZ()) {
            str2 = "key_my_color_Dark";
        } else {
            str2 = "key_my_color_Light";
        }
        if (z) {
            lruCache.put(str, Integer.valueOf(i));
            Keva keva = LIZLLL;
            Intrinsics.checkNotNullExpressionValue(keva, "keva");
            Map mapSnapshot = lruCache.snapshot();
            try {
                if (mapSnapshot == null) {
                    keva.erase(str2);
                    return;
                } else {
                    keva.storeString(str2, GsonUtil.toJson(mapSnapshot));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.BackGroundMaskColorHelper", "recordColor", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CommonKevaUtils", O.C("can storeGsonObject ", Map.class.getSimpleName(), ", key=", str2), e);
                return;
            }
        }
        LIZ.put(str, Integer.valueOf(i));
    }
}
