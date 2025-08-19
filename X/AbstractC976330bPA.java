package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC976330bPA extends ViewModel {
    public NearbyPageType pageType;

    public abstract void initPageType(NearbyPageType nearbyPageType);

    public final NearbyPageType getPageType() {
        NearbyPageType nearbyPageType = this.pageType;
        if (nearbyPageType != null) {
            return nearbyPageType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageType");
        return null;
    }

    public final void setPageType(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        this.pageType = nearbyPageType;
    }
}
