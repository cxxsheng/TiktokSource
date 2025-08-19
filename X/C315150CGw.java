package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315150CGw {
    public static final Map<String, C315170CGy> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("apply_panel", new C315170CGy());
        linkedHashMap.put("invite_panel", new C315170CGy());
        LIZ = linkedHashMap;
    }

    public static C315170CGy LIZIZ(String str) {
        return (C315170CGy) ((LinkedHashMap) LIZ).get(str);
    }

    public static void LIZJ(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            c315170CGyLIZIZ.LJI = System.currentTimeMillis() - c315170CGyLIZIZ.LIZJ;
        }
    }

    public static void LJIIIIZZ(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            c315170CGyLIZIZ.LIZLLL = System.currentTimeMillis();
        }
    }

    public static boolean LIZ(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGy = (C315170CGy) ((LinkedHashMap) LIZ).get(panelType);
        if (c315170CGy != null && !c315170CGy.LIZIZ && c315170CGy.LJII != 0 && c315170CGy.LIZ) {
            return false;
        }
        return true;
    }

    public static void LJ(String panelType) {
        C315170CGy c315170CGy;
        C315170CGy c315170CGyLIZIZ;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (!LIZ(panelType) && (c315170CGy = (C315170CGy) ((LinkedHashMap) LIZ).get(panelType)) != null) {
            if (Intrinsics.areEqual(panelType, "apply_panel")) {
                C315170CGy c315170CGyLIZIZ2 = LIZIZ("invite_panel");
                if (c315170CGyLIZIZ2 != null) {
                    c315170CGyLIZIZ2.LIZIZ = true;
                }
            } else if (Intrinsics.areEqual(panelType, "invite_panel") && (c315170CGyLIZIZ = LIZIZ("apply_panel")) != null) {
                c315170CGyLIZIZ.LIZIZ = true;
            }
            c315170CGy.LIZIZ = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c315170CGy.LIZLLL;
            c315170CGy.LJFF = jCurrentTimeMillis - j;
            c315170CGy.LJIIIIZZ = j - c315170CGy.LJ;
            c315170CGy.LJIIIZ = System.currentTimeMillis() - c315170CGy.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(panelType);
            sb.append(" first frame monitor ;; createDialogDuration == ");
            sb.append(c315170CGy.LJI);
            sb.append(" ;; fetchListDuration == ");
            sb.append(c315170CGy.LJII);
            sb.append(" ;; handleListDuration == ");
            sb.append(c315170CGy.LJIIIIZZ);
            sb.append(" ;; renderDialogDuration == ");
            sb.append(c315170CGy.LJFF);
            sb.append(" ;; totalDuration == ");
            sb.append(c315170CGy.LJIIIZ);
            ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
            Map extraParams = MapsKt__MapsKt.mapOf(TuplesKt.to("create_panel_duration", String.valueOf(c315170CGy.LJI)), TuplesKt.to("fetch_list_duration", String.valueOf(c315170CGy.LJII)), TuplesKt.to("handle_list_duration", String.valueOf(c315170CGy.LJIIIIZZ)), TuplesKt.to("render_panel_duration", String.valueOf(c315170CGy.LJFF)), TuplesKt.to("duration", String.valueOf(c315170CGy.LJIIIZ)), TuplesKt.to("panel_type", panelType));
            C295180Bar.LJIILLIIL(extraParams);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : extraParams.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            C0CKT.LJIJJ(LinkMonitorData.BusinessFirstFrameTime, jSONObject, 0, null, false, 28);
            if (!C307660Buz.LIZLLL() && !LinkPanelUtilKt.LJJIJIIJIL()) {
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", panelType));
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJLIIIJJIZ("show_panel", mapMapOf, null, null, null);
                TalkRoomBusinessFullLinkMonitor.LJJLIIIJ(MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", panelType), TuplesKt.to("panel_status", "show_panel")));
            } else {
                for (Map.Entry entry2 : ((LinkedHashMap) LIZ).entrySet()) {
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                    Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", entry2.getKey()));
                    talkRoomBusinessFullLinkMonitor2.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIJJIZ("show_panel", mapMapOf2, null, null, null);
                    TalkRoomBusinessFullLinkMonitor.LJJLIIIJ(MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", entry2.getKey()), TuplesKt.to("panel_status", "show_panel")));
                }
            }
            c315170CGy.LJII = 0L;
        }
    }

    public static void LIZLLL(long j, String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            c315170CGyLIZIZ.LJII = System.currentTimeMillis() - j;
            c315170CGyLIZIZ.LJ = System.currentTimeMillis();
        }
    }

    public static void LJI(int i, String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            boolean z = false;
            if (Intrinsics.areEqual(panelType, "apply_panel")) {
                if (i == 0) {
                    z = true;
                }
                c315170CGyLIZIZ.LIZ = z;
            } else {
                if (Intrinsics.areEqual(panelType, "invite_panel")) {
                    if (i == 1) {
                        z = true;
                    }
                    c315170CGyLIZIZ.LIZ = z;
                    return;
                }
                c315170CGyLIZIZ.LIZ = true;
            }
        }
    }

    public static void LJII(int i, String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null) {
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", panelType));
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJJIZ("create_panel", mapMapOf, null, null, null);
            boolean z = true;
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJ(MapsKt__MapsKt.mapOf(TuplesKt.to("panel_type", panelType), TuplesKt.to("panel_status", "create_panel")));
            if (Intrinsics.areEqual(panelType, "apply_panel")) {
                if (i != 0) {
                    z = false;
                }
                c315170CGyLIZIZ.LIZ = z;
            } else if (Intrinsics.areEqual(panelType, "invite_panel")) {
                if (i != 1) {
                    z = false;
                }
                c315170CGyLIZIZ.LIZ = z;
            } else {
                c315170CGyLIZIZ.LIZ = true;
            }
            c315170CGyLIZIZ.LIZIZ = false;
            c315170CGyLIZIZ.LIZJ = System.currentTimeMillis();
        }
    }

    public static void LJFF(String panelType, Throwable th, Integer num, String str, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C315170CGy c315170CGyLIZIZ = LIZIZ(panelType);
        if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_type", panelType));
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJJIZ("loading_panel", mapMapOf, th, num, str);
        }
    }
}
