package X;

import com.bytedance.frankie.model.PatchFetchInfo;
import com.bytedance.hotfix.common.event.Event;
import org.json.JSONException;

/* renamed from: X.1G7I, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7I {
    public static C2331191G6w LIZ;
    public static final C1G7Y LIZIZ = new C1G89() { // from class: X.1G7Y
        @Override // X.C1G89
        public final void LIZ(Event event) throws JSONException {
            C2331191G6w c2331191G6w = C1G7I.LIZ;
            if (c2331191G6w != null) {
                c2331191G6w.LIZ(event);
            }
        }
    };

    public static Event LIZIZ(boolean z) {
        Event event = new Event();
        event.LIZ = "Frankie";
        event.LIZJ = "sdk_init";
        event.LJIIL = LIZIZ;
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
        event.LJIIL = LIZIZ;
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
        event.LJIIL = LIZIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJII(String.valueOf(patchFetchInfo.getVersionCode()), "patch_version");
        event.LJII(String.valueOf(patchFetchInfo.getPatchId()), "patch_id");
        return event;
    }
}
