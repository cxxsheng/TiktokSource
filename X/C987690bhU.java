package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987690bhU {
    public static final Map<String, C960270azG> LIZ = new HashMap();

    public static void LIZJ(long j, boolean z, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("reuse", C987580bhJ.LIZ(z));
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_dual_lynx_first_frame", mapBuilder);
    }

    public static void LIZIZ(Aweme aweme, NearbyPageType pageType, C980760bWJ c980760bWJ, Boolean bool, String str) {
        String str2;
        String str3 = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(NearbyC2CardMobUtils.LIZJ(aweme, pageType, c980760bWJ));
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, ? extends String>>() { // from class: X.01m8
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            Object objFromJson = gson.fromJson(str, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.mob.nea125", "mfre2imsti", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String str4 = null;
        if (c980760bWJ != null) {
            str2 = c980760bWJ.b;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("groupon_session_id", str2);
        if (c980760bWJ != null) {
            str4 = c980760bWJ.c;
        }
        eventMapBuilderNewBuilder.appendParam("fresh_session_id", str4);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_right", str3);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("fresh_image_showtime", mapBuilder);
    }

    public static void LIZ(long j, boolean z, Integer num, boolean z2, boolean z3, int i, NearbyPageType pageType) {
        String str;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("first_pull", C987580bhJ.LIZ(z2));
        if (z3) {
            str = "2";
        } else if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("load_type", str);
        eventMapBuilderNewBuilder.appendParam("load_time", j);
        eventMapBuilderNewBuilder.appendParam("succeed", C987580bhJ.LIZ(z));
        eventMapBuilderNewBuilder.appendParam("order", num);
        eventMapBuilderNewBuilder.appendParam("type", i);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(pageType));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_dual_cover_img_monitor", mapBuilder);
    }
}
