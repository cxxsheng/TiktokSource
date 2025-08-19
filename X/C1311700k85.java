package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.base.quick.ext.TeenQuickExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311700k85 extends C2377609Df {
    public final Lazy a = TeenQuickExtKt.LIZ(this, TeenAlbumActivityVM.class);
    public final Lazy b = TeenQuickExtKt.LIZIZ(this, TeenFeedActionVM.class);
    public final Lazy c = TeenQuickExtKt.LIZIZ(this, TeenFeedStatusVM.class);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwnerLIZLLL;
        LifecycleOwner lifecycleOwnerLIZLLL2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.a.getValue();
        if (teenAlbumActivityVM != null && (lifecycleOwnerLIZLLL2 = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenAlbumActivityVM.j.observe(lifecycleOwnerLIZLLL2, new C03M7(new ALambdaS912S0100000_28(this, 386)));
        }
        TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.c.getValue();
        if (teenFeedStatusVM != null && (lifecycleOwnerLIZLLL = TeenQuickExtKt.LIZLLL(this)) != null) {
            teenFeedStatusVM.getLandscapeAlbumTailVis().observe(lifecycleOwnerLIZLLL, new C03M7(new ALambdaS912S0100000_28(this, 385)));
        }
    }
}
