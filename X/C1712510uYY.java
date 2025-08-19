package X;

import Y.ACallableS14S1000000_34;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712510uYY extends AbstractC1712730uYu {
    public static final C1712510uYY LIZIZ = new C1712510uYY();
    public static final Map<String, C1716740ufN> LIZJ = new LinkedHashMap();

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ConvCellSmartPredictConfig.LIZ();
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZJ() {
        super.LIZJ();
        ((LinkedHashMap) LIZJ).clear();
    }

    @Override // X.AbstractC1712730uYu
    public final void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        super.LJI(i, cid);
        LIZJ.remove(cid);
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        ImTask.callInBackground("DraftPreloader_preload", new ACallableS14S1000000_34(p.getSessionId(), 1));
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        ImTask.callInBackground("DraftPreloader_preload", new ACallableS14S1000000_34(sessionInfo.getConversationId(), 1));
    }
}
