package X;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643311mW {
    @JvmStatic
    public static AudienceGamePromoteDialogV2 LIZ(Bundle bundle) {
        Bundle bundle2;
        Context context;
        InterfaceC19641011m9 interfaceC19641011m9;
        String strLIZIZ;
        Room roomLIZJ;
        LiveToolbarData toolbarData;
        List<ToolbarComponentData> toolbarDataList;
        Object next;
        String extraData;
        String strLIZIZ2;
        String str = ProfileManager.VERSION;
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        AudienceGamePromoteDialogV2 audienceGamePromoteDialogV2 = new AudienceGamePromoteDialogV2();
        boolean z = false;
        try {
            if (!C1884350z1i.LIZ.getValue().LIZ()) {
                GameCPLogger.LIZJ("GameDetailImagePreload", "preLoadGameDetailImageFromLive return , enable = false");
            } else {
                if (bundle == null) {
                    strLIZIZ = null;
                } else {
                    strLIZIZ = C19622311j8.LIZIZ(bundle, "promote_scene");
                }
                if ((Intrinsics.areEqual(strLIZIZ, "0") || strLIZIZ == null) && (roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) != null && roomLIZJ.isGameCPRoom() && (toolbarData = roomLIZJ.getToolbarData()) != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
                    Iterator<T> it = toolbarDataList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((ToolbarComponentData) next).getId() == 5) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ToolbarComponentData toolbarComponentData = (ToolbarComponentData) next;
                    if (toolbarComponentData != null && (extraData = toolbarComponentData.getExtraData()) != null) {
                        GameCPLogger.LIZJ("GameDetailImagePreload", "start preload by bundle");
                        if (bundle == null) {
                            strLIZIZ2 = null;
                        } else {
                            strLIZIZ2 = C19622311j8.LIZIZ(bundle, "game_id");
                        }
                        JSONArray jSONArrayOptJSONArray = new JSONObject(extraData).optJSONArray("game_info");
                        Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                        C1884310z1e.LJFF("live", C1884310z1e.LIZ(strLIZIZ2, jSONArrayOptJSONArray));
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.gam19", "pre1logadetimfliv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String string = bundle2.getString("fmp_track_id");
        if (string == null) {
            string = "";
        }
        if (StringsKt__StringsKt.isBlank(string) || FMPMonitorTracker.LIZIZ.LIZIZ(string) == null) {
            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
            String strLJIILL = FMPMonitorTracker.LJIILL("dygame_tech_perf_game_detail_page_load", string, 0L, 4);
            if (!C19650711ni.LIZ.getValue().LIZ()) {
                str = "0";
            }
            FMPMonitorTracker.LIZ(fMPMonitorTracker, strLJIILL, "is_anniex", str, true, 16);
            string = strLJIILL;
            z = false;
            FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), string, "route_begin", "route_duration", false);
            bundle2.putString("fmp_track_id", string);
        }
        String string2 = bundle2.getString("game_id");
        String string3 = bundle2.getString("enter_from");
        String string4 = bundle2.getString("promote_scene", "0");
        String string5 = bundle2.getString("start_page");
        FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
        FMPMonitorTracker.LIZ(fMPMonitorTracker2, string, "enter_from", string3, z, 24);
        FMPMonitorTracker.LIZ(fMPMonitorTracker2, string, "game_id", string2, true, 16);
        FMPMonitorTracker.LIZ(fMPMonitorTracker2, string, "promote_scene", string4, true, 16);
        FMPMonitorTracker.LIZ(fMPMonitorTracker2, string, "start_page", string5, true, 16);
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), string, "route_begin");
        GameDetailHybridCardPool.LJ(string);
        if (!C19650711ni.LIZ.getValue().LJ() && (context = audienceGamePromoteDialogV2.getContext()) != null && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null) {
            interfaceC19641011m9.initAnnieX(context, null);
        }
        audienceGamePromoteDialogV2.setArguments(bundle2);
        return audienceGamePromoteDialogV2;
    }
}
