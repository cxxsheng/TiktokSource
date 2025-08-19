package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationErrorType;
import kotlin.Lazy;

/* renamed from: X.12P8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P8 {
    public static final /* synthetic */ int LIZ = 0;

    public static LunaNotificationErrorType LIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Number) MusicKVUtils.LIZLLL("luna_download_info_status", 0)).intValue() != 4) {
            return LunaNotificationErrorType.LAST_DOWNLOAD_STATUS_PAUSE;
        }
        C19790612On c19790612OnLIZ = C19790512Om.LIZ();
        if (((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue() == 0) {
            return LunaNotificationErrorType.LAST_DOWNLOAD_ID_NULL;
        }
        float f = 60;
        if (System.currentTimeMillis() - ((Number) MusicKVUtils.LIZLLL("last_luna_download_info_Expired_time", -1L)).longValue() > c19790612OnLIZ.LIZLLL() * f * f * 1000) {
            return LunaNotificationErrorType.DOWNLOADING_RESUME_FREQ;
        }
        return LunaNotificationErrorType.NONE;
    }
}
