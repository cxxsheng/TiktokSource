package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461020o0v {
    public static boolean LIZ(InteractID interactID) {
        Intrinsics.checkNotNullParameter(interactID, "<this>");
        if (C637580Osr.LIZ()) {
            if (interactID == InteractID.SonicMiniGame || interactID == InteractID.OpenMicroGame) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static InteractID LIZIZ(int i) {
        for (InteractID interactID : InteractID.values()) {
            if (i == interactID.getValue()) {
                return interactID;
            }
        }
        return InteractID.Unknown;
    }
}
