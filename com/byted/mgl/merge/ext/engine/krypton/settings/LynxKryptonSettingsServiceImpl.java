package com.byted.mgl.merge.ext.engine.krypton.settings;

import X.C472780IZd;
import X.C485420Iu1;
import android.content.Context;
import com.lynx.canvas.KryptonSettingsService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LynxKryptonSettingsServiceImpl extends KryptonSettingsService {
    public static final Companion Companion = new Companion();
    public final Context context;

    public static final class Companion {
    }

    public LynxKryptonSettingsServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.lynx.canvas.KryptonSettingsService
    public boolean booleanValueForKey(String str, boolean z) {
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(str)) {
            return jSONObjectLJIIIIZZ.optBoolean(str, z);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optBoolean(str, z);
    }

    @Override // com.lynx.canvas.KryptonSettingsService
    public double doubleValueForKey(String str, double d) {
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(str)) {
            return jSONObjectLJIIIIZZ.optDouble(str, d);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optDouble(str, d);
    }

    @Override // com.lynx.canvas.KryptonSettingsService
    public int integerValueForKey(String str, int i) {
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(str)) {
            return jSONObjectLJIIIIZZ.optInt(str, i);
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        return jSONObjectLIZ.optInt(str, i);
    }

    @Override // com.lynx.canvas.KryptonSettingsService
    public Object objectValueForKey(String str, Object obj) {
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(str)) {
            Object objOpt = jSONObjectLJIIIIZZ.opt(str);
            Intrinsics.checkNotNullExpressionValue(objOpt, "root.opt(key)");
            return objOpt;
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        Object objOpt2 = jSONObjectLIZ.opt(str);
        if (objOpt2 == null) {
            Intrinsics.checkNotNull(obj);
            return obj;
        }
        return objOpt2;
    }

    @Override // com.lynx.canvas.KryptonSettingsService
    public String stringValueForKey(String str, String str2) {
        JSONObject jSONObjectLJIIIIZZ = C485420Iu1.LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null && jSONObjectLJIIIIZZ.has(str)) {
            if (str2 == null) {
                str2 = "";
            }
            String strOptString = jSONObjectLJIIIIZZ.optString(str, str2);
            Intrinsics.checkNotNullExpressionValue(strOptString, "root.optString(key, defaultValue ?: \"\")");
            return strOptString;
        }
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("sonic_host_config");
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        if (str2 == null) {
            str2 = "";
        }
        String strOptString2 = jSONObjectLIZ.optString(str, str2);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "host.optString(key, defaultValue ?: \"\")");
        return strOptString2;
    }
}
