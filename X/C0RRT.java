package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRT, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRT {
    public static boolean LIZ(Effect effect) {
        String effectId;
        String effectId2 = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual("1165572", effectId)) {
            if (effect != null) {
                effectId2 = effect.getEffectId();
            }
            if (!Intrinsics.areEqual("1165571", effectId2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
