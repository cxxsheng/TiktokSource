package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650211nd {
    public static final C0AED LIZJ() {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        ArrayList<C0AED> value;
        GamePromoteRoomController gamePromoteRoomController;
        String str;
        String str2 = null;
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ == null || (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || value.isEmpty()) {
            return null;
        }
        ILiveRoomController iLiveRoomControllerLJFF = C19699911ve.LIZIZ.LJFF();
        if ((iLiveRoomControllerLJFF instanceof GamePromoteRoomController) && (gamePromoteRoomController = (GamePromoteRoomController) iLiveRoomControllerLJFF) != null && (str = gamePromoteRoomController.h) != null) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(str);
            if (!(c1627510sLSLJFF instanceof C19699211vX)) {
                c1627510sLSLJFF = null;
            }
            C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
            if (c19699211vX != null) {
                str2 = c19699211vX.r;
            }
        }
        C0AED c0aedLIZIZ = LIZIZ(str2, value);
        if (c0aedLIZIZ == null) {
            C0AED c0aedLJ = LJ(value);
            if (c0aedLJ == null) {
                C0AED c0aed = value.get(0);
                Intrinsics.checkNotNullExpressionValue(c0aed, "get(...)");
                return c0aed;
            }
            return c0aedLJ;
        }
        return c0aedLIZIZ;
    }

    public static final String LJFF(C0AED c0aed) {
        boolean z;
        if (c0aed == null) {
            return "";
        }
        String str = c0aed.i;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = null;
        }
        if (str != null) {
            try {
                String strOptString = new JSONObject(str).optString("game_name", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return strOptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.gam29", "ggana", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return "";
    }

    public static final int LJI(C0AED c0aed) {
        if (c0aed == null) {
            return 1;
        }
        String str = c0aed.i;
        if (str.length() > 0) {
            try {
                if (new JSONObject(str).optInt("game_platform", 1) != 2) {
                    return 1;
                }
                return 2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.gam29", "ggapla1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return 1;
    }

    public static final C0AED LJ(ArrayList arrayList) {
        boolean z;
        Object objCreateFailure;
        int iOptInt;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0AED c0aed = (C0AED) next;
            String str = c0aed.i;
            if (str.length() > 0) {
                try {
                    iOptInt = new JSONObject(str).optInt("game_platform", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.gam29", "ggaibgaty", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (iOptInt != 0 && iOptInt != 1) {
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1865boximpl(objCreateFailure);
                } else {
                    return c0aed;
                }
            }
        }
        return null;
    }

    public static final boolean LJIIIZ(ArrayList<C0AED> arrayList) {
        Object objCreateFailure;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<C0AED> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0AED next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next.i;
            if (str.length() > 0) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.gam29", "iscon36miga", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (new JSONObject(str).optInt("game_platform", 0) == 2) {
                    return true;
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return false;
    }

    public static final void LJIIJ(String str, String str2) throws JSONException {
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("propId", str);
        jSONObject.put("propName", str2);
        browserService.sendEventToAllJsBridges("gamecpPropStatusChanged", jSONObject);
    }

    public static final C0AED LIZIZ(String str, ArrayList<C0AED> arrayList) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        Iterator<C0AED> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0AED next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0AED c0aed = next;
            if (Intrinsics.areEqual(c0aed.c, str)) {
                return c0aed;
            }
        }
        return null;
    }

    public static final C0AED LIZLLL(String str, ArrayList arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            C0AED c0aedLIZIZ = LIZIZ(str, arrayList);
            if (c0aedLIZIZ == null) {
                C0AED c0aedLJ = LJ(arrayList);
                if (c0aedLJ == null) {
                    Object obj = arrayList.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    return (C0AED) obj;
                }
                return c0aedLJ;
            }
            return c0aedLIZIZ;
        }
        return null;
    }

    public static final void LIZ(String str, Map trackAttrMap, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(trackAttrMap, "trackAttrMap");
        if (z) {
            str2 = "PREVIEW";
        } else {
            str2 = "DEFAULT";
        }
        String str4 = "";
        if (str == null) {
            str = "";
        }
        C0AED c0aedLJII = LJII("", str, str2);
        if (c0aedLJII != null) {
            String str5 = c0aedLJII.c;
            if (str5 != null) {
                str4 = str5;
            }
            trackAttrMap.put("current_game_id", str4);
            int iLJI = LJI(c0aedLJII);
            if (iLJI != 1 && iLJI == 2) {
                str3 = "mini";
            } else {
                str3 = "app";
            }
            trackAttrMap.put("current_game_type", str3);
            trackAttrMap.put("current_game_name", LJFF(c0aedLJII));
        }
    }

    public static final C0AED LJII(String roomId, String uniqueKey, String source) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        ArrayList<C0AED> value;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, source);
        if (roomContextLIZIZ == null || (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || value.isEmpty()) {
            return null;
        }
        if (value.size() == 1) {
            return value.get(0);
        }
        return LJ(value);
    }
}
