package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionbarNetConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.SingleActionbarDataConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720220ukz {
    public BaseActionbarDataConfig LIZ;
    public List<C1721670unK> LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public long LJ;
    public int LJFF;
    public long LJI;

    public final void LIZ(SessionInfo sessionInfo) {
        String conversationId;
        SessionInfo sessionInfo2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        BaseActionbarDataConfig baseActionbarDataConfig = this.LIZ;
        BaseActionbarDataConfig baseActionbarDataConfigLIZ = null;
        if (baseActionbarDataConfig != null && (sessionInfo2 = baseActionbarDataConfig.LIZ) != null) {
            conversationId = sessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        if (Intrinsics.areEqual(conversationId, sessionInfo.getConversationId())) {
            BaseActionbarDataConfig baseActionbarDataConfig2 = this.LIZ;
            if (baseActionbarDataConfig2 != null) {
                baseActionbarDataConfig2.LIZ = sessionInfo;
                ActionbarNetConfig actionbarNetConfig = (ActionbarNetConfig) baseActionbarDataConfig2.LIZIZ.getValue();
                actionbarNetConfig.getClass();
                actionbarNetConfig.LIZ = sessionInfo;
                return;
            }
            return;
        }
        if (sessionInfo.isSingleChat()) {
            baseActionbarDataConfigLIZ = new SingleActionbarDataConfig(sessionInfo);
        } else if (sessionInfo instanceof GroupSessionInfo) {
            InterfaceC1720270ul4.LIZ.getClass();
            baseActionbarDataConfigLIZ = C1720280ul5.LIZIZ.LIZ((GroupSessionInfo) sessionInfo);
        }
        this.LIZ = baseActionbarDataConfigLIZ;
    }
}
