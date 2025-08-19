package X;

import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081350e8Y {
    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public static final void LIZIZ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static final Aweme LIZ(AbstractC1082920eB5 abstractC1082920eB5) {
        C1082910eB4 c1082910eB4;
        C1082940eB7 c1082940eB7;
        try {
            if (abstractC1082920eB5 instanceof C1082940eB7) {
                if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
                    return c1082940eB7.LJIIIIZZ();
                }
            } else if ((abstractC1082920eB5 instanceof C1082910eB4) && (abstractC1082920eB5 instanceof C1082910eB4) && (c1082910eB4 = (C1082910eB4) abstractC1082920eB5) != null) {
                return c1082910eB4.LJIIIIZZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.imv4", "gawsaf1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
