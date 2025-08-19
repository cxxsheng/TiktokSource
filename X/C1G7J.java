package X;

import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.model.PatchFetchInfo;

/* renamed from: X.1G7J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7J {
    public static C1G7G LIZ;
    public static final C2331241G7b LIZIZ = new C1G8A() { // from class: X.1G7b
        @Override // X.C1G8A
        public final void LIZ(Event event) {
            C1G7G c1g7g = C1G7J.LIZ;
            if (c1g7g != null) {
                c1g7g.LIZ(event);
            }
        }
    };

    public static Event LIZIZ(boolean z) {
        Event event = new Event();
        event.LIZ = "Reparo";
        event.LIZJ = "sdk_init";
        event.LJIILIIL = LIZIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
            return event;
        }
        event.LIZIZ = 2;
        event.LJI = false;
        return event;
    }

    public static Event LIZJ(boolean z) {
        Event event = new Event();
        event.LIZ = "PatchManager";
        event.LIZJ = "query_remote_patch_info";
        event.LJIILIIL = LIZIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
            return event;
        }
        event.LIZIZ = 2;
        event.LJI = false;
        return event;
    }

    public static Event LIZ(PatchFetchInfo patchFetchInfo, boolean z) {
        Event event = new Event();
        event.LIZ = "PatchUpdateTask";
        event.LIZJ = "patch_download";
        event.LJIILIIL = LIZIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJIIIIZZ(String.valueOf(patchFetchInfo.getVersionCode()), "patch_version");
        event.LJIIIIZZ(String.valueOf(patchFetchInfo.getPatchId()), "patch_id");
        return event;
    }
}
