package X;

import android.app.Application;
import com.bytedance.android.gamecp.base.GameCpVersion;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.11Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19552811Vb {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(String str) {
        return HostProxy.getHostService().getLogService().LJLI(str);
    }

    public static Map LJ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject == null) {
            return linkedHashMap;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String str = "";
            String strOptString = jSONObject.optString(next, "");
            if (strOptString != null) {
                str = strOptString;
            }
            linkedHashMap.put(next, str);
        }
        return linkedHashMap;
    }

    public static Map LIZLLL(String... filterList) {
        String ownerUserId;
        String string;
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        HashMap map = new HashMap();
        for (String str : filterList) {
            Map mapLIZIZ = LIZIZ(str);
            if (mapLIZIZ != null && (!mapLIZIZ.isEmpty())) {
                map.putAll(mapLIZIZ);
            }
        }
        HostProxy.getHostService().getLogService().LJJL();
        if (HostProxy.getHostService().getLiveService().LIZIZ()) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            String str2 = "";
            if (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) {
                ownerUserId = "";
            }
            Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ2 != null && (string = Long.valueOf(roomLIZJ2.getId()).toString()) != null) {
                str2 = string;
            }
            map.put("room_id", str2);
            map.put("anchor_id", ownerUserId);
        }
        map.put("sdk_version", String.valueOf(GameCpVersion.getVersionCode()));
        return map;
    }

    public static Map LIZJ(Map map, String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        HashMap map2 = new HashMap();
        if (args.length != 0) {
            map2.putAll(LIZLLL((String[]) Arrays.copyOf(args, args.length)));
        }
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        map2.put("sdk_version", String.valueOf(GameCpVersion.getVersionCode()));
        return map2;
    }

    public static void LJI(String eventName, String[] args, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        LJII(eventName, true, map, (String[]) Arrays.copyOf(args, args.length));
    }

    public static void LIZ(String gameId, Map logMap, final Function1 logAction) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(logAction, "logAction");
        Application application = C936210aMS.LIZ;
        if (application != null) {
            try {
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(logMap);
                IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                if (iGameCPService != null) {
                    iGameCPService.r(application, new InterfaceC19544011Rr() { // from class: X.0T8T
                        @Override // X.InterfaceC19544011Rr
                        public final void onResult(String status) {
                            Intrinsics.checkNotNullParameter(status, "status");
                            linkedHashMap.put("download_status", status);
                            logAction.invoke(linkedHashMap);
                        }
                    }, gameId);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.gam116", "fil1dowstaandsenl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static void LJII(String eventName, boolean z, Map map, String... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        HostProxy.getHostService().getLogService().LLFFF();
        if (StringsKt__StringsJVMKt.startsWith$default(eventName, "noLivePrefix", false, 2, null)) {
            eventName = ((String[]) new Regex("noLivePrefix").split(eventName, 0).toArray(new String[0]))[1];
        } else if (z && !StringsKt__StringsJVMKt.startsWith$default(eventName, "livesdk_", false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(eventName, "livesdk_", false, 2, null)) {
                eventName = ((String[]) new Regex("livesdk_").split(eventName, 0).toArray(new String[0]))[1];
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_");
            sb.append(eventName);
            eventName = StringBuilderCache.release(sb);
        }
        HostProxy.getHostService().getLogService().logV3(eventName, LIZJ(map, (String[]) Arrays.copyOf(args, args.length)));
    }

    public static void LJFF(String label, String refer, Long l, JSONObject adExtraData, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        HostProxy.getHostService().getLogService().sendLiveAdLog(label, refer, l, adExtraData, z);
    }
}
