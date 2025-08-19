package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0QEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671380QEz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VoiceLiveTheme voiceLiveTheme, Map map) {
        map.put("theme_uri", voiceLiveTheme.getImageUri());
        map.put("theme_id", Long.valueOf(voiceLiveTheme.getId()));
        map.put("theme_type", Integer.valueOf(voiceLiveTheme.getImageType()));
    }

    public static void LIZLLL(Throwable th, boolean z) {
        String message;
        if (z) {
            C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_list_api"), 0, Collections.emptyMap());
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            linkedHashMap.put("error_code", Integer.valueOf(apiServerException.getErrorCode()));
            linkedHashMap.put("error_msg", apiServerException.getErrorMsg());
        } else {
            linkedHashMap.put("error_code", -1);
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            linkedHashMap.put("error_msg", message);
        }
        C936910aNa.LJII(C1461700o21.LIZ("ttlive_audio_bg_list_api"), 1, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_audio_bg_list_api"), 1, linkedHashMap);
    }

    public static void LIZIZ(VoiceLiveTheme theme, boolean z, long j, Throwable th) throws JSONException {
        String message;
        Intrinsics.checkNotNullParameter(theme, "theme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(theme, linkedHashMap);
        if (z) {
            C936910aNa.LJIIIZ(0, "ttlive_preview_animated_bg_load_status", j, linkedHashMap);
            return;
        }
        linkedHashMap.put("error_code", -1);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        linkedHashMap.put("error_msg", message);
        C936910aNa.LJIIIZ(1, "ttlive_preview_animated_bg_load_status", j, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_preview_animated_bg_load_status"), 1, linkedHashMap);
    }

    public static void LIZJ(VoiceLiveTheme theme, boolean z, long j, Throwable th) throws JSONException {
        String message;
        Intrinsics.checkNotNullParameter(theme, "theme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(theme, linkedHashMap);
        if (z) {
            C936910aNa.LJIIIZ(0, "ttlive_preview_static_bg_load_status", j, linkedHashMap);
            return;
        }
        linkedHashMap.put("error_code", -1);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        linkedHashMap.put("error_msg", message);
        C936910aNa.LJIIIZ(1, "ttlive_preview_static_bg_load_status", j, linkedHashMap);
        C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_preview_static_bg_load_status"), 1, linkedHashMap);
    }
}
