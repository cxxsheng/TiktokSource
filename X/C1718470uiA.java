package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImEmojiPanelLandingStrategySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1718470uiA {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final SessionInfo LIZIZ;

    public boolean LIZ() {
        int iLIZJ;
        int i = Keva.getRepo("im_landing_tab_repo_name").getInt(LIZIZ(), 0);
        C1718510uiE c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue();
        if (c1718510uiE != null) {
            iLIZJ = c1718510uiE.LIZJ();
        } else {
            iLIZJ = 1000000;
        }
        if (i > iLIZJ) {
            return false;
        }
        return true;
    }

    public final String LIZIZ() {
        int iLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_landing_tab_");
        sb.append(this.LIZ);
        sb.append('_');
        C1718510uiE c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue();
        if (c1718510uiE != null) {
            iLJ = c1718510uiE.LJ();
        } else {
            iLJ = 0;
        }
        sb.append(iLJ);
        return StringBuilderCache.release(sb);
    }

    public C1718470uiA(int i, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = i;
        this.LIZIZ = sessionInfo;
    }
}
