package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHContentFragmentComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHDataEngineComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHFloatLayerComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home.MHStatusViewComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9H, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N9H extends MallBaseComponentGroup<ViewModel, MHFMiddleware> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N9H(Fragment fragment, MHFMiddleware middleware) {
        super(fragment, middleware);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        LIZ(new MHDataEngineComponent());
        LIZ(new MHContentFragmentComponent());
        LIZ(new MHStatusViewComponent());
        LIZ(new MHFloatLayerComponent());
    }
}
