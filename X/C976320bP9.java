package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bP9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976320bP9 extends AbstractC976330bPA {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<C973460bKX> a;
    public final MutableLiveData b;

    public C976320bP9() {
        MutableLiveData<C973460bKX> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
    }

    @Override // X.AbstractC976330bPA
    public final void initPageType(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        setPageType(pageType);
    }
}
