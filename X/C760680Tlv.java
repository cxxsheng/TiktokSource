package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Tlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760680Tlv {
    public static final boolean LIZ(ClipTransformDecoration clipTransformDecoration) {
        Intrinsics.checkNotNullParameter(clipTransformDecoration, "<this>");
        if (!clipTransformDecoration.isMirrorX() && !clipTransformDecoration.isMirrorY()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(ClipTransformDecoration clipTransformDecoration) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(clipTransformDecoration, "<this>");
        try {
            objValueOf = Double.valueOf(MathKt__MathJVMKt.roundToInt((clipTransformDecoration.getScale() / clipTransformDecoration.getFitScale()) * 100.0d) / 100.0d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ba.sce5.dec9.cli22.cli23", "istra38", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogger.LIZ.LJIIIZ(C761940Tnx.LIZIZ, th);
            objValueOf = Float.valueOf(clipTransformDecoration.getScale());
        }
        if (clipTransformDecoration.getTransX() == 0.0f && clipTransformDecoration.getTransY() == 0.0f) {
            float f = 360;
            if (clipTransformDecoration.getRotation() % f == 0.0f && Intrinsics.areEqual(objValueOf, Double.valueOf(1.0d)) && clipTransformDecoration.getFunctionRotation() % f == 0.0f) {
                return false;
            }
        }
        return true;
    }
}
