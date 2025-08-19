package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.data.FeedDataHandleOptExp;
import com.ss.android.ugc.aweme.feed.data.ReplayFeedDataCollector;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cZ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020950cZ8 {
    public static final Map<String, InterfaceC1024010ce4> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        if (FeedDataHandleOptExp.LIZ()) {
            linkedHashMap.put("homepage_hot", new C20033813Kb());
        }
        C851880XNf.LIZ(new ReplayFeedDataCollector());
    }

    public static InterfaceC1024010ce4 LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!FeedDataHandleOptExp.LIZ()) {
            return null;
        }
        return (InterfaceC1024010ce4) ((LinkedHashMap) LIZ).get(eventType);
    }

    public static boolean LIZIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getScene(), "feed_share_scene_name") && Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot")) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(C1231970i3U panel, String scene) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        if (panel.getAdapter() != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(panel.getAdapter().getCount());
                sb.append("");
                map.put("data_size", StringBuilderCache.release(sb));
                map.put("stack", StringExtKt.LIZ(600, ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable())));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dat.FeedDataHandleController", "monitorFeedEmptyShow", "java/lang/Exception", ProfileManager.VERSION);
                C1240930iHw.LIZIZ.error("FeedDataHandleController", "monitorFeedEmptyShow  error ", e);
            }
        }
        map.put(Scene.SCENE_SERVICE, scene);
        String eventType = panel.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        LIZJ("empty_show", eventType, map);
    }

    public static void LIZJ(String errorType, String eventType, Map params) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            JSONObject jSONObject = new JSONObject(params);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, errorType);
            jSONObject.put("event_type", eventType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_data_error_monitor", jSONObject, "com.ss.android.ugc.aweme.feed.data.FeedDataHandleController", "com.ss.android.ugc.aweme.feed.data.FeedDataHandleController", "monitorFeedDataError", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
            C1240930iHw.LIZIZ.error("FeedDataHandleController ", "monitorFeedDataError errorType=" + errorType + ",event_type=" + eventType + ",msg= " + new JSONObject(params), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dat.FeedDataHandleController", "monitorFeedDataError", "java/lang/Throwable", ProfileManager.VERSION);
            C1240930iHw.LIZIZ.error("FeedDataHandleController", "monitorFeedDataError error", th);
        }
    }
}
