package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407720Frz extends FlowAwemeSet {
    public C407720Frz() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet
    public final boolean LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (Intrinsics.areEqual(aweme.getOtherParam("aweme_set_not_update"), Boolean.TRUE)) {
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IAwemeService) value).LLIIIZ(aweme);
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
    public final void LIZLLL(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.LIZLLL(list);
        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            StringBuilder sb = StringBuilderCache.get();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            sb.append(aid);
            sb.append('0');
            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), aweme.getRequestId());
            i = i2;
        }
    }
}
