package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.175M, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C175M {
    public final int LIZ;
    public long LIZIZ;

    public C175M(int i) {
        this.LIZ = i;
    }

    public final void LIZLLL(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "host";
        } else {
            str = "guest";
        }
        map.put("anchor_type", str);
        LIZ(map);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_comment_interflow_introduction_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZ(Map<String, String> map) {
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        Object idString;
        String strLIZ;
        String string;
        IRoom iRoomLIZIZ;
        IRoom iRoomLJIILJJIL;
        if (this.LIZ == 1) {
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LJFF()) {
                C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL2 != null && (iRoomLJIILJJIL = c20903316kGLJJJJIZL2.LJIILJJIL()) != null) {
                    HashMap map2 = (HashMap) map;
                    map2.put("other_anchor_id", String.valueOf(C1639270seQ.LIZ(iRoomLJIILJJIL.getOwner())));
                    map2.put("other_room_id", String.valueOf(iRoomLJIILJJIL.getRoomId()));
                    return;
                }
                return;
            }
            C20903316kG c20903316kGLJJJJIZL3 = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL3 == null || (iRoomLIZIZ = c20903316kGLJJJJIZL3.LIZIZ()) == null) {
                return;
            }
            HashMap map3 = (HashMap) map;
            map3.put("other_anchor_id", String.valueOf(C1639270seQ.LIZ(iRoomLIZIZ.getOwner())));
            map3.put("other_room_id", String.valueOf(iRoomLIZIZ.getRoomId()));
            return;
        }
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                idString = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                IBaseUser user = ((IPkLinkUserInfo) next).getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                if (!Intrinsics.areEqual(idString, C20986716xi.LIZJ())) {
                    idString = next;
                    break;
                }
            }
            IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) idString;
            if (iPkLinkUserInfo != null) {
                IBaseUser user2 = iPkLinkUserInfo.getUser();
                String str = "";
                if (user2 == null || (strLIZ = C1639270seQ.LIZ(user2)) == null) {
                    strLIZ = "";
                }
                HashMap map4 = (HashMap) map;
                map4.put("other_anchor_id", strLIZ);
                IBaseUser user3 = iPkLinkUserInfo.getUser();
                if (user3 != null && (string = Long.valueOf(user3.getLiveRoomId()).toString()) != null) {
                    str = string;
                }
                map4.put("other_room_id", str);
            }
        }
        ((HashMap) map).put("is_media_room", "0");
    }

    public final void LIZJ(boolean z) {
        String str;
        Long lValueOf;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZIZ;
        if (j != 0 && Math.abs(j - jCurrentTimeMillis) <= 1200) {
            return;
        }
        this.LIZIZ = jCurrentTimeMillis;
        HashMap map = new HashMap();
        if (this.LIZ == 1) {
            str = "pk";
        } else {
            str = "connection";
        }
        map.put("connection_scene", str);
        LIZ(map);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Long lValueOf2 = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        if (z) {
            str2 = "livesdk_comment_interflow_icon_show";
        } else {
            str2 = "livesdk_comment_interflow_icon_show_audience";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(int i, boolean z) {
        String str;
        Long lValueOf;
        boolean zLJIIJJI;
        Object obj;
        String str2;
        HashMap map = new HashMap();
        if (this.LIZ == 1) {
            str = "pk";
        } else {
            str = "connection";
        }
        map.put("connection_scene", str);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Long lValueOf2 = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        if (this.LIZ == 17) {
            zLJIIJJI = ((Boolean) AnonymousClass1768.LJJIJIL.getValue(null, AnonymousClass1768.LIZ[34])).booleanValue();
        } else {
            zLJIIJJI = AnonymousClass1768.LJIIJJI();
        }
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        String str3 = ProfileManager.VERSION;
        if (!zLJIIJJI) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_remind_panel_show", obj);
        if (i != 4) {
            if (i != 1) {
                str3 = "0";
            } else {
                str3 = "2";
            }
        }
        map.put("is_interflowing", str3);
        LIZ(map);
        if (z) {
            str2 = "livesdk_comment_interflow_icon_click";
        } else {
            str2 = "livesdk_comment_interflow_icon_click_audience";
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str2, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LJ(boolean z, boolean z2) {
        String str;
        Long lValueOf;
        Object obj;
        HashMap map = new HashMap();
        if (this.LIZ == 1) {
            str = "pk";
        } else {
            str = "connection";
        }
        map.put("connection_scene", str);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Long lValueOf2 = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_remind_panel_show", obj);
        if (!z) {
            str2 = "2";
        } else if (!z2) {
            str2 = "0";
        }
        map.put("is_no_more_remind_panel", str2);
        LIZ(map);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_comment_interflow_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
