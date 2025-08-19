package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.ss.android.ugc.aweme.feed.monitor.PreviewTraceEvent;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904940ZVh {
    public static final C904940ZVh LIZ = new C904940ZVh();

    public static void LJ(JSONObject jSONObject) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_preview_holder_match", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "logPreviewHolderMatch", "(Lorg/json/JSONObject;)V", "0");
        C921750Zz8.LIZ("livesdk_live_preview_holder_match", jSONObject, null, null);
        PreviewTraceEvent previewTraceEvent = PreviewTraceEvent.VIEWHOLDER_NOT_MATCH;
        C2237541Cb7.LIZLLL(previewTraceEvent, jSONObject);
        C1289960jZ1.LIZ(previewTraceEvent.getType());
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        HashMap<? extends String, ? extends String> map;
        Map mapLIZIZ = LivePreviewTraceData.LIZIZ(aweme);
        Map mapLIZ = LivePreviewTraceData.LIZ(aweme);
        try {
            if (!(mapLIZIZ instanceof HashMap) || (map = (HashMap) mapLIZIZ) == null) {
                map = new HashMap<>();
            }
            eventMapBuilder.appendParam(map);
            eventMapBuilder.appendParam("behavior", mapLIZ);
            Result.m1866constructorimpl(eventMapBuilder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mon.liv179", "faw", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r3, org.json.JSONObject r4) {
        /*
            if (r4 == 0) goto L20
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L20
        L8:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L22
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L28
            java.lang.Object r0 = r4.get(r1)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L28
            r3.appendParam(r1, r0)     // Catch: java.lang.Throwable -> L28
            goto L8
        L20:
            r0 = 0
            goto L24
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L28
        L24:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L28
            return
        L28:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.mon.liv179"
            java.lang.String r2 = "fjsonob"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C904940ZVh.LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, org.json.JSONObject):void");
    }

    public final void LJFF(String position, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(position, "position");
        jSONObject.put("position", position);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_preview_json_parse_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "logPreviewJsonParseError", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        C921750Zz8.LIZ("livesdk_live_preview_json_parse_error", jSONObject, null, null);
        C2237541Cb7.LIZLLL(PreviewTraceEvent.JSON_PARSE_ERROR, jSONObject);
    }

    public final void LIZLLL(PreviewScene scene, String reason, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (jSONObject != null) {
            jSONObject.put(Scene.SCENE_SERVICE, scene.getScene());
            jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_preview_data_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "logPreviewDataFilter", "(Lcom/ss/android/ugc/aweme/live/monitor/PreviewScene;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        C921750Zz8.LIZ("livesdk_live_preview_data_filter", jSONObject, null, null);
        C2237541Cb7.LIZLLL(PreviewTraceEvent.INVALID_ROOM, jSONObject);
    }

    public static void LIZJ(Aweme aweme, String source, String reason, C904580ZTx sizeParams) throws JSONException {
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(sizeParams, "sizeParams");
        C904580ZTx c904580ZTx = C904580ZTx.LJIILLIIL;
        if (c904580ZTx != null && c904580ZTx.equals(sizeParams)) {
            return;
        }
        C904580ZTx.LJIILLIIL = sizeParams;
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_width", String.valueOf(sizeParams.LIZ)), TuplesKt.to("video_height", String.valueOf(sizeParams.LIZIZ)), TuplesKt.to("video_scale", String.valueOf(sizeParams.LIZ / sizeParams.LIZIZ)), TuplesKt.to("screen_width", String.valueOf(sizeParams.LIZJ)), TuplesKt.to("screen_height", String.valueOf(sizeParams.LIZLLL)), TuplesKt.to("screen_scale", String.valueOf(sizeParams.LIZJ / sizeParams.LIZLLL)), TuplesKt.to("player_width", String.valueOf(sizeParams.LJ)), TuplesKt.to("player_height", String.valueOf(sizeParams.LJFF)), TuplesKt.to("player_scale", String.valueOf(sizeParams.LJ / sizeParams.LJFF)), TuplesKt.to("top_margin", String.valueOf(sizeParams.LJI)), TuplesKt.to("layout_gravity", String.valueOf(sizeParams.LJII)), TuplesKt.to("is_in_game_cast", String.valueOf(sizeParams.LJIIIIZZ)), TuplesKt.to("sei_version", String.valueOf(sizeParams.LJIIIZ)), TuplesKt.to("is_surface_view_render", String.valueOf(sizeParams.LJIIJ)), TuplesKt.to("is_extra_render_enable", String.valueOf(sizeParams.LJIIJJI)), TuplesKt.to("viewpager_height", String.valueOf(sizeParams.LJIIL)), TuplesKt.to("bottom_space_height", String.valueOf(sizeParams.LJIILIIL)), TuplesKt.to("top_space_height", String.valueOf(sizeParams.LJIILJJIL)), TuplesKt.to("parent_height", String.valueOf(sizeParams.LJIILL)));
        Intrinsics.checkNotNull(mapHashMapOf, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        JSONObject jSONObject = new JSONObject(mapHashMapOf);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        jSONObject.put("source", source);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZIZ(eventMapBuilderNewBuilder, jSONObject);
        LIZ(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_preview_adjust_size", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "logPreviewAdjustSize", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/monitor/model/PreviewLiveSizeParams;)V", "0");
        C921750Zz8.LIZIZ("livesdk_live_preview_adjust_size", aweme, jSONObject);
        if (sizeParams.LJFF < sizeParams.LJ && sizeParams.LJI == 0) {
            pair = TuplesKt.to(Boolean.TRUE, "landscape and top == 0");
        } else {
            pair = TuplesKt.to(Boolean.FALSE, "");
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            if (sizeParams.LJFF < sizeParams.LJ && sizeParams.LJI == 0) {
                pair2 = TuplesKt.to(Boolean.TRUE, "landscape and top == 0");
            } else {
                pair2 = TuplesKt.to(Boolean.FALSE, "");
            }
            jSONObject.put("error", pair2.getSecond());
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
            LIZIZ(eventMapBuilderNewBuilder2, jSONObject);
            LIZ(eventMapBuilderNewBuilder2, aweme);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_preview_adjust_size_error", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "com.ss.android.ugc.aweme.feed.monitor.LivePreviewMonitor", "logPreviewAdjustSize", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/monitor/model/PreviewLiveSizeParams;)V", "0");
            PreviewTraceEvent previewTraceEvent = PreviewTraceEvent.PLAYER_SIZE_ERROR;
            C2237541Cb7.LIZJ(previewTraceEvent, aweme, jSONObject);
            C1289960jZ1.LIZ(previewTraceEvent.getType());
        }
    }
}
