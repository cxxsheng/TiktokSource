package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1AbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186721AbL {
    public static final List<String> LIZLLL(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            arrayList.add(strOptString);
        }
        return arrayList;
    }

    public static final String LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            return JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(effect.getSdk_extra()), "clonex"), "emotionDisplayName");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.EffectUtilsKt", "getEmotionName", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LIZJ(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        boolean z2 = false;
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && new JSONObject(extra).has("isHideInEditPanel")) {
            try {
                String extra2 = effect.getExtra();
                if (extra2 == null) {
                    extra2 = "";
                }
                return JSONObjectProtectorUtils.getBoolean(new JSONObject(extra2), "isHideInEditPanel");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.EffectUtilsKt", "isHideInPanel", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        try {
            z2 = JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(new JSONObject(effect.getSdk_extra()), "clonex"), "isHideInEditPanel");
            return z2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ui_.ut.EffectUtilsKt", "isHideInPanel", "java/lang/Exception", ProfileManager.VERSION);
            return z2;
        }
    }

    public static final boolean LIZIZ(Effect effect, List<String> uids) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Intrinsics.checkNotNullParameter(uids, "uids");
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(effect.getSdk_extra()), "clonex"), "hide_uids");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            List<Object> list = JsonExtKt.toList(jSONArray);
            Iterator<String> it = uids.iterator();
            while (it.hasNext()) {
                if (list.contains(it.next())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.EffectUtilsKt", "isHideForUsers", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
