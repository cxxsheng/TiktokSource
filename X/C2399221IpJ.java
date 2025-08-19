package X;

import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.coremedia.iso.boxes.PerformerBox;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1IpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399221IpJ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v52, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v53, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v54, types: [org.json.JSONObject] */
    public static void LIZ(Map map, String str, Context context, String str2, boolean z, String str3, String bizKey, Boolean bool) {
        C2399231IpK c2399231IpKLIZ;
        long jLJJI;
        GsonMap gsonMapLJIIIIZZ;
        GsonMap gsonMapLJIIIIZZ2;
        GsonMap gsonMapLJIIIIZZ3;
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            C2399231IpK c2399231IpKLIZ2 = C1482700oZt.LIZIZ.LIZ();
            if (c2399231IpKLIZ2 == null || Intrinsics.areEqual(c2399231IpKLIZ2.LJFF(), "")) {
                c2399231IpKLIZ2 = new C2399231IpK("", "", "", "", -1, "", GeckoXAdapter.INVALID_BUCKET_ID, GeckoXAdapter.INVALID_BUCKET_ID, "", "", 0, null, "0", "0", "0", "0", "0", new JsonObject(), new JsonObject(), new JsonObject(), new HashMap(), null, new HashMap(), "0", "android", "mobile", 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, "Android", "", "{}", "", "", "", "", 1.0f, "", "0", "", "", "", "", "", "", "", "", "", "", "0", "", "", "", "", 0, 0, "annie", "0", null, 0, null, null, 0L, null, "", "", 0, Annie.getAnnieVersionName(), "webcast", false, "", -1);
                ((InterfaceC1483340oav) Annie.LJIIIZ(InterfaceC1483340oav.class, "host")).LJJLJ(c2399231IpKLIZ2);
                AnnieEnv.LIZ.getClass();
                AnnieEnv.LJ(c2399231IpKLIZ2);
            }
            c2399231IpKLIZ2.LLII = true;
            Boolean boolLIZ = AnnieConfigSettingKeys.IS_OVERSEA.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "IS_OVERSEA.value");
            c2399231IpKLIZ2.LLJJJJJIL(boolLIZ.booleanValue() ? 1 : 0);
            c2399231IpKLIZ2.LLIIJLIL(C604002Hb.LIZ());
            Pair[] pairArr = new Pair[5];
            C1439970nSy c1439970nSy = C1439970nSy.LIZ;
            pairArr[0] = TuplesKt.to("memory_rest", Double.valueOf(c1439970nSy.LIZLLL(context)));
            pairArr[1] = TuplesKt.to("temperature", Float.valueOf(c1439970nSy.LIZ(context)));
            pairArr[2] = TuplesKt.to("network_quality", c1439970nSy.LIZIZ());
            pairArr[3] = TuplesKt.to("fps", Float.valueOf(C1439970nSy.LIZJ()));
            float fLJLLJ = ((InterfaceC1439980nSz) Annie.LJIIIZ(InterfaceC1439980nSz.class, "host")).LJLLJ();
            if (fLJLLJ < 0.0f) {
                fLJLLJ = 60.0f;
            }
            pairArr[4] = TuplesKt.to("fpsMin", Float.valueOf(fLJLLJ));
            c2399231IpKLIZ2.LLFII(MapsKt__MapsKt.mapOf(pairArr));
            ((InterfaceC1483350oaw) Annie.LJIIIZ(InterfaceC1483350oaw.class, "host")).LJIILIIL(c2399231IpKLIZ2, context);
            c2399231IpKLIZ = c2399231IpKLIZ2;
            ((InterfaceC1483760obb) Annie.LJIIIZ(InterfaceC1483760obb.class, "host")).LJLIL(c2399231IpKLIZ, context, str2, z, str3);
        } else {
            c2399231IpKLIZ = AnnieEnv.LIZ(context, str2, str3, bizKey, z);
        }
        if (Intrinsics.areEqual(str, "webcast")) {
            map.put("aid", c2399231IpKLIZ.LJFF());
            map.put("os", c2399231IpKLIZ.LJJJJZ());
            map.put("language", c2399231IpKLIZ.LJJJJI());
            map.put("fake_region", c2399231IpKLIZ.LJJIJL());
            map.put("osLanguage", c2399231IpKLIZ.LJJJLIIL());
            map.put("isAccessible", Integer.valueOf(c2399231IpKLIZ.LJLJLLL()));
            Map<String, String> mapLJJLI = c2399231IpKLIZ.LJJLI();
            if (mapLJJLI != null) {
                map.put("queryItems", mapLJJLI);
            }
            map.put("appName", c2399231IpKLIZ.LJIIIZ());
            map.put("appTheme", c2399231IpKLIZ.LJIIJJI());
            map.put("appVersion", c2399231IpKLIZ.LJIILIIL());
            map.put("channel", c2399231IpKLIZ.LJIJ());
            map.put("deviceScore", Float.valueOf(c2399231IpKLIZ.LJJIIJ()));
            map.put("fontScale", Float.valueOf(c2399231IpKLIZ.LJJIJLIJ()));
            map.put("status_bar_height", Float.valueOf(c2399231IpKLIZ.LJJZ()));
            map.put("updateVersionCode", c2399231IpKLIZ.LJLI());
            if (!Intrinsics.areEqual(bool, bool2)) {
                map.put("screenWidth", Float.valueOf(c2399231IpKLIZ.LJJLIIIJLLLLLLLZ()));
                map.put("screenHeight", Float.valueOf(c2399231IpKLIZ.LJJLIIIJJIZ()));
                map.put("statusBarHeight", Float.valueOf(c2399231IpKLIZ.LJJLL()));
                map.put("orientation", Integer.valueOf(c2399231IpKLIZ.LJJJJLL()));
                map.put("isTeenMode", Integer.valueOf(c2399231IpKLIZ.LJLLLL()));
            }
        }
        map.put("appID", c2399231IpKLIZ.LJII());
        map.put("appLanguage", c2399231IpKLIZ.LJIIIIZZ());
        map.put("app_name", c2399231IpKLIZ.LJIILJJIL());
        map.put("update_version_code", c2399231IpKLIZ.LJLIIIL());
        map.put("device_brand", c2399231IpKLIZ.LJJIIZ());
        map.put("deviceID", c2399231IpKLIZ.LJJIFFI());
        map.put("device_id", c2399231IpKLIZ.LJJII());
        map.put("device_type", c2399231IpKLIZ.LJJIIJZLJL());
        map.put("device_score", c2399231IpKLIZ.LJJIJ());
        map.put("os_version", c2399231IpKLIZ.LJJJLZIJ());
        if (!Intrinsics.areEqual(bool, bool2)) {
            map.put("is_pad", Integer.valueOf(c2399231IpKLIZ.LJLLL()));
        }
        map.put("systemFontScale", Float.valueOf(c2399231IpKLIZ.LJJZZI()));
        map.put("accessible", Boolean.valueOf(c2399231IpKLIZ.LIZJ()));
        map.put("screenOrientation", c2399231IpKLIZ.LJJLIIIJLJLI());
        map.put("ab_params", c2399231IpKLIZ.LIZ());
        String strLJJJI = c2399231IpKLIZ.LJJJI();
        if (StringsKt__StringsKt.isBlank(strLJJJI)) {
            strLJJJI = String.valueOf(System.currentTimeMillis());
        }
        map.put("initTimestamp", strLJJJI);
        String strLJIJI = c2399231IpKLIZ.LJIJI();
        if (StringsKt__StringsKt.isBlank(strLJIJI)) {
            strLJIJI = String.valueOf(System.currentTimeMillis());
        }
        map.put("containerInitTime", strLJIJI);
        map.put("systemViewZoom", Float.valueOf(c2399231IpKLIZ.LJJZZIII()));
        Map<String, Object> mapLJIIJ = c2399231IpKLIZ.LJIIJ();
        if (mapLJIIJ != null) {
            map.put("appRunTimeInfo", mapLJIIJ);
        }
        map.put("glEsVersion", Integer.valueOf(c2399231IpKLIZ.LJJIL()));
        if (c2399231IpKLIZ.LJJI() == 0) {
            jLJJI = System.currentTimeMillis();
        } else {
            jLJJI = c2399231IpKLIZ.LJJI();
        }
        map.put("currentTime", Long.valueOf(jLJJI));
        map.put("version_code", c2399231IpKLIZ.LJLILLLLZI());
        map.put("webcast_sdk_version", c2399231IpKLIZ.LJLJL());
        map.put(PerformerBox.TYPE, Integer.valueOf(c2399231IpKLIZ.LJJL()));
        map.put("is_notch", Integer.valueOf(c2399231IpKLIZ.LJLLJ()));
        map.put("webcast_language", c2399231IpKLIZ.LJLJJL());
        map.put("ve_device_score", c2399231IpKLIZ.LJLIL());
        map.put("pad_opt_type", Integer.valueOf(c2399231IpKLIZ.LJJJZ()));
        if (Intrinsics.areEqual(bool, bool2)) {
            String networkAccessType = NetworkUtils.getNetworkAccessType(context);
            Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(context)");
            map.put("ac", networkAccessType);
        } else {
            map.put("ac", c2399231IpKLIZ.LIZIZ());
        }
        map.put("current_network_quality_info", c2399231IpKLIZ.LJJ());
        map.put("is_android_pad", c2399231IpKLIZ.LJLL());
        map.put("openudid", c2399231IpKLIZ.LJJJJLI());
        map.put("iid", c2399231IpKLIZ.LJJJ());
        map.put("minor_status", c2399231IpKLIZ.LJJJJJ());
        map.put("os_api", c2399231IpKLIZ.LJJJJZI());
        map.put("host_abi", c2399231IpKLIZ.LJJIZ());
        map.put("cpu_support64", c2399231IpKLIZ.LJIL());
        map.put("webcast_locale", c2399231IpKLIZ.LJLJJLL());
        map.put("webcast_gps_access", c2399231IpKLIZ.LJLJJI());
        map.put("realScreenHeight", Float.valueOf(c2399231IpKLIZ.LJJLIIIIJ()));
        map.put("screenWidthPx", Integer.valueOf(c2399231IpKLIZ.LJJLIIJ()));
        map.put("screenHeightPx", Integer.valueOf(c2399231IpKLIZ.LJJLIIIJL()));
        map.put("networkType", c2399231IpKLIZ.LJJJJJL());
        map.put("osTheme", c2399231IpKLIZ.LJJJLL());
        map.put("container_name", c2399231IpKLIZ.LJIJJ());
        map.put("webcast_version", Integer.valueOf(c2399231IpKLIZ.LJLJLJ()));
        map.put("bottom_bar_height", Integer.valueOf(c2399231IpKLIZ.LJIILL()));
        map.put("device_platform", c2399231IpKLIZ.LJJIIZI());
        map.put("devicePlatform", c2399231IpKLIZ.LJJIII());
        map.put("cdid", c2399231IpKLIZ.LJIIZILJ());
        map.put("app_type", c2399231IpKLIZ.LJIIL());
        map.put("address_book_access", c2399231IpKLIZ.LJ());
        map.put("_rticket", c2399231IpKLIZ.LJJLIIIJJI());
        map.put("manifest_version_code", c2399231IpKLIZ.LJJJJIZL());
        map.put("oaid", c2399231IpKLIZ.LJJJJL());
        map.put("dpi", c2399231IpKLIZ.LJJIJIIJI());
        map.put("ts", c2399231IpKLIZ.LJL());
        map.put("effect_channel", c2399231IpKLIZ.LJJIJIL());
        map.put("resolution", c2399231IpKLIZ.LJJLIIIJ());
        map.put("version_name", c2399231IpKLIZ.LJLJI());
        Map<String, ? extends Object> map2 = c2399231IpKLIZ.LJJLIIJ;
        if (map2 != null) {
            map.put("storage_data", map2);
        }
        Map<String, ? extends Object> map3 = c2399231IpKLIZ.LJJLIIIJLLLLLLLZ;
        if (map3 != null) {
            map.put("prefetch_data", map3);
        }
        Map<String, Object> mapLJIILLIIL = c2399231IpKLIZ.LJIILLIIL();
        if (mapLJIILLIIL != null) {
            map.put("initialBusinessProps", mapLJIILLIIL);
        }
        String strLJJJJ = c2399231IpKLIZ.LJJJJ();
        if (strLJJJJ != null) {
            map.put("jsbProxyAppId", strLJJJJ);
        }
        map.put("user_id", c2399231IpKLIZ.LJLIIL());
        map.put("sec_user_id", c2399231IpKLIZ.LJJLJ());
        map.put("anchor_id", c2399231IpKLIZ.LJI());
        map.put("sec_anchor_id", c2399231IpKLIZ.LJJLIL());
        map.put("room_id", c2399231IpKLIZ.LJJLIIIJILLIZJL());
        if (c2399231IpKLIZ.LJJLJLI().size() == 0) {
            gsonMapLJIIIIZZ = new JSONObject();
        } else {
            gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(c2399231IpKLIZ.LJJLJLI());
        }
        map.put("settings", gsonMapLJIIIIZZ);
        if (c2399231IpKLIZ.LIZLLL().size() == 0) {
            gsonMapLJIIIIZZ2 = new JSONObject();
        } else {
            gsonMapLJIIIIZZ2 = UtilsKt.LJIIIIZZ(c2399231IpKLIZ.LIZLLL());
        }
        map.put("activity_settings", gsonMapLJIIIIZZ2);
        if (c2399231IpKLIZ.LJJIJIIJIL().size() == 0) {
            gsonMapLJIIIIZZ3 = new JSONObject();
        } else {
            gsonMapLJIIIIZZ3 = UtilsKt.LJIIIIZZ(c2399231IpKLIZ.LJJIJIIJIL());
        }
        map.put("dynamic_settings", gsonMapLJIIIIZZ3);
        map.put("inject_json", c2399231IpKLIZ.LJJJIL());
        map.put("containerVersion", c2399231IpKLIZ.LJIJJLI());
        map.put("containerType", "annie");
        map.put("isDouyinSeries", Boolean.valueOf(c2399231IpKLIZ.LJLLI()));
        map.put("isLogin", Integer.valueOf(c2399231IpKLIZ.LJLLILLLL()));
        if (IConditionCallKt.enableAnnieXLiveBcmChainFix() && str3 != null && str3.length() != 0) {
            map.put("location", str3);
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((InterfaceC1423030n1e) AnnieEnv.LIZIZ(InterfaceC1423030n1e.class)).LJJIIJZLJL(map);
        }
    }
}
