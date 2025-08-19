package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.SicilyCarouselBarInfoStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08S4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08S4 {
    public static boolean LIZ(Aweme aweme) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowOnFeed: ");
        if (aweme == null || (obj = aweme.sicilyCarouselBarInfo) == null) {
            obj = "";
        }
        sb.append(obj);
        StringBuilderCache.release(sb);
        if (aweme != null && aweme.sicilyCarouselBarInfo != null) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Aweme aweme, String str) {
        String str2;
        String str3;
        if (aweme == null) {
            return;
        }
        SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct = aweme.sicilyCarouselBarInfo;
        LinkedHashMap linkedHashMap = null;
        if (sicilyCarouselBarInfoStruct != null && (str3 = sicilyCarouselBarInfoStruct.tracerInfo) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Iterator<String> itKeys = jSONObject.keys();
                linkedHashMap = new LinkedHashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str4 = next;
                    linkedHashMap.put(str4, jSONObject.opt(str4));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.con2.SicilyShootPositionController$Companion", "reportSicilyMarquee", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap();
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        if (Intrinsics.areEqual(str, "show")) {
            str2 = "carousel_bottom_bar_show";
        } else if (Intrinsics.areEqual(str, "click")) {
            str2 = "carousel_bottom_bar_click";
        } else {
            str2 = "";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.SicilyShootPositionController", "com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.SicilyShootPositionController$Companion", "reportSicilyMarquee", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
