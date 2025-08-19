package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712500uYX extends AbstractC1712730uYu {
    public static final C1712500uYX LIZIZ = new C1712500uYX();
    public static final Map<String, List<Message>> LIZJ = new LinkedHashMap();
    public static volatile String LIZLLL;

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
    public final void LJ(SessionInfo sessionInfo, List<Message> list) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.getConversationId().length() > 0) {
            LIZJ.put(sessionInfo.getConversationId(), list);
        }
    }
}
