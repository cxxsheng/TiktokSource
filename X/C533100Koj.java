package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Koj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533100Koj implements InterfaceC8174031d {
    public static final ArrayList<String> a = new ArrayList<>();

    @Override // X.InterfaceC8174031d
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(41);
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        String strOptString;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEffectMessage::currentText = ");
        sb.append(interfaceName);
        sb.append("  ");
        sb.append(requestJsonObject);
        C1G59.LIZLLL(c418520GMl, "SensorTextResolver", StringBuilderCache.release(sb));
        if (TextUtils.equals("sensorText", interfaceName)) {
            JSONObject jSONObjectOptJSONObject = requestJsonObject.optJSONObject("body");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("currentText");
            } else {
                strOptString = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleEffectMessage::currentText = ");
            sb2.append(strOptString);
            C1G59.LIZLLL(c418520GMl, "SensorTextResolver", StringBuilderCache.release(sb2));
            if (strOptString != null) {
                a.add(strOptString);
            }
        }
    }
}
