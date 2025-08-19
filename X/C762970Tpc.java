package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.aweme.VideoShareInfoStruct;

/* renamed from: X.0Tpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762970Tpc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(VideoShareInfoStruct videoShareInfoStruct) {
        String str;
        String str2 = null;
        if (videoShareInfoStruct != null) {
            str = videoShareInfoStruct.shareFromKey;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (videoShareInfoStruct != null) {
                str2 = videoShareInfoStruct.shareFromType;
            }
            if (!ProfileManager.VERSION.equals(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
