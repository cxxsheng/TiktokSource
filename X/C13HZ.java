package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13HZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HZ {
    public static final C13HZ LIZ = new C13HZ();

    public static void LIZIZ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            action.invoke();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.giftwall.GiftWallWebpImageUtils", "safeRun$livegift_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) {
        String strLIZ;
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "url_list");
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            Intrinsics.checkNotNull(string);
            if (StringsKt__StringsJVMKt.endsWith$default(string, str, false, 2, null) && (strLIZ = C1650240sw7.LIZ(string, str)) != null && strLIZ.length() > 0) {
                jSONArray2.put(strLIZ);
            }
        }
        if (jSONArray2.length() > 0) {
            jSONObject.put("url_list", jSONArray2);
        }
    }
}
