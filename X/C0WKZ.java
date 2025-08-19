package X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.AccountSealConfig;
import com.bytedance.accountseal.BdAccountSeal;
import com.bytedance.accountseal.domain.RegionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WKZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WKZ {
    public static long LIZ;
    public static final LinkedList<String> LIZIZ = new LinkedList<>();

    public static void LIZIZ(JSONArray events) {
        Intrinsics.checkNotNullParameter(events, "events");
        if (events.length() == 0) {
            return;
        }
        C825620WKf c825620WKf = C825620WKf.LIZ;
        String string = events.toString();
        Intrinsics.checkNotNullExpressionValue(string, "events.toString()");
        synchronized (c825620WKf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert: ");
            sb.append("seal_event");
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("content: ");
            sb2.append(string);
            StringBuilderCache.release(sb2);
            SQLiteDatabase sQLiteDatabaseLIZIZ = C825620WKf.LIZIZ();
            if (sQLiteDatabaseLIZIZ != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("primary_key", "seal_event");
                    contentValues.put("time_stamp", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put(MiPushMessage.KEY_CONTENT, string);
                    Long lValueOf = Long.valueOf(sQLiteDatabaseLIZIZ.insert("h5_storage", null, contentValues));
                    if (lValueOf != null) {
                        lValueOf.longValue();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.localstorage.dbm", "ins", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void LIZ(String event, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num;
        String str9;
        String region;
        RegionType regionType;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "self_unpunish_sdk_call")) {
            LIZ = System.currentTimeMillis();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", event);
        AccountSealConfig config = BdAccountSeal.INSTANCE.getConfig();
        String str10 = null;
        if (config != null) {
            str = config.LJII;
        } else {
            str = null;
        }
        jSONObject2.put("app_name", str);
        if (config != null) {
            str2 = config.LJFF;
        } else {
            str2 = null;
        }
        jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, str2);
        if (config != null) {
            str3 = config.LIZ;
        } else {
            str3 = null;
        }
        jSONObject2.put("aid", str3);
        if (config != null) {
            str4 = config.LIZLLL;
        } else {
            str4 = null;
        }
        jSONObject2.put("iid", str4);
        if (config != null) {
            str5 = config.LIZIZ;
        } else {
            str5 = null;
        }
        jSONObject2.put("user_id", str5);
        if (config != null) {
            str6 = config.LIZJ;
        } else {
            str6 = null;
        }
        jSONObject2.put("device_id", str6);
        if (config != null) {
            str7 = config.LJIILIIL;
        } else {
            str7 = null;
        }
        jSONObject2.put("device_model", str7);
        if (config != null) {
            str8 = config.LJIILJJIL;
        } else {
            str8 = null;
        }
        jSONObject2.put("device_brand", str8);
        if (config != null) {
            num = 0;
        } else {
            num = null;
        }
        jSONObject2.put("os_type", num);
        if (config != null) {
            str9 = config.LJIILL;
        } else {
            str9 = null;
        }
        jSONObject2.put("os_version", str9);
        jSONObject2.put("channel", (Object) null);
        if (config != null && (regionType = config.LJ) != null) {
            region = regionType.getRegion();
        } else {
            region = null;
        }
        jSONObject2.put("region", region);
        if (config != null) {
            str10 = config.LJIIL;
        }
        jSONObject2.put("sdk_version", str10);
        jSONObject2.put("time", System.currentTimeMillis());
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        LIZIZ.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
    }
}
