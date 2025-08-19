package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.RealtimeSignal;
import com.ss.android.ugc.playerkit.exp.model.SampleSignal;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.137s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200017137s {
    public static final boolean LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, RealtimeSignal> realtimeSignals = PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG().getRealtimeSignals();
        if (realtimeSignals != null && realtimeSignals.get(name) != null) {
            return true;
        }
        return false;
    }

    public static final SampleSignal LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, SampleSignal> sampleSignals = PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG().getSampleSignals();
        if (sampleSignals != null) {
            return sampleSignals.get(name);
        }
        return null;
    }

    public static final JsonObject LIZIZ(String type, String value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", type);
        jsonObject.addProperty("value", value);
        return jsonObject;
    }
}
