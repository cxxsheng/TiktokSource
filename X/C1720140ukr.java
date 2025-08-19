package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;

/* renamed from: X.0ukr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720140ukr {
    public final SessionInfo LIZ;
    public final C1032750csA LIZIZ = new C1032750csA(null);
    public final String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public C1720140ukr(SessionInfo sessionInfo) {
        String str;
        this.LIZ = sessionInfo;
        if (ImInputDrawerExp.LIZ(sessionInfo != null ? Integer.valueOf(sessionInfo.getChatType()) : null)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LIZJ = str;
    }
}
