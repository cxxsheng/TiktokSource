package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1972207hF {
    public final InterfaceC19895112m2 LIZ;

    public C1972207hF(InterfaceC19895112m2 panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
    }

    public final View LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IFeedViewHolder viewHolderByAwemeId = this.LIZ.getViewHolderByAwemeId(aweme.getAid());
        if (viewHolderByAwemeId == null || !(viewHolderByAwemeId instanceof InterfaceC1972307hG)) {
            return null;
        }
        return ((InterfaceC1972307hG) viewHolderByAwemeId).getCoverView();
    }
}
