package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HIK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIK {
    public static boolean LIZJ(Context context) {
        int i;
        C437130GyK c437130GyKLIZ = C437130GyK.LIZ(context);
        if (c437130GyKLIZ.LIZ != null && !TextUtils.isEmpty("key_last_report_data")) {
            i = c437130GyKLIZ.LIZ.getInt("key_last_report_data", 0);
        } else {
            i = 0;
        }
        int date = new Date().getDate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasReportThisDay()...last = ");
        sb.append(i);
        sb.append(", current:");
        sb.append(date);
        C455090HmC.LIZIZ("AppLocationMonitor", StringBuilderCache.release(sb));
        if (i == date) {
            return true;
        }
        C437130GyK c437130GyKLIZ2 = C437130GyK.LIZ(context);
        if (c437130GyKLIZ2.LIZ != null && !TextUtils.isEmpty("key_last_report_data")) {
            SharedPreferences.Editor editorEdit = c437130GyKLIZ2.LIZ.edit();
            editorEdit.putInt("key_last_report_data", date);
            editorEdit.apply();
        }
        return false;
    }

    public static JSONArray LIZIZ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%");
        sb.append(context.getPackageName());
        sb.append("%");
        JSONArray jSONArrayLIZ = LIZ(context, str, new String[]{StringBuilderCache.release(sb)}, "packageName like?");
        if (jSONArrayLIZ != null) {
            return jSONArrayLIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("%");
        sb2.append(context.getPackageName());
        sb2.append("%");
        return LIZ(context, str, new String[]{StringBuilderCache.release(sb2)}, "intent like?");
    }

    public static JSONArray LIZ(Context context, String str, String[] strArr, String str2) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(str);
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, Uri.parse(StringBuilderCache.release(sb)), null, str2, strArr, null);
        } catch (Throwable th) {
            th = th;
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    break;
                }
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnCount(); i++) {
                    String columnName = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnName(i);
                    int type = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getType(i);
                    if (type == 1) {
                        jSONObject.put(columnName, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(i));
                    } else if (type == 4) {
                        jSONObject.put(columnName, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getBlob(i));
                    } else if (type == 2) {
                        jSONObject.put(columnName, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getFloat(i));
                    } else if (type == 3) {
                        jSONObject.put(columnName, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(i));
                    } else {
                        jSONObject.put(columnName, "");
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                jSONArray.put(jSONObject2);
            }
            return jSONArray;
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.AppLocationMonitor", "dumpAppLocationInfo", "java/lang/Throwable", ProfileManager.VERSION);
                C455090HmC.LIZJ("AppLocationMonitor", "dumpAppLocationInfo()...error", th);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
                return null;
            } finally {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            }
        }
    }
}
