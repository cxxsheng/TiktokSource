package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317630kHe {
    public static AddictionMaskStructList LIZ() {
        String string = C1317600kHb.LJJJJJ.getString("key_activity_mask_aweme", "");
        if (string != null) {
            try {
                if (!StringsKt__StringsKt.isBlank(string)) {
                    AddictionMaskStructList addictionMaskStructList = (AddictionMaskStructList) GsonUtil.fromJson(string, AddictionMaskStructList.class);
                    if (addictionMaskStructList == null) {
                        return new AddictionMaskStructList();
                    }
                    return addictionMaskStructList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis13", "gacmasaw", "java/lang/Exception", ProfileManager.VERSION);
                C1317600kHb.LJJJJJ.erase("key_activity_mask_aweme");
                return new AddictionMaskStructList();
            }
        }
        return new AddictionMaskStructList();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C967050bAC LIZIZ() {
        /*
            com.bytedance.keva.Keva r2 = X.C1317600kHb.LJJJJJ
            java.lang.String r0 = "access$getSRepo$cp(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "key_elder_mode_dialog_config"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L48
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L29
            if (r0 != 0) goto L48
            X.0bJv r0 = new X.0bJv     // Catch: java.lang.Exception -> L29
            r0.<init>()     // Catch: java.lang.Exception -> L29
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L29
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L29
            goto L49
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis13"
            java.lang.String r2 = "geldmod1dicon"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<X.0bAC> r0 = X.C967050bAC.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "DisplayStatePersistence"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L48:
            r0 = 0
        L49:
            X.0bAC r0 = (X.C967050bAC) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317630kHe.LIZIZ():X.0bAC");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1317950kIA LIZJ() {
        /*
            com.bytedance.keva.Keva r2 = X.C1317600kHb.LJJJJJ
            java.lang.String r0 = "access$getSRepo$cp(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = "key_normal_mask_aweme"
            java.lang.String r0 = ""
            java.lang.String r5 = r2.getString(r1, r0)
            if (r5 == 0) goto L48
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Exception -> L29
            if (r0 != 0) goto L48
            X.0kIK r0 = new X.0kIK     // Catch: java.lang.Exception -> L29
            r0.<init>()     // Catch: java.lang.Exception -> L29
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L29
            java.lang.Object r0 = r1.fromJson(r5, r0)     // Catch: java.lang.Exception -> L29
            goto L49
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.dis13"
            java.lang.String r2 = "gnormasaw"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<X.0kIA> r0 = X.C1317950kIA.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r5)
            java.lang.String r0 = "DisplayStatePersistence"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L48:
            r0 = 0
        L49:
            X.0kIA r0 = (X.C1317950kIA) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1317630kHe.LIZJ():X.0kIA");
    }
}
