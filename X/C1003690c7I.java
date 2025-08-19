package X;

import com.ss.android.ugc.aweme.feed.constants.NearbyConstants$SnackBar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003690c7I {
    public static final C1003690c7I LIZ = new C1003690c7I();
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public static NearbyConstants$SnackBar.TriggerScene LIZJ;

    public static void LIZ(NearbyConstants$SnackBar.TriggerScene triggerCondition) {
        Intrinsics.checkNotNullParameter(triggerCondition, "triggerCondition");
        NearbyConstants$SnackBar.TriggerScene triggerScene = LIZJ;
        if (triggerScene != null) {
            Integer numValueOf = Integer.valueOf(triggerScene.getPriority());
            Intrinsics.checkNotNull(numValueOf);
            if (numValueOf.intValue() > triggerCondition.getPriority()) {
                return;
            }
        }
        LIZJ = triggerCondition;
    }
}
