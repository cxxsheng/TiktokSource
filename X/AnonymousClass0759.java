package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayPaidApi;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Observable;

/* renamed from: X.0759, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0759 {
    public static Observable LIZ(ReplayPaidApi replayPaidApi, String str, int i, long j, int i2, long j2, int i3) {
        String str2;
        long j3 = j2;
        int i4 = i2;
        if ((i3 & 1) != 0) {
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                str2 = "";
            } else {
                str2 = "/webcast/paid_live/ping/";
            }
        } else {
            str2 = null;
        }
        if ((i3 & 32) != 0) {
            i4 = 0;
        }
        if ((i3 & 64) != 0) {
            j3 = 0;
        }
        return replayPaidApi.paidLivePing(str2, str, ProfileManager.VERSION, i, j, i4, j3);
    }
}
