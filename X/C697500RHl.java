package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697500RHl {
    public static String LIZ(Effect effect) {
        if (effect == null) {
            return "";
        }
        if (C0RQX.LJIJJLI(effect)) {
            return "template";
        }
        if (!C0RQX.LJIJI(effect)) {
            return "";
        }
        if (Intrinsics.areEqual(effect.getDesignerId(), C2268221DjV.LIZ().getAccountService().getCurrentUserID())) {
            return "self_diy";
        }
        return "other_diy";
    }
}
