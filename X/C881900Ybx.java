package X;

import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ybx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881900Ybx extends SearchHittingArea {
    public boolean j;

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        if (!this.j) {
            return null;
        }
        return super.LJIILJJIL(observers);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881900Ybx(View view, a0 manager) {
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = true;
    }
}
