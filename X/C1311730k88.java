package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311730k88 extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);
    public final Lazy b = TeenQuickExtKt.LIZIZ(this, C1305840jyd.class);
    public final int c = -1;

    public final String getEnterFrom() {
        Object obj;
        InterfaceC1067450dm8 interfaceC1067450dm8;
        ActivityResultCaller fragment = QPresenterKt.getFragment(this);
        if ((fragment instanceof InterfaceC1067450dm8) && (interfaceC1067450dm8 = (InterfaceC1067450dm8) fragment) != null) {
            obj = ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList())).get("enter_from");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwnerLIZLLL;
        LifecycleOwner lifecycleOwnerLIZLLL2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.a.getValue();
        if (teenFeedActionVM != null && (lifecycleOwnerLIZLLL2 = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedActionVM.getAction().observe(lifecycleOwnerLIZLLL2, new C03MA(new ALambdaS912S0100000_28(this, 438)));
        }
        C1305840jyd c1305840jyd = (C1305840jyd) this.b.getValue();
        if (c1305840jyd != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            c1305840jyd.d.observe(lifecycleOwnerLIZLLL, new C03MA(new ALambdaS912S0100000_28(this, 437)));
        }
    }
}
