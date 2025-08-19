package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16MT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16MT {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(final Uri uri) {
        if (uri == null) {
            return LIZJ(null);
        }
        return LIZJ(new InterfaceC20948082l(uri) { // from class: X.082m
            public final Uri LIZ;

            {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZ = uri;
            }

            @Override // X.InterfaceC20948082l
            public final String get(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.LIZ.getQueryParameter(key);
            }
        });
    }

    public static Map LIZ(PoiBundle poiBundle) {
        String str;
        String str2;
        List<Pair<String, String>> list = C20946082j.LIZ;
        Map<String, String> map = null;
        if (poiBundle != null) {
            str = poiBundle.bizCode;
            map = poiBundle.requestHeaderParamsMap;
        } else {
            str = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("Life-Biz-Code", str);
        if (map != null && (str2 = map.get("life_btm_virtual_token")) != null) {
            linkedHashMap.put("Life-Btm-Virtual-Token", str2);
        }
        C20946082j.LIZ(linkedHashMap, map);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map LIZJ(InterfaceC20948082l interfaceC20948082l) {
        HashMap<String, String> map;
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.PRODUCT_DETAIL);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        List<Pair<String, String>> list = C20946082j.LIZ;
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "goods_detail_migrate_data_parse", 31744, 0) != 1) {
            z = false;
        }
        if (interfaceC20948082l != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = C20946082j.LIZ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object second = pair.getSecond();
                String str = interfaceC20948082l.get((String) pair.getFirst());
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put(second, str);
            }
            linkedHashMap.putAll(mapLIZ);
            if (z) {
                linkedHashMap.put("X-Dito-Unmarshal", ProfileManager.VERSION);
            }
            String str2 = interfaceC20948082l.get("header_params");
            HashMap<String, String> map2 = null;
            if (str2 != null) {
                try {
                    HashMap<String, String> mapLJFF = C02A7.LJFF(new JSONObject(str2));
                    Result.m1866constructorimpl(mapLJFF);
                    map = mapLJFF;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.com.n.req7", "bucushea4", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    map = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(map)) {
                    map2 = map;
                }
                map2 = map2;
            }
            C20946082j.LIZ(linkedHashMap, map2);
            return linkedHashMap;
        }
        return mapLIZ;
    }
}
