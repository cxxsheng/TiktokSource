package X;

import android.view.MotionEvent;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.har.LiveHarService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923610a28 {
    public HashMap<String, String> LIZ = new HashMap<>();
    public final int LIZIZ;
    public final int LIZJ;
    public final IAiService LIZLLL;
    public final ArrayList<C923630a2A> LJ;

    public C923610a28(int i) {
        LiveHarService harService;
        String string;
        String string2;
        this.LIZIZ = 1;
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        this.LIZLLL = iAiService;
        InterfaceC212557180a ohrService = null;
        if (iAiService != null) {
            harService = iAiService.getHarService();
            ohrService = iAiService.getOhrService();
        } else {
            harService = null;
        }
        this.LIZIZ = 3;
        this.LIZJ = i;
        this.LIZ.put(Scene.SCENE_SERVICE, String.valueOf(3));
        this.LIZ.put("touchSlop", String.valueOf(i));
        String str = "0";
        this.LIZ.put("har", (harService == null || (string2 = Integer.valueOf(harService.getLastStatus()).toString()) == null) ? "0" : string2);
        HashMap<String, String> map = this.LIZ;
        if (ohrService != null && (string = Integer.valueOf(ohrService.getLastResult()).toString()) != null) {
            str = string;
        }
        map.put("ohr", str);
        this.LJ = new ArrayList<>();
    }

    public final C923630a2A LIZ(MotionEvent ev, int i, String roomId, int i2, int i3, String eventType) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ.put("roomId", roomId);
        this.LIZ.put("position", String.valueOf(i));
        this.LIZ.put("eventType", eventType);
        this.LIZ.put("width", String.valueOf(i2));
        this.LIZ.put("height", String.valueOf(i3));
        C923630a2A c923630a2A = new C923630a2A(ev, i, this.LIZJ, i2, i3);
        this.LJ.add(c923630a2A);
        return c923630a2A;
    }
}
