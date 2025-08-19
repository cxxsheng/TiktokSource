package X;

import android.view.View;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.messagewindow.business.presenter.AbsCommonCardPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485650oee extends CommonLifecycle {
    public final /* synthetic */ AbsCommonCardPresenter<Object> LIZ;

    public C1485650oee(AbsCommonCardPresenter<Object> absCommonCardPresenter) {
        this.LIZ = absCommonCardPresenter;
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadSuccess(View view) {
        super.onLoadSuccess(view);
        InterfaceC1485640oed viewInterface = this.LIZ.getViewInterface();
        if (viewInterface != null) {
            viewInterface.JG();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        super.onInnerFallback(i, errorMessage);
        InterfaceC1485640oed viewInterface = this.LIZ.getViewInterface();
        if (viewInterface != null) {
            viewInterface.Ji(i, errorMessage);
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadStart(View view, boolean z) {
        super.onLoadStart(view, z);
        InterfaceC1485640oed viewInterface = this.LIZ.getViewInterface();
        if (viewInterface != null) {
            viewInterface.Mf();
        }
    }

    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
    public final void onLoadFail(View view, String str, String str2) {
        super.onLoadFail(view, str, str2);
        InterfaceC1485640oed viewInterface = this.LIZ.getViewInterface();
        if (viewInterface != null) {
            viewInterface.X7(str2);
        }
    }
}
