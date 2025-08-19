package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.092S, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092S {
    public static final void LIZ(LogPbBean logPbBean, List<? extends Aweme> list, boolean z) {
        if (logPbBean == null || list == null) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            String imprId = logPbBean.getImprId();
            if (imprId == null) {
                imprId = "";
            }
            aweme.setRequestId(imprId);
            C1972707hK.LIZ.LJII(logPbBean, aweme.getRequestId());
            if (z) {
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("78");
                iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme.getRequestId());
            }
            i = i2;
        }
    }
}
