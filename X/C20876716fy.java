package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20876716fy {
    @JvmStatic
    public static final String LIZIZ(RandomMatchCheckSource randomMatchCheckSource) {
        if (randomMatchCheckSource == null) {
            return "";
        }
        int i = C20882616gv.LIZ[randomMatchCheckSource.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "random_npk";
        }
        return "random_pk";
    }

    @JvmStatic
    public static final String LIZJ(RandomMatchCheckSource randomMatchCheckSource) {
        if (randomMatchCheckSource == null) {
            return "";
        }
        int i = C20882616gv.LIZ[randomMatchCheckSource.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                return "";
            }
            return "setting";
        }
        return "matching";
    }

    @JvmStatic
    public static final void LIZ(HashMap<String, String> map) {
        IRoom room;
        String anchorId;
        String idStr;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        String str = "0";
        if (room == null || (anchorId = room.getAnchorId()) == null) {
            anchorId = "0";
        }
        map.put("anchor_id", anchorId);
        if (room != null && (idStr = room.getIdStr()) != null) {
            str = idStr;
        }
        map.put("room_id", str);
    }

    @JvmStatic
    public static final void LIZLLL(String source, String isSucceed) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(isSucceed, "isSucceed");
        HashMap map = new HashMap();
        map.put("choice", "off");
        map.put("source", source);
        map.put("is_succeed", isSucceed);
        LIZ(map);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_randommatch_announcements_setting", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJ(String source, String level) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(level, "level");
        HashMap map = new HashMap();
        LIZ(map);
        map.put("source", source);
        map.put("level", level);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_pk_match_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
