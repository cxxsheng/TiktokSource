package com.bytedance.android.ec.core.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class MonitorSceneWrapper {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final String getSceneName() {
        return this.LIZ;
    }

    public MonitorSceneWrapper(String sceneNameStr, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(sceneNameStr, "sceneNameStr");
        this.LIZ = sceneNameStr;
        this.LIZIZ = jSONObject;
    }

    public MonitorSceneWrapper(MonitorScenes scene, String str, JSONObject jSONObject) {
        String sceneName;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene.getSceneName());
            sb.append('_');
            sb.append(str);
            sceneName = StringBuilderCache.release(sb);
        } else {
            sceneName = scene.getSceneName();
        }
        this.LIZ = sceneName;
        this.LIZIZ = jSONObject;
    }
}
