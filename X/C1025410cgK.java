package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi_anchor_card.PoiAnchorCardVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import kotlin.reflect.KClass;

/* renamed from: X.0cgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025410cgK implements ViewModelProvider.Factory {
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) {
        if (cls == FeedItemFragmentVM.class) {
            return new FeedItemFragmentVM();
        }
        if (cls == C1655810t56.class) {
            return new C1655810t56();
        }
        if (cls == C1025420cgL.class) {
            return new C1025420cgL();
        }
        if (cls == NearbyFeedCardVM.class) {
            return new NearbyFeedCardVM();
        }
        if (cls == PoiAnchorCardVM.class) {
            return new PoiAnchorCardVM();
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
