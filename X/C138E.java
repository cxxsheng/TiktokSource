package X;

import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.138E, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138E extends C138D {
    @Override // X.C138D
    public final void LIZIZ() {
    }

    public static void LIZLLL(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("dyEventType", C200017137s.LIZIZ("str", event));
        C13J7.LIZ().LJIILIIL(jsonObject.toString());
    }
}
