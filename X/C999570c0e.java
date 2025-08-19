package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999570c0e {
    public static final void LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType != NearbyPageType.TAB_GROUP_BUY && !MainPageExperimentServiceImpl.LJI().LJFF()) {
            C1009660cGv.LIZ(new C20222813xn("NEARBY"));
        } else {
            C1009660cGv.LIZ(new C20222813xn());
        }
    }
}
