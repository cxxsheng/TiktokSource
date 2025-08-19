package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411380Fxt implements InterfaceC1008810cFY<FeedItemList, C1008830cFa> {
    public final int LIZ;

    public C411380Fxt(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC1008810cFY
    public final FeedItemList LIZ(FeedItemList data, C1008830cFa request) {
        String imprId;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(request, "request");
        List<Aweme> items = data.getItems();
        if (items != null) {
            LogPbBean logPb = data.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            int i = this.LIZ;
            if (items.size() != 0) {
                int size = items.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Aweme awemeLLIIIZ = items.get(i2);
                    if (awemeLLIIIZ != null) {
                        awemeLLIIIZ.setRequestId(imprId);
                        if ((awemeLLIIIZ.isLive() && !awemeLLIIIZ.isAd()) || awemeLLIIIZ.isShoppingCardAweme() || (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ)) != null) {
                            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(awemeLLIIIZ.getAid());
                            sb.append(i);
                            iRequestIdServiceLJ.LIZJ(i2, StringBuilderCache.release(sb), imprId);
                            items.set(i2, awemeLLIIIZ);
                        }
                    }
                }
            }
        }
        return data;
    }
}
