package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C744200T1b {
    public final Effect LIZ;
    public boolean LIZIZ;

    public final boolean LIZ() {
        if (!LIZIZ() && !this.LIZIZ) {
            return false;
        }
        return true;
    }

    public boolean LIZIZ() {
        String effectId = this.LIZ.getEffectId();
        if (effectId != null) {
            try {
                if (Integer.parseInt(effectId) >= 0) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.eff24.bas128", "tint3saf", "java/lang/Throwable", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }

    public C744200T1b(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }
}
