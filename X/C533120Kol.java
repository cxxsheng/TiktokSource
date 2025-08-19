package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533120Kol implements InterfaceC8174031d {
    public static final ArrayList<String> a = new ArrayList<>();
    public static final HashMap<String, String> b = new HashMap<>();

    @Override // X.InterfaceC8174031d
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(20221120);
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (!TextUtils.equals("transparentPublishMessage", interfaceName)) {
            return;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(requestJsonObject, "message");
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                a.add(string);
                String strOptString = new JSONObject(string).optString("effect_id");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    b.put(strOptString, string);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cha1.eff39", "hefme", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
