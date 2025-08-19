package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.138O, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138O extends C138D {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.C138D
    public final void LIZIZ() {
    }

    public static void LJ(DaspSignal... signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        C13J7.LIZ().LJIILIIL(LIZLLL(signals).toString());
    }

    public static void LJFF(DaspSignal... signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        C13J7.LIZ().LJJIIJ(LIZLLL(signals).toString());
    }

    public static JsonObject LIZLLL(DaspSignal[] daspSignalArr) {
        JsonObject jsonObject = new JsonObject();
        for (DaspSignal daspSignal : daspSignalArr) {
            jsonObject.add(daspSignal.getName(), C200017137s.LIZIZ(daspSignal.getType(), daspSignal.getValue()));
        }
        return jsonObject;
    }
}
