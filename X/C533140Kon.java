package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533140Kon extends AbstractC533090Koi {
    public static final Map<Integer, JSONObject> b = new LinkedHashMap();

    @Override // X.AbstractC533090Koi, X.InterfaceC8174031d
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(30102);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533140Kon(InterfaceC690560Qw7 cameraApiComponent) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (Intrinsics.areEqual(interfaceName, "mention")) {
            try {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(requestJsonObject, "mentionStickerList");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                    b.put(Integer.valueOf(jSONObject.optInt("mentionID")), jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cha1.men2.eff45", "ameni", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
