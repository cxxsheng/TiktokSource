package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0aJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934340aJR {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZIZ(String... value) {
        boolean z;
        Intrinsics.checkNotNullParameter(value, "value");
        JSONArray jSONArray = new JSONArray();
        try {
            if (value.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (String str : value) {
                    jSONArray.put(str);
                }
            }
            Result.m1866constructorimpl(jSONArray);
            return jSONArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.gam47", "safbujsonar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONArray;
        }
    }

    public static HashMap LIZ(String str) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Pair[] pairArr = new Pair[4];
        if (str == null) {
            str = "live";
        }
        pairArr[0] = TuplesKt.to("promote_scene", str);
        pairArr[1] = TuplesKt.to("user_type", AttributeSet.CREATOR);
        Long lValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        pairArr[2] = TuplesKt.to("content_id", String.valueOf(lValueOf));
        pairArr[3] = TuplesKt.to("creator_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public static JSONObject LIZJ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            Result.m1866constructorimpl(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.gam47", "safbujsonob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static void LIZLLL(boolean z, String location, String name, String attr, Map extra, int i) {
        String str;
        String str2;
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        if ((i & 8) != 0) {
            attr = "";
        }
        if ((i & 16) != 0) {
            extra = MapsKt__MapsKt.emptyMap();
        }
        Unit unit = null;
        if ((i & 32) != 0) {
            str = "live";
        } else {
            str = null;
        }
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!z) {
            str2 = "dygame_module_click";
        } else {
            str2 = "dygame_module_show";
        }
        try {
            IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
                HashMap mapLIZ = LIZ(str);
                mapLIZ.put("location", location);
                mapLIZ.put("module_name", name);
                mapLIZ.put("attr", attr);
                mapLIZ.putAll(extra);
                iGameCPTrackServiceLLLILZ.sendLog(str2, mapLIZ);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ut.gam47", "sengpmod2l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
