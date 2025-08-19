package X;

import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0R1X, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1X {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    public static boolean LIZ(Effect effect, boolean z) {
        String unzipPath;
        boolean z2 = true;
        if (C699470RPa.LIZJ) {
            if (effect == null) {
                return false;
            }
            ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZ;
            Boolean boolValueOf = concurrentHashMap.get(effect.getEffectId());
            if (boolValueOf == null) {
                if (!C0RQX.LJIILIIL(effect) && !DiyPropParser.LIZ(effect.getUnzipPath())) {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
                if (boolValueOf.booleanValue() || z) {
                    concurrentHashMap.put(effect.getEffectId(), boolValueOf);
                }
            }
            return boolValueOf.booleanValue();
        }
        if (C0RQX.LJIILIIL(effect)) {
            return true;
        }
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        } else {
            unzipPath = null;
        }
        if (DiyPropParser.LIZ(unzipPath)) {
            return true;
        }
        return false;
    }
}
