package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.Deprecated;

@Deprecated(message = "随着InputUI下掉")
/* renamed from: X.0ufa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716870ufa {
    public final SessionInfo LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public C1716870ufa(SessionInfo sessionInfo) {
        Integer numValueOf;
        String str;
        this.LIZ = sessionInfo;
        if (sessionInfo != null) {
            numValueOf = Integer.valueOf(sessionInfo.getChatType());
        } else {
            numValueOf = null;
        }
        if (ImInputDrawerExp.LIZ(numValueOf)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LIZIZ = str;
    }
}
