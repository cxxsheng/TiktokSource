package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431170nEm {
    public static final boolean LIZ(C1463530o4y c1463530o4y) {
        Intrinsics.checkNotNullParameter(c1463530o4y, "<this>");
        if (c1463530o4y.a != InteractID.OpenGame.getValue() && c1463530o4y.a != InteractID.OpenMicroApp.getValue() && c1463530o4y.a != InteractID.SonicMiniGame.getValue() && c1463530o4y.a != InteractID.OpenMicroGame.getValue()) {
            return false;
        }
        return true;
    }
}
