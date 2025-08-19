package X;

import bytekn.foundation.task.TaskStrategyType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ffd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316781Ffd {
    public final C2316961Ffv LIZ;
    public final C2316961Ffv LIZIZ;
    public float LIZJ;
    public final Map<TaskStrategyType, C2316961Ffv> LIZLLL;

    public C2316781Ffd() {
        C2316961Ffv c2316961Ffv = new C2316961Ffv();
        C2316961Ffv c2316961Ffv2 = new C2316961Ffv();
        this.LIZ = c2316961Ffv2;
        C2316961Ffv c2316961Ffv3 = new C2316961Ffv();
        this.LIZIZ = c2316961Ffv3;
        this.LIZJ = 1.0f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZLLL = linkedHashMap;
        linkedHashMap.put(TaskStrategyType.PRELOAD, c2316961Ffv);
        linkedHashMap.put(TaskStrategyType.DOWNLOAD, c2316961Ffv2);
        linkedHashMap.put(TaskStrategyType.IO, c2316961Ffv3);
    }

    public final int LIZ(TaskStrategyType taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        C2316961Ffv c2316961Ffv = (C2316961Ffv) ((LinkedHashMap) this.LIZLLL).get(taskType);
        if (c2316961Ffv == null) {
            return 0;
        }
        return c2316961Ffv.LIZIZ;
    }

    public final C1793080weV LIZIZ(TaskStrategyType type) {
        C1793080weV c1793080weV;
        Intrinsics.checkNotNullParameter(type, "type");
        C2316961Ffv c2316961Ffv = (C2316961Ffv) ((LinkedHashMap) this.LIZLLL).get(type);
        if (c2316961Ffv == null || (c1793080weV = c2316961Ffv.LIZ) == null) {
            return new C1793080weV(0);
        }
        return c1793080weV;
    }

    public final void LIZJ(TaskStrategyType type, int i) {
        C2316961Ffv c2316961Ffv;
        Intrinsics.checkNotNullParameter(type, "type");
        if (i >= 0 && (c2316961Ffv = (C2316961Ffv) ((LinkedHashMap) this.LIZLLL).get(type)) != null) {
            c2316961Ffv.LIZIZ = i;
        }
    }
}
