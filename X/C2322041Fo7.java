package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fo7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322041Fo7 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.google.gson.Gson r8, java.lang.Object r9) {
        /*
            com.google.gson.JsonNull r0 = com.google.gson.JsonNull.INSTANCE
            java.lang.String r7 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r8, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r6 = "preview_card_button"
            boolean r0 = X.C2342311Gfi.LIZLLL()
            java.lang.String r5 = "c.s.a.u.aw.l.uti.jso3"
            java.lang.String r4 = "1"
            java.lang.String r2 = "java/lang/Throwable"
            if (r0 == 0) goto L1e
            java.lang.String r7 = r8.toJson(r9)     // Catch: java.lang.Throwable -> L5e
            return r7
        L1e:
            if (r9 == 0) goto L5a
            java.lang.String r0 = r8.toJson(r9)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L5b
            goto L5a
        L27:
            r3 = move-exception
            java.lang.String r0 = "saf1tj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r5, r0, r2, r4)
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "scene"
            java.lang.String r0 = "toJson"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "tag"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "msg"
            java.lang.String r0 = r3.getMessage()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r2)
            java.lang.String r0 = "local_live_json_parse_error"
            X.C1002310c54.LIZJ(r0, r1)
        L5a:
            r0 = r7
        L5b:
            if (r0 == 0) goto L64
            return r0
        L5e:
            r1 = move-exception
            java.lang.String r0 = "saftj"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r2, r4)
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2322041Fo7.LIZJ(com.google.gson.Gson, java.lang.Object):java.lang.String");
    }

    public static Object LIZIZ(Gson gson, String str, Class classOfT, String businessTag) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        Intrinsics.checkNotNullParameter(businessTag, "businessTag");
        if (C2342311Gfi.LIZLLL()) {
            try {
                return gson.fromJson(str, classOfT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.uti.jso3", "saffj", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (str != null) {
            try {
                Object objFromJson = gson.fromJson(str, classOfT);
                if (objFromJson != null) {
                    return objFromJson;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.uti.jso3", "saf1fj", "java/lang/Throwable", ProfileManager.VERSION);
                C1002310c54.LIZJ("local_live_json_parse_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "fromJson"), TuplesKt.to("tag", businessTag), TuplesKt.to("msg", th2.getMessage())));
            }
        }
        return null;
    }

    public static final <T> T LIZ(Gson gson, String str, Type typeOfT, T t2, String businessTag) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(businessTag, "businessTag");
        if (C2342311Gfi.LIZLLL()) {
            try {
                t2 = (T) gson.fromJson(str, typeOfT);
                return t2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.uti.jso3", "saffj", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (str != null) {
            try {
                T t3 = (T) gson.fromJson(str, typeOfT);
                if (t3 != null) {
                    return t3;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.uti.jso3", "saf1fj", "java/lang/Throwable", ProfileManager.VERSION);
                C1002310c54.LIZJ("local_live_json_parse_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "fromJson"), TuplesKt.to("tag", businessTag), TuplesKt.to("msg", th2.getMessage())));
                return t2;
            }
        }
        return t2;
    }
}
