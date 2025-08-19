package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182540gll {
    public C1182800gmB LIZ;
    public final Map<C2052007u7, C1182800gmB> LIZIZ = new LinkedHashMap();

    public final void LIZJ(C2052007u7 sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        if ((Intrinsics.areEqual(sceneKey, C1171290gTc.LIZ) || this.LIZIZ.remove(sceneKey) == null) && this.LIZ != null) {
            this.LIZ = null;
        }
    }

    public final C1182800gmB LIZ(C2052007u7 sceneKey) {
        int iHashCode;
        C1182800gmB c1182800gmB;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        if (!Intrinsics.areEqual(sceneKey, C1171290gTc.LIZ) && (c1182800gmB = (C1182800gmB) ((LinkedHashMap) this.LIZIZ).get(sceneKey)) != null) {
            return c1182800gmB;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlyingSessionSet get sceneKey = ");
        sb.append(sceneKey);
        sb.append(", use justStartedSession = ");
        C1182800gmB c1182800gmB2 = this.LIZ;
        if (c1182800gmB2 != null) {
            iHashCode = c1182800gmB2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        Logger.d("EventTrackerDebug", StringBuilderCache.release(sb));
        C1182800gmB c1182800gmB3 = this.LIZ;
        if (c1182800gmB3 != null) {
            return c1182800gmB3;
        }
        return null;
    }

    public final void LIZIZ(C2052007u7 sceneKey, C1182800gmB event) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        Intrinsics.checkNotNullParameter(event, "event");
        C2052007u7 c2052007u7 = C1171290gTc.LIZ;
        if (!Intrinsics.areEqual(sceneKey, c2052007u7)) {
            if (Intrinsics.areEqual(event.LIZ, c2052007u7)) {
                event.LIZ = sceneKey;
            }
            this.LIZIZ.put(sceneKey, event);
            if (Intrinsics.areEqual(event, this.LIZ)) {
                this.LIZ = null;
            }
        } else {
            this.LIZ = event;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlyingSessionSet put session sceneKey = ");
        sb.append(sceneKey);
        sb.append(" justStartedSession = ");
        C1182800gmB c1182800gmB = this.LIZ;
        if (c1182800gmB != null) {
            iHashCode = c1182800gmB.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        Logger.d("EventTrackerDebug", StringBuilderCache.release(sb));
    }
}
