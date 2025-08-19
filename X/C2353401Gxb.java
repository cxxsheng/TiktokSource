package X;

import com.bytedance.badger.g.a;
import com.bytedance.badger.monitor.CollectStage;
import com.bytedance.badger.monitor.TriggerStage;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.1Gxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353401Gxb {
    public static final /* synthetic */ int LIZ = 0;

    public static /* synthetic */ void LIZIZ(TriggerStage triggerStage, CollectStage collectStage, C20305114Qk c20305114Qk, C0UR2 c0ur2, int i, long j, int i2) {
        if ((i2 & 16) != 0) {
            i = 0;
        }
        if ((i2 & 32) != 0) {
            j = 0;
        }
        LIZJ(triggerStage, collectStage, c20305114Qk, c0ur2, i, j, (i2 & 64) != 0 ? "" : null);
    }

    public static void LIZ(TriggerStage triggerStage, int i, long j, Throwable th, C20305114Qk c20305114Qk) {
        int iB;
        String string;
        CollectStage collectStageA;
        String str;
        String str2;
        boolean z = th instanceof a;
        if (z) {
            iB = ((a) th).b();
        } else {
            iB = -1000;
        }
        if (z) {
            string = ((a) th).c();
        } else {
            string = th.toString();
        }
        if (z) {
            collectStageA = ((a) th).a();
        } else {
            collectStageA = CollectStage.unknown;
        }
        if (c20305114Qk == null || (str = c20305114Qk.LJ) == null) {
            str = "";
        }
        String strName = triggerStage.name();
        String strName2 = collectStageA.name();
        if (c20305114Qk == null || (str2 = c20305114Qk.LJFF) == null) {
            str2 = "";
        }
        LIZLLL(str, strName, strName2, false, i, j, false, "", str2, iB, string);
    }

    public static void LIZJ(TriggerStage triggerStage, CollectStage collectStage, C20305114Qk c20305114Qk, C0UR2 c0ur2, int i, long j, String str) {
        String str2;
        boolean z;
        String str3;
        if (c20305114Qk == null || (str2 = c20305114Qk.LJ) == null) {
            str2 = "";
        }
        String strName = triggerStage.name();
        String strName2 = collectStage.name();
        if (c0ur2 != null) {
            z = c0ur2.LIZJ;
        } else {
            z = false;
        }
        if (c20305114Qk == null || (str3 = c20305114Qk.LJFF) == null) {
            str3 = "";
        }
        LIZLLL(str2, strName, strName2, true, i, j, z, str, str3, 0, "");
    }

    public static void LIZLLL(String str, String str2, String str3, boolean z, int i, long j, boolean z2, String str4, String str5, int i2, String str6) {
        C2353411Gxc.LJIIL.getClass();
        C2353441Gxf c2353441Gxf = C2353411Gxc.LIZLLL;
        KProperty[] kPropertyArr = C2353411Gxc.LIZ;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str), TuplesKt.to("trigger_stage", str2), TuplesKt.to("collect_stage", str3), TuplesKt.to("timeout", Integer.valueOf(i)), TuplesKt.to("collect_duration", Long.valueOf(j)), TuplesKt.to("logid", str4), TuplesKt.to("login_logid", str5), TuplesKt.to("errCode", Integer.valueOf(i2)), TuplesKt.to("result", Integer.valueOf(z ? 1 : 0)), TuplesKt.to("errDesc", str6), TuplesKt.to("is_full_finished", Integer.valueOf(z2 ? 1 : 0)), TuplesKt.to("report_version", 1), TuplesKt.to("sdkVersion", "0.0.1-alpha.100"), TuplesKt.to("config_version", c2353441Gxf.LIZ()));
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent: ");
            sb.append("badger_detector_report");
            C465240I6d.LIZIZ("BadgerMonitor", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject(mapMapOf);
            InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
            if (interfaceC465250I6e != null) {
                interfaceC465250I6e.LIZ(jSONObject);
            }
        } catch (Throwable th) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to parse event params: ");
            sb2.append(th.getMessage());
            String strRelease = StringBuilderCache.release(sb2);
            InterfaceC465250I6e interfaceC465250I6e2 = C465240I6d.LIZ;
            if (interfaceC465250I6e2 != null) {
                interfaceC465250I6e2.e("BadgerMonitor", strRelease, th);
            }
        }
    }
}
