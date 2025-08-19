package X;

import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0gZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174840gZL implements InterfaceC1174850gZM {
    public final ECTabFeedManager LIZ;
    public final ECSearchParam LIZIZ;

    public final int LIZ() {
        ECTabFeedManager eCTabFeedManager = this.LIZ;
        if (eCTabFeedManager == null) {
            return CollectionsKt___CollectionsKt.toList(C1170230gRu.LIZ).size();
        }
        return eCTabFeedManager.al1().LIZIZ().size();
    }

    public C1174840gZL(ECTabFeedManager eCTabFeedManager, ECSearchParam eCSearchParam) {
        this.LIZ = eCTabFeedManager;
        this.LIZIZ = eCSearchParam;
    }
}
