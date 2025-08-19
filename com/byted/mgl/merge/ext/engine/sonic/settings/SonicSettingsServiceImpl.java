package com.byted.mgl.merge.ext.engine.sonic.settings;

import X.C472780IZd;
import X.C485420Iu1;
import android.content.Context;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.base.service.settings.SonicSettingsService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SonicSettingsServiceImpl implements SonicSettingsService {
    public static final Companion Companion = new Companion();
    public final Context context;

    public static final class Companion {
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onDestroy() {
        SonicSettingsService.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onPause() {
        SonicSettingsService.DefaultImpls.onPause(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onResume() {
        SonicSettingsService.DefaultImpls.onResume(this);
    }

    @Override // com.bytedance.sonic.base.service.SonicService
    public void onInit(SonicApp sonicApp) {
        SonicSettingsService.DefaultImpls.onInit(this, sonicApp);
    }

    public SonicSettingsServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public JSONArray arrayValueForKey(String key, JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            return jSONObjectLJIIIIZZ.optJSONArray(key);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectLIZ.optJSONArray(key);
        if (jSONArrayOptJSONArray != null) {
            return jSONArrayOptJSONArray;
        }
        return jSONArray;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public boolean boolValueForKey(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            return jSONObjectLJIIIIZZ.optBoolean(key, z);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optBoolean(key, z);
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public JSONObject dictionaryValueForKey(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            return jSONObjectLJIIIIZZ.optJSONObject(key);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject(key);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject;
        }
        return jSONObject;
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public double doubleValueForKey(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            return jSONObjectLJIIIIZZ.optDouble(key, d);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optDouble(key, d);
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public int integerValueForKey(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            return jSONObjectLJIIIIZZ.optInt(key, i);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optInt(key, i);
    }

    @Override // com.bytedance.sonic.base.service.settings.SonicSettingsService
    public String stringValueForKey(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(key)) {
            if (str == null) {
                str = "";
            }
            return jSONObjectLJIIIIZZ.optString(key, str);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        if (str == null) {
            str = "";
        }
        return jSONObjectLIZ.optString(key, str);
    }
}
