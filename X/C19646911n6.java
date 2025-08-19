package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19646911n6 {
    public static final C19646911n6 LIZ = new C19646911n6();

    public static C19647011n7 LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (C19647011n7) GsonHelper.get().fromJson(str, C19647011n7.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.ut.gam33", "pacom2exd", "java/lang/Throwable", ProfileManager.VERSION);
            C1EWE.LIZLLL("Error parsing json", null, th);
            return null;
        }
    }

    public static void LJFF(Context mContext, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19621011iv c19621011iv = GameStageType.Companion;
        Integer numValueOf = Integer.valueOf(i);
        c19621011iv.getClass();
        if (C19621011iv.LIZ(numValueOf) == GameStageType.RESERVATION) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLZLL(mContext, bundle, Boolean.FALSE);
                return;
            }
            return;
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 == null) {
            return;
        }
        iGameCPService2.LLLLLZL(mContext, bundle, Boolean.FALSE);
    }

    public static void LJ(Context mContext, final boolean z, String str, boolean z2) {
        String str2;
        IGameCPService iGameCPService;
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (z2) {
            str2 = "PREVIEW";
        } else {
            str2 = "DEFAULT";
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str3 = "";
        if (str == null) {
            str = "";
        }
        ArrayList<C0AED> value = null;
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", str, str2);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1()) != null) {
            value = interfaceC1162204ZtCl1.getValue();
        }
        C0AED c0aedLJ = C19650211nd.LJ(value);
        if (c0aedLJ != null && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
            String str4 = c0aedLJ.c;
            if (str4 != null) {
                str3 = str4;
            }
            iGameCPService.r(mContext, new InterfaceC19544011Rr() { // from class: X.11dk
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) throws JSONException {
                    String str5;
                    ITrackService iTrackServiceLLLILZ;
                    Intrinsics.checkNotNullParameter(status, "status");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("previous_page", "start_page");
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        str5 = "live_more";
                    } else {
                        str5 = "live_detail";
                    }
                    jSONObject2.put("current_page", str5);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("status", status);
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iTrackServiceLLLILZ = iGameCPService2.LLLILZ()) != null) {
                        iTrackServiceLLLILZ.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(TuplesKt.to("route", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)), TuplesKt.to("product_type", "promote_icon_status"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
                    }
                }
            }, str3);
        }
    }

    public static void LIZJ(ArrayList arrayList, Room room, String str, boolean z, boolean z2) {
        String idStr;
        String ownerUserId;
        Object obj;
        if (arrayList == null || arrayList.isEmpty()) {
            IHostLogService logService = HostProxy.getHostService().getLogService();
            Pair[] pairArr = new Pair[5];
            if (room == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            pairArr[0] = TuplesKt.to("room_id", idStr);
            if (room == null || (ownerUserId = room.getOwnerUserId()) == null) {
                ownerUserId = "";
            }
            pairArr[1] = TuplesKt.to("anchor_id", ownerUserId);
            if (str == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("msg_id", str);
            String str2 = ProfileManager.VERSION;
            if (!z2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[3] = TuplesKt.to("is_anchor", obj);
            if (!z) {
                str2 = "0";
            }
            pairArr[4] = TuplesKt.to("is_message", str2);
            logService.logV3("dygame_toolbar_data_null", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r18, boolean r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19646911n6.LIZ(android.content.Context, boolean, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(X.C19646911n6 r19, android.content.Context r20, boolean r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, boolean r25, java.lang.String r26, int r27) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19646911n6.LIZIZ(X.11n6, android.content.Context, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int):boolean");
    }
}
