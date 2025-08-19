package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16FK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FK {
    public static final CopyOnWriteArrayList<C16FU> LIZ;

    static {
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.16FL
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                C16FJ c16fj;
                Long longOrNull;
                Object objCreateFailure;
                Map<String, Object> map;
                String jSONString;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    c16fj = new C16FJ();
                    String strOptStringOrNull = XCollectionsKt.optStringOrNull(params, "event_from", "");
                    String str = "";
                    if (strOptStringOrNull == null) {
                        strOptStringOrNull = "";
                    }
                    c16fj.LIZ(strOptStringOrNull);
                    String strOptStringOrNull2 = XCollectionsKt.optStringOrNull(params, "rate_id", "");
                    if (strOptStringOrNull2 != null) {
                        str = strOptStringOrNull2;
                    }
                    c16fj.LIZIZ = str;
                    c16fj.LIZJ = XCollectionsKt.optStringOrNull(params, "action_type", "");
                    c16fj.LIZLLL = XCollectionsKt.optStringOrNull(params, "updated_like_count", "");
                    String strOptStringOrNull3 = XCollectionsKt.optStringOrNull(params, "updated_reply_count", "");
                    if (strOptStringOrNull3 != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptStringOrNull3);
                    } else {
                        longOrNull = null;
                    }
                    c16fj.LJ = longOrNull;
                    c16fj.LJI = XCollectionsKt.optStringOrNull(params, "poi_enter_id", "");
                    c16fj.LJII = XCollectionsKt.optStringOrNull(params, "project_enter_id", "");
                    c16fj.LJIIIIZZ = XCollectionsKt.optStringOrNull(params, "comment_tab_enter_id", "");
                    try {
                        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(params, "user_info", null);
                        if (xReadableMapOptMap != null && (map = xReadableMapOptMap.toMap()) != null && (jSONString = FormatExtensionKtKt.toJSONString(map)) != null) {
                            objCreateFailure = (PoiSimpleUserStruct) GsonUtil.fromJson(jSONString, PoiSimpleUserStruct.class);
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.ev.rat4", "tratp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    c16fj.LJIIIZ = (PoiSimpleUserStruct) objCreateFailure;
                } else {
                    c16fj = new C16FJ();
                }
                if (StringsKt__StringsJVMKt.startsWith$default(c16fj.LIZ, "native_", false, 2, null)) {
                    return;
                }
                Iterator<C16FU> it = C16FK.LIZ.iterator();
                while (it.hasNext()) {
                    C16FU next = it.next();
                    try {
                        String eventName = jsEvent.getEventName();
                        switch (eventName.hashCode()) {
                            case -2083101142:
                                if (eventName.equals("poi_reply_rate")) {
                                    next.LIZLLL(c16fj);
                                    break;
                                }
                                break;
                            case -1426832257:
                                if (eventName.equals("poi_delete_rate")) {
                                    next.LIZIZ(c16fj);
                                    break;
                                }
                                break;
                            case -776016889:
                                if (eventName.equals("poi_anonymous_rate")) {
                                    next.LIZ(c16fj);
                                    break;
                                }
                                break;
                            case 1587958995:
                                if (eventName.equals("poi_like_rate")) {
                                    next.LIZJ(c16fj);
                                    break;
                                }
                                break;
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.u.ev.RateEventManager$rateJsbEventDispatcher$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        };
        EventCenter.registerJsEventSubscriber("poi_like_rate", jsEventSubscriber);
        EventCenter.registerJsEventSubscriber("poi_delete_rate", jsEventSubscriber);
        EventCenter.registerJsEventSubscriber("poi_anonymous_rate", jsEventSubscriber);
        EventCenter.registerJsEventSubscriber("poi_reply_rate", jsEventSubscriber);
        LIZ = new CopyOnWriteArrayList<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C16FX r10) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.ies.xbridge.event.Event r9 = new com.bytedance.ies.xbridge.event.Event
            java.lang.String r8 = r10.LIZ
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.ies.xbridge.ReadableMapImpl r7 = new com.bytedance.ies.xbridge.ReadableMapImpl
            X.16FJ r4 = r10.LIZIZ
            if (r4 == 0) goto La5
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r1 = r4.LIZ
            java.lang.String r0 = "event_from"
            r10.put(r0, r1)
            java.lang.String r1 = r4.LIZIZ
            java.lang.String r0 = "rate_id"
            r10.put(r0, r1)
            java.lang.String r1 = r4.LIZJ
            if (r1 == 0) goto L2f
            java.lang.String r0 = "action_type"
            r10.put(r0, r1)
        L2f:
            java.lang.String r1 = r4.LIZLLL
            if (r1 == 0) goto L38
            java.lang.String r0 = "updated_like_count"
            r10.put(r0, r1)
        L38:
            java.lang.Long r0 = r4.LJ
            if (r0 == 0) goto L45
            long r0 = r0.longValue()
            java.lang.String r5 = "updated_reply_count"
            r10.put(r5, r0)
        L45:
            java.lang.String r1 = r4.LIZ
            int r0 = r1.hashCode()
            switch(r0) {
                case -2087911637: goto L4f;
                case -1190441438: goto L61;
                case 647762188: goto L7c;
                case 702357888: goto L6a;
                default: goto L4e;
            }
        L4e:
            goto L8d
        L4f:
            java.lang.String r0 = "native_rate_list_feed_comments"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L8d
            java.lang.String r1 = r4.LJIIIIZZ
            if (r1 == 0) goto L8d
            java.lang.String r0 = "comment_tab_enter_id"
            r10.put(r0, r1)
            goto L8d
        L61:
            java.lang.String r0 = "native_poi"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L72
            goto L8d
        L6a:
            java.lang.String r0 = "native_rate_list_poi"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L8d
        L72:
            java.lang.String r1 = r4.LJI
            if (r1 == 0) goto L8d
            java.lang.String r0 = "poi_enter_id"
            r10.put(r0, r1)
            goto L8d
        L7c:
            java.lang.String r0 = "native_rate_list_goods"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L8d
            java.lang.String r1 = r4.LJII
            if (r1 == 0) goto L8d
            java.lang.String r0 = "project_enter_id"
            r10.put(r0, r1)
        L8d:
            com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct r4 = r4.LJIIIZ     // Catch: java.lang.Throwable -> Lab
            if (r4 == 0) goto La3
            java.lang.String r1 = "user_info"
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Throwable -> Lab
            org.json.JSONObject r0 = com.bytedance.fastgjson.FastJSONObject.anyToJSONObject(r0, r4)     // Catch: java.lang.Throwable -> Lab
            org.json.JSONObject r0 = r10.put(r1, r0)     // Catch: java.lang.Throwable -> Lab
        L9f:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lab
            goto Lbe
        La3:
            r0 = 0
            goto L9f
        La5:
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            goto Lbe
        Lab:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.u.ev.rat4"
            java.lang.String r0 = "tjson"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r0)
        Lbe:
            r7.<init>(r10)
            r9.<init>(r8, r2, r7)
            com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16FK.LIZ(X.16FX):void");
    }
}
