package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.aweme.VideoShareInfoStruct;

/* renamed from: X.0Tpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763080Tpn {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(VideoShareInfoStruct videoShareInfoStruct) {
        if (LIZJ(videoShareInfoStruct)) {
            return 15;
        }
        return 23;
    }

    public static boolean LIZJ(VideoShareInfoStruct videoShareInfoStruct) {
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(android.content.Context r25, com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r26, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r27) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C763080Tpn.LIZ(android.content.Context, com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):java.util.List");
    }
}
