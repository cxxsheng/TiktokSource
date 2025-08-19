package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339531GbE {
    public static final /* synthetic */ int LIZ = 0;

    public static long LJIIIZ() {
        return System.currentTimeMillis() / 1000;
    }

    public static String LJFF() {
        List<BcmRawChain.Item> list;
        BcmRawChain.Item item;
        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 1, false);
        if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null && (item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            return item.getBtm();
        }
        return null;
    }

    public static String LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return jSONObject.optString("id");
    }

    public static String LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString("strategy");
        }
        return null;
    }

    public static Integer LJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Integer numValueOf = Integer.valueOf(jSONObject.optInt("address_type", -1));
        if (numValueOf.intValue() <= 0) {
            return null;
        }
        return numValueOf;
    }

    public static String LIZJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(jSONObject));
        sb.append('_');
        sb.append(LJ(jSONObject));
        sb.append('_');
        sb.append(LIZLLL(jSONObject));
        return StringBuilderCache.release(sb);
    }

    public static ECLocation LJI(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("poi_info");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("coordinate")) != null) {
            return new ECLocation(jSONObjectOptJSONObject.optDouble("latitude"), jSONObjectOptJSONObject.optDouble("longitude"));
        }
        return null;
    }

    public static boolean LJIIIIZZ(JSONObject jSONObject, JSONObject jSONObject2) {
        String strLIZIZ;
        Integer numLJ = null;
        if (jSONObject2 != null) {
            strLIZIZ = LIZIZ(jSONObject2);
            numLJ = LJ(jSONObject2);
        } else {
            strLIZIZ = null;
        }
        return LJII(jSONObject, numLJ, strLIZIZ);
    }

    public static String LJIIJ(String tag, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (jSONObject == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('=');
        sb.append(LIZJ(jSONObject));
        return StringBuilderCache.release(sb);
    }

    public static float LIZ(ECLocation eCLocation, ECLocation eCLocation2) {
        if (eCLocation != null && eCLocation2 != null) {
            try {
                double longitude = eCLocation.getLongitude();
                double latitude = eCLocation.getLatitude();
                double d = longitude * 0.01745329251994329d;
                double d2 = latitude * 0.01745329251994329d;
                double longitude2 = eCLocation2.getLongitude() * 0.01745329251994329d;
                double latitude2 = eCLocation2.getLatitude() * 0.01745329251994329d;
                double dSin = Math.sin(d);
                double dSin2 = Math.sin(d2);
                double dCos = Math.cos(d);
                double dCos2 = Math.cos(d2);
                double dSin3 = Math.sin(longitude2);
                double dSin4 = Math.sin(latitude2);
                double dCos3 = Math.cos(longitude2);
                double dCos4 = Math.cos(latitude2);
                double d3 = (dCos * dCos2) - (dCos3 * dCos4);
                double d4 = (dCos2 * dSin) - (dCos4 * dSin3);
                double d5 = dSin2 - dSin4;
                return (float) (Math.asin(Math.sqrt(((d3 * d3) + (d4 * d4)) + (d5 * d5)) / 2.0d) * 1.27420015798544E7d);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.add16", "cal3dis5", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(th);
                return 0.0f;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("坐标异常 first=");
        sb.append(eCLocation);
        sb.append(" second=");
        sb.append(eCLocation2);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        return 0.0f;
    }

    public static boolean LJII(JSONObject jSONObject, Integer num, String str) {
        if (jSONObject != null) {
            String strLIZIZ = LIZIZ(jSONObject);
            Integer numLJ = LJ(jSONObject);
            if (strLIZIZ != null && Intrinsics.areEqual(strLIZIZ, str) && numLJ != null && Intrinsics.areEqual(numLJ, num)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
