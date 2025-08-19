package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.audience.SeiLoadPkSource;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16gA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20877916gA extends C20899216jb {
    public long e;
    public long f;

    public final C20899316jc LJIILIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.a0();
        }
        return null;
    }

    public C20877916gA(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
    }

    public static JSONObject LJIILJJIL(long j, IAnchorLinkUserList iAnchorLinkUserList, String str, String str2) {
        String strLIZ;
        List<IAnchorLinkUser> linkUsers;
        String strLIZLLL;
        IBattleStatsMeta battleStatsMeta;
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZJ(jSONObject, "load_channel_id", j);
        String str3 = "null";
        if (iAnchorLinkUserList == null || (battleStatsMeta = iAnchorLinkUserList.getBattleStatsMeta()) == null || (strLIZ = C20873416fR.LIZ(battleStatsMeta)) == null) {
            strLIZ = "null";
        }
        C20881316gi.LIZLLL(jSONObject, "battle_stats", strLIZ);
        if (iAnchorLinkUserList != null && (linkUsers = iAnchorLinkUserList.getLinkUsers()) != null && (strLIZLLL = C0AYM.LIZLLL(linkUsers)) != null) {
            str3 = strLIZLLL;
        }
        C20881316gi.LIZLLL(jSONObject, "link_users", str3);
        C20881316gi.LIZLLL(jSONObject, "log_id", str);
        C20881316gi.LIZLLL(jSONObject, "raw_sei", str2);
        return jSONObject;
    }

    public final void LJIILLIIL(int i, int i2, long j, String rawSei) {
        Intrinsics.checkNotNullParameter(rawSei, "rawSei");
        if (System.currentTimeMillis() - this.f < 60000) {
            return;
        }
        this.f = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "sei_count", i2);
        C20881316gi.LIZJ(jSONObject, "loaded_time", j);
        C20881316gi.LIZLLL(jSONObject, "raw_sei", rawSei);
        LJIIZILJ(this, "sei_backup_unload", jSONObject, i, 0, null, 56);
        C20899316jc c20899316jcLJIILIIL = LJIILIIL();
        if (c20899316jcLJIILIIL != null) {
            C20899316jc.LJI(c20899316jcLJIILIIL, "sei_backup_unload", 0, null, i, 0, null, null, null, 246);
        }
    }

    public final void LJIIL(int i, int i2, long j, String str) {
        if (i == 1) {
            if (i2 == 2) {
                return;
            }
        } else if (i == 7 && i2 == 6) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(i);
        sb.append(" seiVersion=");
        sb.append(i2);
        sb.append(" invalid loadedDuration=");
        sb.append(jCurrentTimeMillis);
        sb.append(" sei=");
        sb.append(str);
        C21223317um.LIZJ(4, "ttlive_revlink_sei", StringBuilderCache.release(sb), null);
        if (jCurrentTimeMillis <= ImSdkSlowDbOpCostLimitSettings.DEFAULT || System.currentTimeMillis() - this.e < 60000) {
            return;
        }
        this.e = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZJ(jSONObject, "loaded_duration", jCurrentTimeMillis);
        C20881316gi.LIZIZ(jSONObject, "sei_version", i2);
        C20881316gi.LIZLLL(jSONObject, "sei_string", str);
        LJIIZILJ(this, "revlink_sei_version_invalid", jSONObject, i, i2, null, 48);
        C20899316jc c20899316jcLJIILIIL = LJIILIIL();
        if (c20899316jcLJIILIIL != null) {
            C20899316jc.LJI(c20899316jcLJIILIIL, "revlink_sei_version_invalid", i2, null, i, 0, null, null, null, 244);
        }
    }

    public final void LJIILL(long j, IAnchorLinkUserList data, String logId, String str, int i, SeiLoadPkSource source) {
        boolean z;
        String str2;
        int i2;
        String string;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(j, data, logId, str);
        C20881316gi.LIZLLL(jSONObjectLJIILJJIL, "source", source.toString());
        if (source == SeiLoadPkSource.UNLOAD_LINK) {
            z = true;
            str2 = null;
            i2 = 48;
            LJIIZILJ(this, "link_switch_pk_by_sei", jSONObjectLJIILJJIL, 1, i, null, 48);
        } else {
            z = false;
            str2 = null;
            i2 = 48;
            LJIIZILJ(this, "load_pk_by_sei", jSONObjectLJIILJJIL, 1, i, null, 48);
        }
        List<IAnchorLinkUser> linkUsers = data.getLinkUsers();
        if (linkUsers != null && linkUsers.size() > 2) {
            LJIIZILJ(this, "unexpected_load_pk_by_sei", jSONObjectLJIILJJIL, 1, i, str2, i2);
        }
        C20899316jc c20899316jcLJIILIIL = LJIILIIL();
        if (c20899316jcLJIILIIL != null) {
            if (z) {
                string = "unloadLink";
            } else {
                string = source.toString();
            }
            C20899316jc.LJI(c20899316jcLJIILIIL, "sei_load_widget", i, str2, 1, 0, str2, string, str2, 180);
        }
    }

    public static void LJIIZILJ(C20877916gA c20877916gA, String str, JSONObject jSONObject, int i, int i2, String str2, int i3) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        LiveTracingMonitorKt.EventModule eventModule;
        String str3 = str2;
        int i4 = i2;
        if ((i3 & 8) != 0) {
            i4 = 0;
        }
        if ((i3 & 16) != 0) {
            str3 = "";
        }
        c20877916gA.LJ(jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": scene=");
        sb.append(i);
        sb.append(" code=");
        sb.append(i4);
        sb.append(" msg=");
        sb.append(str3);
        sb.append(" extra=");
        sb.append(jSONObject);
        C21223317um.LJ("ttlive_revlink_sei", StringBuilderCache.release(sb), null);
        HashMap map = new HashMap();
        map.put("android_event_key", str);
        InterfaceC20901816k1 interfaceC20901816k1 = c20877916gA.d;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            if (i == 7) {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            }
            interfaceC20945216r1LLFII.LJ("ttlive_pk_business_api_call", eventModule, i4, str3, map, jSONObject);
        }
    }
}
