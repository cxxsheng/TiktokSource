package com.bytedance.android.ec.hybrid.list.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridGsonUtilKt {
    public static final JSONObject toJSONObject(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), obj);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.uti.ech1", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.uti.ech1", "tjsonobornu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final String toJSONString(Object obj) {
        try {
            String json = ECHybridGsonUtil.INSTANCE.getGson().toJson(obj);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.uti.ech1", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
            String json2 = GsonProtectorUtils.toJson(ECHybridGsonUtil.INSTANCE.getGson(), (JsonElement) JsonNull.INSTANCE);
            Intrinsics.checkNotNull(json2);
            return json2;
        }
    }

    public static final void LIZ(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() > 0 && (jSONObjectOrNull = toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOrNull.opt(next));
            }
        }
    }
}
