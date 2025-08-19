package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823300WBh {
    public static final void LIZ(JSONObject jSONObject, Function2<? super String, Object, Unit> handler) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                handler.invoke(key, jSONObject.get(key));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.ut.JsonUtilsKt", "foea", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            BulletLogger.INSTANCE.printLog(O.C("JsonUtils.forEach ", thM1869exceptionOrNullimpl.getMessage()), LogLevel.E, "Monitor");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(org.json.JSONObject r3, org.json.JSONObject r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 == 0) goto L21
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L21
        Ld:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r4.opt(r1)     // Catch: java.lang.Throwable -> L29
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L29
            goto Ld
        L21:
            r0 = 0
            goto L25
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
        L25:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.bul.se.mon.ut.JsonUtilsKt"
            java.lang.String r2 = "wra"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3c:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L55
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r1 = "JsonUtils.wrap "
            java.lang.String r0 = r0.getMessage()
            java.lang.String r2 = O.O.C(r1, r0)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.E
            java.lang.String r0 = "Monitor"
            r3.printLog(r2, r1, r0)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C823300WBh.LIZIZ(org.json.JSONObject, org.json.JSONObject):void");
    }
}
