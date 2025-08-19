package X;

import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592400N5f {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(float f, long j) {
        if (f < 5.56f) {
            return false;
        }
        if (6.8f <= f && f <= 7.916f) {
            if (System.currentTimeMillis() - j < 48) {
                return false;
            }
        } else if (System.currentTimeMillis() - j < 32) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(String eventName, String sceneId, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, sceneId, map, false, z));
    }
}
