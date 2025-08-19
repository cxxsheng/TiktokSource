package com.bytedance.android.ec.hybrid.monitor;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class HybridMonitorSceneWrapper {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final Function0<Map<String, String>> LIZJ;

    public HybridMonitorSceneWrapper() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HybridMonitorSceneWrapper(String sceneNameStr, JSONObject jSONObject, Function0<? extends Map<String, String>> function0) {
        Intrinsics.checkNotNullParameter(sceneNameStr, "sceneNameStr");
        this.LIZ = sceneNameStr;
        this.LIZIZ = jSONObject;
        this.LIZJ = function0;
    }

    public HybridMonitorSceneWrapper(HybridMonitorScenes scene, String str, JSONObject jSONObject, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String sceneName;
        jSONObject = (i & 4) != 0 ? null : jSONObject;
        function0 = (i & 8) != 0 ? null : function0;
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
        this.LIZJ = function0;
    }
}
