package X;

import android.app.Activity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.GuideViewType;
import com.ss.android.ugc.aweme.poi.location.permission.PoiCommonInterfaceExperiment;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20546015Lb {
    public static final C1489350okc LIZ = new C1489350okc();

    public static Map LIZ(Map map) {
        int iDoubleValue;
        PoiCommonInterfaceExperiment.AbParams abParams;
        Double d;
        if (map == null) {
            HashMap map2 = new HashMap();
            map2.put("code", 0);
            map2.put("msg", "调用参数全部为空");
            return map2;
        }
        Object obj = map.get("operationType");
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            iDoubleValue = (int) d.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        if (iDoubleValue != 1) {
            if (iDoubleValue != 2) {
                if (iDoubleValue != 3) {
                    if (iDoubleValue != 4) {
                        HashMap map3 = new HashMap();
                        map3.put("code", 0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("无效operationType参数：");
                        sb.append(iDoubleValue);
                        map3.put("msg", StringBuilderCache.release(sb));
                        return map3;
                    }
                    C2168408Ut.LIZ("location_embed_guide_bar_click", "open");
                    Activity currentActivity = ApplicationHolder.getCurrentActivity();
                    if (currentActivity != null) {
                        TokenCert tokenCert = C19843212df.LIZ;
                        C15LU c15lu = new C15LU() { // from class: X.15Lc
                            @Override // X.C15LU
                            public final void LIZ(int i, String errorMsg) {
                                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            }

                            @Override // X.C15LU
                            public final void onPermissionGranted() {
                                C19843212df.LIZ();
                            }

                            @Override // X.C15LU
                            public void onPermissionEvent(int i, String str) {
                                C20546815Lj.onPermissionEvent(this, i, str);
                            }
                        };
                        boolean zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGranted();
                        C15LT c15lt = new C15LT();
                        c15lt.LJII = true;
                        C15LZ c15lz = new C15LZ(null, null, null, null);
                        c15lz.LJ = true;
                        C20545915La c20545915La = new C20545915La(true, zIsLocationPermissionsGranted, c15lt, c15lz);
                        c20545915La.LJFF = GuideViewType.EMBEDDED_TIP;
                        c20545915La.LJ = true;
                        PoiServiceImpl.LLJJJJLIIL().LJJJJL(currentActivity, C19843212df.LIZ, "poi_page", c15lu, c20545915La, Boolean.FALSE);
                        C19843212df.LIZIZ = true;
                    }
                    HashMap map4 = new HashMap();
                    map4.put("code", 1);
                    map4.put("msg", "提示条已请求授权并进行上报");
                    return map4;
                }
                LIZ.LIZ.storeBoolean("has_closed_location_embedded_tip_by_user", true);
                C2168408Ut.LIZ("location_embed_guide_bar_click", "close");
                HashMap map5 = new HashMap();
                map5.put("code", 1);
                map5.put("msg", "提示条主动被用户关闭记录成功");
                return map5;
            }
            C2168408Ut.LIZ("location_embed_guide_bar_show", null);
            LIZ.LIZ.storeLong("last_location_embedded_tip_show_time", System.currentTimeMillis());
            HashMap map6 = new HashMap();
            map6.put("code", 1);
            map6.put("msg", "提示条展示时间记录成功");
            return map6;
        }
        if (C19843212df.LIZIZ) {
            HashMap map7 = new HashMap();
            map7.put("code", 0);
            map7.put("msg", "其它引导视图已经展示过");
            return map7;
        }
        if (PoiCommonInterfaceExperiment.LIZ() && (abParams = (PoiCommonInterfaceExperiment.AbParams) PoiCommonInterfaceExperiment.LIZ.getValue()) != null && Intrinsics.areEqual(abParams.getUseEmbeddedTip(), Boolean.TRUE)) {
            C1489350okc c1489350okc = LIZ;
            long j = c1489350okc.LIZ.getLong("last_location_embedded_tip_show_time", 0L);
            if (j > 0 && (!c1489350okc.LIZ.getBoolean("has_closed_location_embedded_tip_by_user", false) ? C1252500iab.LIZ(j, System.currentTimeMillis()) : System.currentTimeMillis() - j < TimeUnit.DAYS.toMillis(7L))) {
                HashMap map8 = new HashMap();
                map8.put("code", 0);
                map8.put("msg", "频控间隔内不允许展示");
                return map8;
            }
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                HashMap map9 = new HashMap();
                map9.put("code", 0);
                map9.put("msg", "权限已经授予不允许展示");
                return map9;
            }
            HashMap map10 = new HashMap();
            map10.put("code", 1);
            map10.put("msg", "可以展示");
            return map10;
        }
        HashMap map11 = new HashMap();
        map11.put("code", 0);
        map11.put("msg", "AB实验配置不允许展示");
        return map11;
    }
}
