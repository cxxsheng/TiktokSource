package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImDbSchemaCheckAndRepairConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446514sm {
    public static final RunnableC20446714so LIZ = RunnableC20446714so.a;
    public static volatile boolean LIZIZ;

    public static C20446314sk LIZIZ() {
        C20446314sk c20446314sk = (C20446314sk) ImDbSchemaCheckAndRepairConfigSetting.LIZIZ.getValue();
        int iLJ = c20446314sk.LJ();
        IMKevaConfig.Companion.getClass();
        if (iLJ > C1750190vXK.LIZ().getDbSchemaCheckAndRepairConfigVersion()) {
            C1750190vXK.LIZ().setLastCheckAndFixDbSchemaTimestamp(0L);
            new IMKevaConfig().setDbSchemaRepairCount(0);
            C1750190vXK.LIZ().setDbSchemaCheckAndRepairConfigVersion(c20446314sk.LJ());
        }
        return c20446314sk;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x029f A[LOOP:5: B:99:0x029b->B:101:0x029f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03bf A[LOOP:9: B:129:0x03b9->B:131:0x03bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e0 A[LOOP:10: B:134:0x03da->B:136:0x03e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070 A[LOOP:0: B:16:0x006c->B:18:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a6 A[LOOP:1: B:78:0x01a2->B:80:0x01a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0207 A[LOOP:2: B:82:0x0203->B:84:0x0207, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x023a A[LOOP:3: B:89:0x0238->B:90:0x023a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0271 A[LOOP:4: B:95:0x026d->B:97:0x0271, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.AbstractC20446614sn r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20446514sm.LIZ(X.14sn):void");
    }

    public static void LIZJ(int i, Throwable th, String dbName, boolean z) throws JSONException {
        String message;
        IMModuleTag iMModuleTag = IMModuleTag.BIZ_DB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbSchemaChecker monitorDbSchemaFix isSuccess=");
        sb.append(z);
        sb.append(", db=");
        sb.append(dbName);
        sb.append(", version=");
        sb.append(i);
        sb.append(", errorMsg=");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        if (!C1866710yZG.LIZIZ("im_db_schema_repair")) {
            JSONObject jSONObjectPut = new JSONObject().put("success", z).put("db_name", dbName).put("version", i);
            if (th != null) {
                jSONObjectPut.put("error_msg", th.getMessage()).put("error_stack", Log.getStackTraceString(th));
            }
            C1866710yZG.LJI("im_db_schema_repair", jSONObjectPut);
        }
    }
}
