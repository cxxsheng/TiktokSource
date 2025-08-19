package X;

import android.os.Parcel;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfoAdapter;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338111GXm {
    public static C1GYP LIZ;

    @JvmStatic
    public static final BidInfo LIZIZ() {
        byte[] bytes;
        C1GYP c1gyp = LIZ;
        if (c1gyp != null && (bytes = c1gyp.getBytes("bid_info")) != null) {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            try {
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                return BidInfoAdapter.CREATOR.createFromParcel(parcelObtain).LIZ();
            } finally {
                parcelObtain.recycle();
            }
        }
        return new BidInfo();
    }

    @JvmStatic
    public static final CheckFilter LIZJ() {
        byte[] bytes;
        C1GYP c1gyp = LIZ;
        if (c1gyp != null && (bytes = c1gyp.getBytes("check_filter")) != null) {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            try {
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                CheckFilter checkFilterCreateFromParcel = CheckFilter.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
                Intrinsics.checkNotNullExpressionValue(checkFilterCreateFromParcel, "bytes2ValueWrapper(byteA…mParcel(parcel)\n        }");
                return checkFilterCreateFromParcel;
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        return new CheckFilter(0);
    }

    @JvmStatic
    public static final Map<String, Integer> LIZLLL() {
        byte[] bytes;
        C1GYP c1gyp = LIZ;
        if (c1gyp != null && (bytes = c1gyp.getBytes("all_event_sample")) != null) {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            try {
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                HashMap map = new HashMap();
                int i = parcelObtain.readInt();
                if (i > 0) {
                    for (int i2 = 0; i2 < i; i2++) {
                        String string = parcelObtain.readString();
                        Intrinsics.checkNotNull(string);
                        map.put(string, Integer.valueOf(parcelObtain.readInt()));
                    }
                }
                return map;
            } finally {
                parcelObtain.recycle();
            }
        }
        return new HashMap();
    }

    @JvmStatic
    public static final Set<String> LJ() {
        byte[] bytes;
        C1GYP c1gyp = LIZ;
        if (c1gyp != null && (bytes = c1gyp.getBytes("host_list")) != null) {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            try {
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                HashSet hashSet = new HashSet();
                if (parcelObtain.readInt() > 0) {
                    String string = parcelObtain.readString();
                    Intrinsics.checkNotNull(string);
                    hashSet.add(string);
                }
                return hashSet;
            } finally {
                parcelObtain.recycle();
            }
        }
        return new HashSet();
    }

    @JvmStatic
    public static final byte[] LJFF(Set<String> set) {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        try {
            parcelObtain.setDataPosition(0);
            int size = set.size();
            parcelObtain.writeInt(size);
            if (size > 0) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    parcelObtain.writeString((String) it.next());
                }
            }
            byte[] bArrMarshall = parcelObtain.marshall();
            Intrinsics.checkNotNullExpressionValue(bArrMarshall, "parcel.marshall()");
            return bArrMarshall;
        } finally {
            parcelObtain.recycle();
        }
    }

    @JvmStatic
    public static final byte[] LIZ(Map<String, Integer> map) {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
        try {
            parcelObtain.setDataPosition(0);
            int size = map.size();
            parcelObtain.writeInt(size);
            if (size > 0) {
                Iterator<T> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    parcelObtain.writeString((String) entry.getKey());
                    parcelObtain.writeInt(((Number) entry.getValue()).intValue());
                }
            }
            byte[] bArrMarshall = parcelObtain.marshall();
            Intrinsics.checkNotNullExpressionValue(bArrMarshall, "parcel.marshall()");
            return bArrMarshall;
        } finally {
            parcelObtain.recycle();
        }
    }

    @JvmStatic
    public static final C2337881GWp LJI(String settingStr, String deviceId) {
        Intrinsics.checkNotNullParameter(settingStr, "settingStr");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        C2337881GWp c2337881GWp = new C2337881GWp();
        C1GYP c1gyp = LIZ;
        if (c1gyp != null) {
            try {
                JSONObject jSONObject = new JSONObject(settingStr);
                if (200 == JsonUtils.safeOptInt(jSONObject, "errno") && jSONObject.has("data")) {
                    Object obj = jSONObject.get("data");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj;
                    SwitchConfig switchConfig = ConvertUtil.toSwitchConfig(JsonUtils.safeOptLong(jSONObject2, "enable_switch"));
                    Intrinsics.checkNotNullExpressionValue(switchConfig, "toSwitchConfig(JsonUtils…data, KEY_ENABLE_SWITCH))");
                    c2337881GWp.LIZIZ = switchConfig;
                    c2337881GWp.LIZJ = JsonUtils.safeOptLong(jSONObject2, "update_time");
                    c2337881GWp.LIZLLL = JsonUtils.safeOptInt(jSONObject2, "duration");
                    c2337881GWp.LJ = JsonUtils.safeOptLong(jSONObject2, "setting_id");
                    Map<String, Integer> eventSampleMap = ConvertUtil.toEventSampleMap(JsonUtils.safeOptJsonObj(jSONObject2, "all_event_sample"));
                    Intrinsics.checkNotNullExpressionValue(eventSampleMap, "toEventSampleMap(JsonUti…(data, KEY_EVENT_SAMPLE))");
                    c2337881GWp.LJFF = eventSampleMap;
                    Set<String> hostWhiteSet = ConvertUtil.toHostWhiteSet(JsonUtils.safeOptJsonArray(jSONObject2, "host_list"));
                    Intrinsics.checkNotNullExpressionValue(hostWhiteSet, "toHostWhiteSet(JsonUtils…ray(data, KEY_HOST_LIST))");
                    c2337881GWp.LJI = hostWhiteSet;
                    CheckFilter checkFilter = ConvertUtil.toCheckFilter(JsonUtils.safeOptJsonObj(jSONObject2, "check_filter"));
                    Intrinsics.checkNotNullExpressionValue(checkFilter, "toCheckFilter(JsonUtils.…(data, KEY_CHECK_FILTER))");
                    c2337881GWp.LJII = checkFilter;
                    BidInfo bidInfo = ConvertUtil.toBidInfo(JsonUtils.safeOptJsonObj(jSONObject2, "bid_info"), c2337881GWp.LJ, true);
                    Intrinsics.checkNotNullExpressionValue(bidInfo, "toBidInfo(JsonUtils.safe…D_INFO), settingId, true)");
                    c2337881GWp.LIZ = bidInfo;
                    c1gyp.clear();
                    c1gyp.putLong("enable_switch", c2337881GWp.LIZIZ.mConfig);
                    c1gyp.putLong("update_time", c2337881GWp.LIZJ);
                    c1gyp.LIZIZ(c2337881GWp.LIZLLL);
                    c1gyp.putLong("setting_id", c2337881GWp.LJ);
                    c1gyp.putBytes("all_event_sample", LIZ(c2337881GWp.LJFF));
                    c1gyp.putBytes("host_list", LJFF(c2337881GWp.LJI));
                    CheckFilter checkFilter2 = c2337881GWp.LJII;
                    Parcel parcelObtain = Parcel.obtain();
                    Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                    try {
                        parcelObtain.setDataPosition(0);
                        checkFilter2.writeToParcel(parcelObtain, 0);
                        byte[] bArrMarshall = parcelObtain.marshall();
                        Intrinsics.checkNotNullExpressionValue(bArrMarshall, "parcel.marshall()");
                        parcelObtain.recycle();
                        c1gyp.putBytes("check_filter", bArrMarshall);
                        long j = c2337881GWp.LJ;
                        BidInfo bidInfo2 = c2337881GWp.LIZ;
                        parcelObtain = Parcel.obtain();
                        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                        try {
                            parcelObtain.setDataPosition(0);
                            C2338131GXo.LIZ(j, bidInfo2).writeToParcel(parcelObtain, 0);
                            byte[] bArrMarshall2 = parcelObtain.marshall();
                            Intrinsics.checkNotNullExpressionValue(bArrMarshall2, "parcel.marshall()");
                            parcelObtain.recycle();
                            c1gyp.putBytes("bid_info", bArrMarshall2);
                            if (!TextUtils.isEmpty(deviceId) && !Intrinsics.areEqual("0", deviceId)) {
                                c1gyp.putLong("last_fetch_time", System.currentTimeMillis() / 1000);
                            }
                            return c2337881GWp;
                        } finally {
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.loc8.loc55", "uset", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSetting failed. ");
                sb.append(th.getMessage());
                MonitorLog.e("LocalHybridSettingManager", StringBuilderCache.release(sb));
                ExceptionUtil.handleException(th);
            }
        }
        return c2337881GWp;
    }
}
