package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046320dE3 {
    public static final C1046310dE2 LIZJ = new C1046310dE2();
    public static int LIZLLL;
    public static long LJ;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public long LIZIZ;

    public final void LIZ(BaseResponse response) {
        LogPbBean logPbBeanLJJLIIIJLJLI;
        String imprId;
        Intrinsics.checkNotNullParameter(response, "response");
        if ((response instanceof BaseCommentResponse) && (logPbBeanLJJLIIIJLJLI = ((BaseCommentResponse) response).LJJLIIIJLJLI()) != null && (imprId = logPbBeanLJJLIIIJLJLI.getImprId()) != null) {
            this.LIZ.put("LogID", imprId);
        }
        this.LIZ.put("ErrorCode", String.valueOf(response.status_code));
    }
}
