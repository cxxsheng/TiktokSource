package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437401gH {
    public static PushSettings LIZ;

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push_settings_cache_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings LIZ() {
        /*
            com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings r0 = X.C437401gH.LIZ
            if (r0 != 0) goto L4a
            com.bytedance.keva.Keva r2 = LIZIZ()
            java.lang.String r1 = "push_settings_cache"
            java.lang.String r0 = ""
            java.lang.String r6 = r2.getString(r1, r0)
            r5 = 0
            if (r6 == 0) goto L43
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L2c
            if (r0 != 0) goto L43
            X.01gI r0 = new X.01gI     // Catch: java.lang.Exception -> L2c
            r0.<init>()     // Catch: java.lang.Exception -> L2c
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L2c
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L2c
            java.lang.Object r0 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L2c
            goto L44
        L2c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.set.ut.pus24"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "can not read or parse data to PushSettings, content="
            java.lang.String r1 = O.O.C(r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L43:
            r0 = r5
        L44:
            com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings r0 = (com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings) r0
            if (r0 == 0) goto L4b
            X.C437401gH.LIZ = r0
        L4a:
            return r0
        L4b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C437401gH.LIZ():com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings");
    }

    public static void LIZJ(PushSettings pushSettings) {
        Intrinsics.checkNotNullParameter(pushSettings, "pushSettings");
        LIZ = pushSettings;
        try {
            LIZIZ().storeString("push_settings_cache", GsonUtil.toJson(pushSettings));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ut.pus24", "u", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("CommonKevaUtils", "can storeGsonObject PushSettings, key=push_settings_cache", e);
        }
    }
}
