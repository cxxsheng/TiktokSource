package X;

import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iM1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243460iM1 {
    public static C1243470iM2 LIZ;
    public static final Map<String, C1243480iM3> LIZIZ;

    static {
        new C1243470iM2(new Function1<String, JsonObject>() { // from class: X.0XDv
            @Override // kotlin.jvm.functions.Function1
            public final JsonObject invoke(String str) throws IOException {
                InputStream inputStreamOpen;
                Resources resources;
                AssetManager assets;
                if (!(!Intrinsics.areEqual(str, "timon_config"))) {
                    try {
                        Application application = TMEnv.LJ;
                        if (application != null && (resources = application.getResources()) != null && (assets = resources.getAssets()) != null) {
                            inputStreamOpen = assets.open("timon_config.json");
                        } else {
                            inputStreamOpen = null;
                        }
                        try {
                            try {
                                JsonObject jsonObject = (JsonObject) TMInjection.LIZ().fromJson(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen))), JsonObject.class);
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                }
                                return jsonObject;
                            } catch (IOException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.timonbase.con1.TMLocalSettingLoader", "inv1", "java/io/IOException", ProfileManager.VERSION);
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                    return null;
                                }
                                return null;
                            }
                        } finally {
                        }
                    } catch (IOException e2) {
                        e = e2;
                        inputStreamOpen = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        });
        LIZIZ = new LinkedHashMap();
    }

    public static JsonObject LIZIZ(String str) {
        JsonObject jsonObjectInvoke;
        C1243470iM2 c1243470iM2 = LIZ;
        if (c1243470iM2 == null || (jsonObjectInvoke = c1243470iM2.invoke(str)) == null) {
            return null;
        }
        return jsonObjectInvoke;
    }

    public static JsonObject LIZ(String str) {
        JsonObject jsonObjectInvoke;
        if (Intrinsics.areEqual(str, "rule_engine_strategy_sets_v2")) {
            return LIZIZ("rule_engine_strategy_sets_v2");
        }
        if (Intrinsics.areEqual(str, "timon_config")) {
            JsonObject jsonObjectLIZIZ = LIZIZ("timon_config");
            for (Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
                JsonObject jsonObjectInvoke2 = ((C1243480iM3) entry.getValue()).invoke();
                if (jsonObjectInvoke2 != null && jsonObjectLIZIZ != null) {
                    jsonObjectLIZIZ.add((String) entry.getKey(), jsonObjectInvoke2);
                }
            }
            return jsonObjectLIZIZ;
        }
        if (Intrinsics.areEqual(str, "sensitive_path_config")) {
            C1243480iM3 c1243480iM3 = (C1243480iM3) ((LinkedHashMap) LIZIZ).get("sensitive_path_config");
            if (c1243480iM3 != null) {
                return c1243480iM3.invoke();
            }
            return LIZIZ("sensitive_path_config");
        }
        if (Intrinsics.areEqual(str, "timon_encryption_list")) {
            C1243480iM3 c1243480iM32 = (C1243480iM3) ((LinkedHashMap) LIZIZ).get("timon_encryption_list");
            if (c1243480iM32 != null) {
                return c1243480iM32.invoke();
            }
            return LIZIZ("timon_encryption_list");
        }
        C1243480iM3 c1243480iM33 = (C1243480iM3) ((LinkedHashMap) LIZIZ).get(str);
        if (c1243480iM33 != null && (jsonObjectInvoke = c1243480iM33.invoke()) != null) {
            return jsonObjectInvoke;
        }
        JsonObject jsonObjectLIZIZ2 = LIZIZ("timon_config");
        if (jsonObjectLIZIZ2 == null) {
            return null;
        }
        return jsonObjectLIZIZ2.getAsJsonObject(str);
    }
}
