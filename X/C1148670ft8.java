package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.0ft8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148670ft8 {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ() {
        String string;
        IRoom room;
        HashMap map = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        map.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "0";
        }
        map.put("room_id", string);
        return map;
    }

    public static void LIZIZ(int i, int i2, String str) {
        HashMap mapLIZ = LIZ();
        mapLIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        mapLIZ.put("load_state", String.valueOf(i));
        mapLIZ.put("queue_size", String.valueOf(i2));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_task_panel_load_state", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
