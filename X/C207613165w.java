package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207613165w {
    public static void LIZ(String str, EventMapBuilder eventMapBuilder) {
        String str2 = "0";
        if (TextUtils.isEmpty(str)) {
            eventMapBuilder.appendParam("poi_device_samecity", "0");
            return;
        }
        eventMapBuilder.appendParam("poi_city", str);
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("poi_device_samecity", str2);
    }

    public static void LIZJ(C20745915zy c20745915zy, String str, EventMapBuilder eventMapBuilder) {
        if (c20745915zy != null) {
            if (!TextUtils.isEmpty(c20745915zy.LJJIIZ)) {
                eventMapBuilder.appendParam("poi_backend_type", c20745915zy.LJJIIZ);
            }
            LIZ(c20745915zy.LJJIJ, eventMapBuilder);
        }
        C1002310c54.LIZJ(str, eventMapBuilder.builder());
    }

    public static void LJ(PoiStruct poiStruct, String str, EventMapBuilder eventMapBuilder) {
        if (poiStruct != null) {
            if (!TextUtils.isEmpty(poiStruct.getBackendTypeCode())) {
                eventMapBuilder.appendParam("poi_backend_type", poiStruct.getBackendTypeCode());
            }
            LIZ(poiStruct.getCityCode(), eventMapBuilder);
        }
        C1002310c54.LIZJ(str, eventMapBuilder.builder());
    }

    public static void LIZLLL(PoiBundle poiBundle, String str, EventMapBuilder eventMapBuilder) {
        if (poiBundle != null) {
            if (!TextUtils.isEmpty(poiBundle.backendType)) {
                eventMapBuilder.appendParam("poi_backend_type", poiBundle.backendType);
            }
            if (!TextUtils.isEmpty(poiBundle.bizCode)) {
                eventMapBuilder.appendParam("biz_code", poiBundle.bizCode);
            }
            LIZ(poiBundle.cityCode, eventMapBuilder);
        }
        HashMap map = new HashMap(eventMapBuilder.builder());
        if (poiBundle != null && !TextUtils.isEmpty(poiBundle.sessionId)) {
            String sessionId = poiBundle.sessionId;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C412000Fyt c412000Fyt = C412000Fyt.LIZLLL.get(sessionId);
            if (c412000Fyt != null) {
                c412000Fyt.LIZ(map);
            }
        }
        C1002310c54.LIZJ(str, map);
    }

    public static void LIZIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        String str2;
        if (aweme != null) {
            eventMapBuilder.appendParam("poi_backend_type", C16EO.LJFF(aweme));
            if (aweme.getPoiStruct() != null) {
                LIZ(aweme.getPoiStruct().getCityCode(), eventMapBuilder);
                eventMapBuilder.appendParam("poi_id", aweme.getPoiStruct().getPoiId());
                eventMapBuilder.appendParam("poi_type", aweme.getPoiStruct().getTypeCode());
            }
            if (Objects.equals(str, "download") && C21629519e6.LJJJIL(aweme)) {
                eventMapBuilder.appendParam("media_type", String.valueOf(aweme.mediaType));
                PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
                if (!C21629519e6.LJJJIL(aweme)) {
                    str2 = null;
                } else if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
                    str2 = "image_slides";
                } else {
                    str2 = "aweme_image";
                }
                eventMapBuilder.appendParam("token_type", String.valueOf(str2));
                IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                if (iAdAppendLogServiceLJIIIIZZ != null) {
                    iAdAppendLogServiceLJIIIIZZ.LIZJ(aweme, eventMapBuilder);
                }
            }
        }
        C1002310c54.LIZJ(str, eventMapBuilder.builder());
    }

    public static void LJFF(Context context, String str, String str2, String str3) {
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http")) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("use_webview_title", true);
            C207614165x.LIZ(context, bundle, str);
        } else {
            if (str.contains("__enter_from__")) {
                str = str.replace("__enter_from__", str2);
            }
            if (str.contains("__enter_method__")) {
                str = str.replace("__enter_method__", str3);
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(BulletUriBuilder.LIZ(str, null));
        }
    }
}
