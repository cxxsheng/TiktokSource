package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791890UvA extends C818150VwQ {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        InterfaceC818090VwK componentContext;
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE && (componentContext = getComponentContext()) != null && (view = componentContext.getView()) != null) {
            C1670090tS8.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6z));
        }
    }
}
