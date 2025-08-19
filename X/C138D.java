package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.138D, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C138D {
    public static final /* synthetic */ int LIZ = 0;

    public abstract void LIZIZ();

    public final void LIZJ() {
        SimRadar.keyScan("DASP", "[DASP-SL] RealtimeSignal start track", new Object[0]);
        LIZIZ();
    }

    public static void LIZ(String name, String valueType, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(name, C200017137s.LIZIZ(valueType, value));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C13J7.LIZ().LJIILIIL(string);
    }
}
