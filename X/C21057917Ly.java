package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21057917Ly {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(InterfaceC20900816jr interfaceC20900816jr, C17M0 meta, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IRoomBase iRoomBaseSF0;
        String strValueOf;
        String idString;
        String idStr;
        IBaseUser owner;
        Long lValueOf;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        IRoomBase iRoomBaseSF02;
        String idString2;
        String idString3;
        String str;
        IBaseUser owner2;
        C17G4 roomContext;
        C17G4 roomContext2;
        Intrinsics.checkNotNullParameter(meta, "meta");
        String str2 = meta.LIZ;
        LiveTracingMonitorKt.EventModule eventModule = meta.LIZIZ;
        Map<String, Object> map = meta.LIZJ;
        int i = meta.LIZLLL;
        String str3 = meta.LJ;
        String str4 = meta.LJFF;
        long j = meta.LJI;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext2 = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext2.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        map.put(Constants.APP_ID, Integer.valueOf(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getAppId()));
        if (!map.containsKey("role_type")) {
            InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null) {
                iRoomBaseSF02 = roomContext.sF0();
            } else {
                iRoomBaseSF02 = null;
            }
            IRoom iRoom2 = (IRoom) iRoomBaseSF02;
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser != null) {
                idString2 = currentUser.getIdString();
            } else {
                idString2 = null;
            }
            if (iRoom2 != null && (owner2 = iRoom2.getOwner()) != null) {
                idString3 = owner2.getIdString();
            } else {
                idString3 = null;
            }
            if (Intrinsics.areEqual(idString3, idString2)) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("role_type", str);
        }
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(str2, eventModule.getTypeName());
        if (j == 0) {
            if (interfaceC20900816jr != null && (interfaceC20920216mzLJZ = interfaceC20900816jr.LJZ()) != null && (mutableLiveDataCg = interfaceC20920216mzLJZ.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
                lValueOf = Long.valueOf(abstractC20956016sl.LIZ);
            } else {
                lValueOf = null;
            }
            strValueOf = String.valueOf(lValueOf);
        } else {
            strValueOf = String.valueOf(j);
        }
        c929660aBtLIZ.LIZJ = strValueOf;
        c929660aBtLIZ.LJ = ProductId.REVENUE_LINK.getString();
        c929660aBtLIZ.LJIIIIZZ = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        c929660aBtLIZ.LJIIJJI = map;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
        c929660aBtLIZ.LJIIJ = str3;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        c929660aBtLIZ.LJII = idString;
        if (iRoom != null) {
            idStr = iRoom.getIdStr();
        } else {
            idStr = null;
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LIZLLL = str4;
        C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
        if (C0QEJ.LIZ() && (Intrinsics.areEqual(meta.LIZJ.get("sdk_api_name"), "start_interact_streaming") || Intrinsics.areEqual(meta.LIZJ.get("sdk_api_name"), "join_channel_in_advance"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do monitor with event: ");
            sb.append(meta.LIZ);
            sb.append(", module: ");
            sb.append(meta.LIZIZ);
            sb.append(", sdk_api_name: ");
            sb.append(meta.LIZJ.get("sdk_api_name"));
            sb.append(", statusCode: ");
            sb.append(meta.LIZLLL);
            sb.append(", statusMsg: ");
            sb.append(meta.LJ);
            sb.append(", logID: ");
            sb.append(meta.LJFF);
            sb.append(", channelID: ");
            sb.append(meta.LJI);
            sb.append("category: ");
            sb.append(jSONObject);
            sb.append(", metric: ");
            sb.append(jSONObject2);
            sb.append(", extra: ");
            sb.append(jSONObject3);
            C21223317um.LIZJ(4, "rev_kibana_log", StringBuilderCache.release(sb), null);
        }
        TraceMonitorConfig traceMonitorConfig = C914880Zo3.LIZ;
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        TraceMonitor.LJI(traceMeta, jSONObject, jSONObject2, jSONObject3);
    }
}
