package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1711990uXi extends AbstractC1727340uwT {
    public final SessionInfo LIZ;

    public abstract Map<String, String> LIZLLL(C1727330uwS c1727330uwS, SessionInfo sessionInfo, Map<String, String> map);

    public AbstractC1711990uXi(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        return LIZLLL(engine, this.LIZ, params);
    }
}
