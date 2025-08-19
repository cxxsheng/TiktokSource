package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0CF9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CF9 {
    public static void LIZ(Throwable th, boolean z) {
        if (z) {
            C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_delete_api"), 0, Collections.emptyMap());
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ(th, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_delete_api"), 1, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_audio_bg_delete_api"), 1, linkedHashMap);
    }

    public static void LIZIZ(Throwable th, boolean z) {
        if (z) {
            C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_set_api"), 0, Collections.emptyMap());
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ(th, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_set_api"), 1, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_audio_bg_set_api"), 1, linkedHashMap);
    }

    public static void LIZJ(Throwable th, Map map) {
        String message;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            map.put("error_code", Integer.valueOf(apiServerException.getErrorCode()));
            map.put("error_msg", apiServerException.getErrorMsg());
        } else {
            map.put("error_code", -1);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            map.put("error_msg", message);
        }
    }
}
