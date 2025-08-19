package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885760YiB {
    public static final boolean LIZIZ(FeedStructModel feedStructModel) {
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonPrimitive asJsonPrimitive;
        String asString;
        if (feedStructModel == null || (renderInfoItem = feedStructModel.getRenderInfoItem()) == null || (jsonObjectLIZ = renderInfoItem.LIZ()) == null || (asJsonPrimitive = jsonObjectLIZ.getAsJsonPrimitive("type")) == null || (asString = asJsonPrimitive.getAsString()) == null) {
            return false;
        }
        return Intrinsics.areEqual(asString, "888903");
    }

    public static final HashMap<String, String> LIZ(String str) {
        boolean z;
        Object obj;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new HashMap<>();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next).toString());
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.hotspot_ai.HotSpotDynamicTabConstantKt", "gp", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        HashMap<String, String> map2 = (HashMap) obj2;
        if (map2 == null) {
            return new HashMap<>();
        }
        return map2;
    }
}
