package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.delegate.NearbyPinDelegateLifeCycle;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bY7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981880bY7 extends AbstractC976330bPA {
    public final MutableLiveData<NearbyPinDelegateLifeCycle> a = new MutableLiveData<>();

    @Override // X.AbstractC976330bPA
    public final void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }
}
