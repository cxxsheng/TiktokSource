package com.bytedance.android.live.core.monitor;

import X.C1430760nE7;
import android.os.SystemClock;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.crash.Ensure;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public abstract class BaseFeedMonitor extends BaseMonitor {
    public final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.0BRA
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public long LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType SERVICE_REQUEST_TYPE_LOADMORE;
        public static final RequestType SERVICE_REQUEST_TYPE_REFRESH;
        public final String type;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static {
            RequestType requestType = new RequestType("SERVICE_REQUEST_TYPE_REFRESH", 0, "refresh");
            SERVICE_REQUEST_TYPE_REFRESH = requestType;
            RequestType requestType2 = new RequestType("SERVICE_REQUEST_TYPE_LOADMORE", 1, "load_more");
            SERVICE_REQUEST_TYPE_LOADMORE = requestType2;
            RequestType[] requestTypeArr = {requestType, requestType2};
            $VALUES = requestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public RequestType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene SERVICE_SCENE_DRAWER;
        public static final Scene SERVICE_SCENE_INNER_DRAW;
        public static final Scene SERVICE_SCENE_ROOM_DRAW_SCHEMA;
        public static final Scene SERVICE_SCENE_SKYLIGHT;
        public final String desc;
        public final String scene;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getScene() {
            return this.scene;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("SERVICE_SCENE_INNER_DRAW", 0, "inner_draw", "内流");
            SERVICE_SCENE_INNER_DRAW = scene;
            Scene scene2 = new Scene("SERVICE_SCENE_DRAWER", 1, "drawer", "抽屉");
            SERVICE_SCENE_DRAWER = scene2;
            Scene scene3 = new Scene("SERVICE_SCENE_ROOM_DRAW_SCHEMA", 2, "live_merge", "直播广场");
            SERVICE_SCENE_ROOM_DRAW_SCHEMA = scene3;
            Scene scene4 = new Scene("SERVICE_SCENE_SKYLIGHT", 3, "skylight", "天窗");
            SERVICE_SCENE_SKYLIGHT = scene4;
            Scene[] sceneArr = {scene, scene2, scene3, scene4};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, String str2, String str3) {
            this.scene = str2;
            this.desc = str3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SubScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SubScene[] $VALUES;
        public static final SubScene SERVICE_SUB_SCENE_DRAWER_SJB;
        public static final SubScene SERVICE_SUB_SCENE_NONE;
        public final String desc;
        public final String subScene;

        public static EnumEntries<SubScene> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getSubScene() {
            return this.subScene;
        }

        public static SubScene[] values() {
            return (SubScene[]) $VALUES.clone();
        }

        static {
            SubScene subScene = new SubScene("SERVICE_SUB_SCENE_NONE", 0, "none", "无");
            SERVICE_SUB_SCENE_NONE = subScene;
            SubScene subScene2 = new SubScene("SERVICE_SUB_SCENE_DRAWER_SJB", 1, "drawer_sjb", "赛事抽屉");
            SERVICE_SUB_SCENE_DRAWER_SJB = subScene2;
            SubScene[] subSceneArr = {subScene, subScene2};
            $VALUES = subSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(subSceneArr);
        }

        public static SubScene valueOf(String str) {
            return (SubScene) Enum.valueOf(SubScene.class, str);
        }

        public SubScene(String str, int i, String str2, String str3) {
            this.subScene = str2;
            this.desc = str3;
        }
    }

    public final void LJIIZILJ() {
        this.LIZIZ = SystemClock.uptimeMillis();
    }

    public final void LJIJI(String requestType, Scene scene, SubScene subScene) {
        long jUptimeMillis;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(subScene, "subScene");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (this.LIZIZ > 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.LIZIZ;
        } else {
            jUptimeMillis = 0;
        }
        this.LIZIZ = 0L;
        BaseMonitor.LJIIL(jSONObject, "status_code", 0);
        BaseMonitor.LJIIL(jSONObject, "status", 0);
        BaseMonitor.LJIILJJIL(jSONObject, com.bytedance.scene.Scene.SCENE_SERVICE, scene.getScene());
        BaseMonitor.LJIILJJIL(jSONObject, "sub_scene", subScene.getSubScene());
        if (jUptimeMillis > 0) {
            BaseMonitor.LJIILIIL(jSONObject2, "latency", jUptimeMillis);
        }
        BaseMonitor.LJIILJJIL(jSONObject3, "request_type", requestType);
        LiveTracingMonitor.LIZLLL("ttlive_request_feed_api_all", LiveTracingMonitor.EventModule.FEED, LiveTracingMonitor.EventType.SERVER_API_CALL, jSONObject, jSONObject2, jSONObject3);
    }

    public final void LJIJ(Throwable th, String requestType, Scene scene, SubScene subScene) {
        String xTtLogId;
        C1430760nE7 response;
        int errorCode;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(subScene, "subScene");
        if (this.LIZIZ > 0) {
            SystemClock.uptimeMillis();
        }
        this.LIZIZ = 0L;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String message = null;
        if (th instanceof CustomApiServerException) {
            xTtLogId = ((CustomApiServerException) th).getXTtLogId();
        } else if ((th instanceof ResponseNoDataException) && (response = ((ResponseNoDataException) th).getResponse()) != null) {
            xTtLogId = response.logId;
        } else {
            xTtLogId = null;
        }
        if (th instanceof ApiServerException) {
            errorCode = ((ApiException) th).getErrorCode();
            message = ((ApiServerException) th).getErrorMsg();
        } else {
            if (th instanceof NetworkErrorException) {
                errorCode = ((NetworkErrorException) th).statusCode;
            } else if (th instanceof ApiException) {
                errorCode = ((ApiException) th).getErrorCode();
            } else {
                errorCode = 0;
            }
            if (th instanceof NetworkErrorException) {
                message = ((NetworkErrorException) th).getMessage();
            } else if (th instanceof Exception) {
                message = th.getMessage();
            }
        }
        BaseMonitor.LJIIL(jSONObject, "status_code", errorCode);
        BaseMonitor.LJIIL(jSONObject, "status", 1);
        BaseMonitor.LJIILJJIL(jSONObject, com.bytedance.scene.Scene.SCENE_SERVICE, scene.getScene());
        BaseMonitor.LJIILJJIL(jSONObject, "sub_scene", subScene.getSubScene());
        if (xTtLogId != null && xTtLogId.length() != 0) {
            BaseMonitor.LJIILJJIL(jSONObject3, "logId", xTtLogId);
        }
        if (message != null && message.length() != 0) {
            BaseMonitor.LJIILJJIL(jSONObject3, "error_msg", message);
        }
        BaseMonitor.LJIIL(jSONObject3, "error_code", errorCode);
        BaseMonitor.LJIILJJIL(jSONObject3, "request_type", requestType);
        if (this.LIZ.booleanValue() && th != null) {
            Ensure.ensureNotReachHere(new RuntimeException(th), "feed request loadMore error");
        }
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.FEED;
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.SERVER_API_CALL;
        LiveTracingMonitor.LIZLLL("ttlive_request_feed_api_error", eventModule, eventType, jSONObject, jSONObject2, jSONObject3);
        LiveTracingMonitor.LIZLLL("ttlive_request_feed_api_all", eventModule, eventType, jSONObject, jSONObject2, jSONObject3);
    }
}
